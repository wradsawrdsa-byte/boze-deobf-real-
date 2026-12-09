/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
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
import dev.boze.client.bY;
import dev.boze.client.bZ;
import dev.boze.client.dJ;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.f3;
import dev.boze.client.lc_;
import dev.boze.client.lg_;
import dev.boze.client.mixin.HandledScreenAccessor;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.r1;
import dev.boze.client.r2;
import dev.boze.client.rG;
import dev.boze.client.rI;
import dev.boze.client.rT;
import dev.boze.client.rv_;
import dev.boze.client.tl_;
import dev.boze.client.ts_;
import dev.boze.client.tt_;
import dev.boze.client.tv_;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import dev.boze.client.vH;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.BiPredicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mz_
extends Module {
    public static final mz_ x;
    private final ModeOption y;
    private final BooleanOption z;
    private final BooleanOption A;
    private final BooleanOption B;
    public final rG C;
    private final BooleanOption D;
    private final rI E;
    private final BooleanOption F;
    public final rT G;
    private final IntOption H;
    private final ModeOption I;
    private final BooleanOption J;
    private final rv_ K;
    private final rv_ L;
    private final rv_ M;
    private final DoubleOption N;
    private int O;
    private final Timer P;
    private Vec2 Q;
    private double R;
    private boolean S;
    private int T;
    private int U;
    private final Timer V;
    private final Timer W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    private boolean aa;
    private boolean ab;
    private boolean ac;
    private boolean ad;
    private static final long bb;
    private static final Map fb;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-1203721997871960732L, (long)l);
        Enum enum_ = this.I.a();
        bY bY2 = bY.Auto;
        if (callSite != null) {
            try {
                if (enum_ == bY2) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            enum_ = this.I.a();
            bY2 = bY.Silent;
        }
        if (enum_ == bY2) return true;
        return false;
    }

    // removed duplicate method

    private mz_() {
        long l;
        long l10 = l = bb ^ 0x125389EF0930L;
        long l11 = l10 ^ 0x2D1753AC3EB5L;
        long l12 = l10 ^ 0x68362C162B4DL;
        long l13 = l10 ^ 0x2A730E25F05DL;
        super("InvCleaner", "Cleans up your inventory\nThrows out worse duplicates and trash-listed items, keeps saved slots stocked\n", ModuleCategory.Misc, l13);
        this.y = new ModeOption("Mode", bZ.Anarchy, "How inventory actions are performed\n - Anarchy: Instant clicks, no inventory screen needed\n - Ghost: Humanized clicks, needs the inventory screen\n", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = bb ^ 0x13E2CC8592A6L;
                    long l10 = l ^ 0x6D506994C06L;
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
        this.z = new BooleanOption("AutoLoot", true, "Automatically throws out worse items, keeps best");
        this.A = new BooleanOption("Durability", false, l12, "Prioritize items with higher durability", (Option)this.z);
        this.B = new BooleanOption("Trash", false, "Throw out every item on the trash list\nOnly your hotbar and inventory, never worn armor or the offhand\nTo control which items are thrown:\n - Add item: .invcleaner add <item>\n - Remove item: .invcleaner del <item>\n - List items: .invcleaner list\n - Clear items: .invcleaner clear");
        this.C = new rG("Items", "Items to throw out");
        this.D = new BooleanOption("SavedSlots", false, "Rearranges your inventory so saved slots hold the item they were saved with\nHover a slot and press the Save bind to save the item in it\nPress the bind again on a saved slot to unsave it\n");
        this.E = new rI(l11, "Save", tl_.a(new Object[0]), "Save/unsave the item type of the hovered inventory slot", (Option)this.D);
        this.F = new BooleanOption("Render", true, l12, "Render the saved item in the bottom right of its slot", (Option)this.D);
        this.G = new rT("Slots", "Saved slots, managed with the Save bind");
        this.H = new IntOption("Interval", 1, 0, 10, 1, "Ticks between clicks", () -> {
            boolean bl;
            long l = bb ^ 0x5BFD908D24ADL;
            long l10 = l ^ 0x37A69829F452L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == bZ.Anarchy;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.I = new ModeOption("Inventory", bY.Await, "How to handle inventory\n - Await: Wait for inventory to be open\n - Auto: Automatically open and close inventory\n - Silent: Auto, but hides inventory screen\n", () -> {
            boolean bl;
            long l = bb ^ 0x2B9DF80911A0L;
            long l10 = l ^ 0x47C6F0ADC15FL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == bZ.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.J = new BooleanOption("KeepMovement", false, "Keep movement after throwing\nSlightly increases chances of getting detected\n", () -> {
            mz_ mz_2;
            long l;
            long l10 = l = bb ^ 0x39EFC173B0F0L;
            long l11 = l10 ^ 0x404FEA45588AL;
            long l12 = l10 ^ 0x55B4C9D7600FL;
            String string = b8.b();
            try {
                mz_2 = this;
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
                objectArray[0] = l12;
                if (mz_2.a(objectArray) != bZ.Ghost) return false;
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                if (!this.a(objectArray)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.K = new rv_("OpenDelay", new double[]{0.1, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before opening inventory", () -> {
            mz_ mz_2;
            long l;
            long l10 = l = bb ^ 0x71EE5AFF038AL;
            long l11 = l10 ^ 0x84E71C9EBF0L;
            long l12 = l10 ^ 0x1DB5525BD375L;
            String string = b8.b();
            try {
                mz_2 = this;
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
                objectArray[0] = l12;
                if (mz_2.a(objectArray) != bZ.Ghost) return false;
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                if (!this.a(objectArray)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.L = new rv_("SwapDelay", new double[]{0.2, 0.4}, 0.0, 1.0, 0.01, "Delay in seconds between clicks", () -> {
            boolean bl;
            long l = bb ^ 0xA069036F8B6L;
            long l10 = l ^ 0x665D98922849L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == bZ.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.M = new rv_("CloseDelay", new double[]{0.15, 0.3}, 0.0, 1.0, 0.01, "Delay in seconds before closing inventory", () -> {
            mz_ mz_2;
            long l;
            long l10 = l = bb ^ 0x5F0E166E0F90L;
            long l11 = l10 ^ 0x26AE3D58E7EAL;
            long l12 = l10 ^ 0x33551ECADF6FL;
            String string = b8.b();
            try {
                mz_2 = this;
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
                objectArray[0] = l12;
                if (mz_2.a(objectArray) != bZ.Ghost) return false;
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                if (!this.a(objectArray)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.N = new DoubleOption("RandomDelay", 0.25, 0.0, 1.0, 0.01, "Random delay", () -> {
            boolean bl;
            long l = bb ^ 0x3AD1D6029B49L;
            long l10 = l ^ 0x568ADEA64BB6L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == bZ.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.O = 0;
        this.P = new Timer();
        this.Q = null;
        this.R = 0.0;
        this.S = false;
        this.T = -1;
        this.U = -1;
        this.V = new Timer();
        this.W = new Timer();
        this.X = false;
        this.Y = false;
        this.Z = false;
        this.aa = false;
        this.ab = false;
        this.ac = false;
        this.ad = false;
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        this.Q = null;
        this.R = 0.0;
        this.X = false;
        this.O = 0;
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-378700341803279633L, (long)l);
        this.P.a(new Object[0]);
        this.V.a(new Object[0]);
        this.W.a(new Object[0]);
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private void b(Object[] objectArray) {
        this.Y = mz_.l.options.keyUp.isDown();
        this.Z = mz_.l.options.keyDown.isDown();
        this.aa = mz_.l.options.keyLeft.isDown();
        this.ab = mz_.l.options.keyRight.isDown();
        this.ac = mz_.l.options.keySprint.isDown();
        this.ad = mz_.l.options.keyShift.isDown();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f0 f02) {
        boolean bl;
        long l;
        long l10;
        block11: {
            long l11;
            long l12 = l11 = bb ^ 0x194F41F4847BL;
            l10 = l12 ^ 0x10970628CA86L;
            l = l12 ^ 0x6CBC7C776B2BL;
            String string = b8.b();
            try {
                if (f02.g != dJ.Press) return;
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
                if (this.D.a().booleanValue()) break block11;
            }
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = f02.d;
        objectArray[1] = true;
        objectArray[0] = l10;
        try {
            try {
                if (!this.E.a(new Object[0]).b(objectArray)) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            bl = this.b(objectArray2);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!bl) return;
            f02.b(new Object[]{true});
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
    @EventHandler
    public void a(f1 f12) {
        boolean bl;
        long l;
        long l10;
        block11: {
            long l11;
            long l12 = l11 = bb ^ 0x72FDB56EB858L;
            l10 = l12 ^ 0x7B25F2B2F6A5L;
            l = l12 ^ 0x70E88ED5708L;
            String string = b8.b();
            try {
                if (f12.f != dJ.Press) return;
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
                if (this.D.a().booleanValue()) break block11;
            }
            return;
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = f12.d;
        objectArray[1] = false;
        objectArray[0] = l10;
        try {
            try {
                if (!this.E.a(new Object[0]).b(objectArray)) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l;
            bl = this.b(objectArray2);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!bl) return;
            f12.b(new Object[]{true});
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[0];
        Slot slot = (Slot)objectArray[1];
        long l = (Long)objectArray[2];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)5090967623892796553L, (long)l);
        Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)5118580299080101525L, (long)l);
        if (callSite != null) {
            try {
                if (object == false) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.D.a();
        }
        if (callSite != null) {
            try {
                if (object == false) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.F.a();
        }
        if (object == false) {
            return;
        }
        if (mz_.l.player == null) return;
        try {
            if (slot.container != mz_.l.player.getInventory()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Item item = this.G.a(new Object[]{slot.getContainerSlot()});
        if (callSite == null) return;
        try {
            if (item == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        guiGraphicsExtractor.pose().pushMatrix();
        guiGraphicsExtractor.pose().translate((float)slot.x + 8.0f, (float)slot.y + 8.0f);
        guiGraphicsExtractor.pose().scale(0.5f, 0.5f);
        guiGraphicsExtractor.fakeItem(this.G.a(new Object[]{item}), 0, 0);
        guiGraphicsExtractor.pose().popMatrix();
    }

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
    private boolean d(Object[] objectArray) {
        Slot slot;
        Slot slot2 = (Slot)objectArray[0];
        long l = (Long)objectArray[1];
        l = bb ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-4037047596314032682L, (long)l);
        boolean bl = this.B.a();
        if (callSite == null) return bl;
        try {
            if (!bl) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = this.C.a(new Object[0]).isEmpty();
        if (bl2) {
            return false;
        }
        if (mz_.l.player == null) return false;
        try {
            slot = slot2;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (slot.container != mz_.l.player.getInventory()) {
            return false;
        }
        int n = slot2.getContainerSlot();
        try {
            if (n < 0) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        int n10 = n;
        if (n10 <= 0) return this.C.a(new Object[0]).contains(slot2.getItem().getItem());
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean d(Slot slot, List list) {
        boolean bl;
        long l;
        block16: {
            long l10;
            block15: {
                boolean bl2;
                long l11;
                long l12 = l11 = bb ^ 0x8B3914EDC05L;
                l10 = l12 ^ 0x72B27EA71CCDL;
                l = l12 ^ 0x4A64932CF067L;
                String string = b8.b();
                try {
                    bl2 = slot.hasItem();
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (bl2) break block15;
                return false;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = slot;
            try {
                try {
                    if (!this.d(objectArray)) break block16;
                    return true;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        try {
            try {
                if (this.z.a() == false) return false;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = list;
            objectArray[0] = slot;
            bl = this.c(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (!bl) return false;
            return true;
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
    private boolean e(Object[] objectArray) {
        CallSite callSite;
        boolean bl;
        block12: {
            CallSite callSite2;
            block13: {
                long l = (Long)objectArray[0];
                l = bb ^ l;
                callSite2 = StringDecryptor.a("r", (long)658932154546146059L, (long)l);
                bl = this.z.a();
                if (callSite2 == null) return bl;
                try {
                    if (bl) return true;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.B.a();
                callSite = callSite2;
                if (l <= 0L) break block12;
                if (callSite == null) break block13;
                if (!bl) return false;
                bl = this.C.a(new Object[0]).isEmpty();
            }
            callSite = callSite2;
        }
        if (callSite == null) return bl;
        if (bl) return false;
        return true;
    }

    /*
     * Unable to fully structure code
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
    @EventHandler
    public void a(PrePlayerTickEvent prePlayerTickEvent) {
        boolean bl;
        boolean bl2;
        boolean bl3;
        long l;
        block54: {
            Object object;
            long l10;
            long l11;
            long l12;
            block53: {
                int n;
                boolean bl4;
                long l13;
                long l14;
                block51: {
                    long l15;
                    long l16 = l15 = bb ^ 0x42FADF0F1BEEL;
                    long l17 = l16 ^ 0x51500AF0EF57L;
                    l12 = l16 ^ 0x7B2C097DB8EAL;
                    l = l16 ^ 0x553E0DA69641L;
                    l11 = l16 ^ 0x67610F09B903L;
                    l14 = l16 ^ 0x412F2A7315FBL;
                    l13 = l16 ^ 0x1225BD20CD49L;
                    l10 = l16 ^ 0x297400F02302L;
                    long l18 = l16 ^ 0x2EA1D7ABCB11L;
                    String string = b8.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l18;
                        if (this.a(objectArray) != bZ.Anarchy) return;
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
                        objectArray[0] = l17;
                        if (r1.a(objectArray)) break block51;
                    }
                    return;
                }
                try {
                    bl4 = mz_.l.player.isSpectator();
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                if (bl4) {
                    return;
                }
                try {
                    try {
                        if (mz_.l.player.containerMenu != mz_.l.player.inventoryMenu) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (!mz_.l.player.inventoryMenu.getCarried().isEmpty()) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    n = this.O--;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                if (n > 0) {
                    return;
                }
                InventoryMenu inventoryMenu = mz_.l.player.inventoryMenu;
                bl3 = false;
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l14;
                    if (!this.e(objectArray)) break block53;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                object = tv_.a(new Object[]{inventoryMenu});
                Iterator iterator = object.iterator();
                while (iterator.hasNext()) {
                    Slot slot = (Slot)iterator.next();
                    try {
                        boolean bl5;
                        try {
                            bl5 = this.d(slot, (List)object);
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        if (!bl5) {
                            continue;
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = slot.index;
                    objectArray[0] = l13;
                    tt_.e(new Object[0]).f(objectArray);
                    bl3 = true;
                    break;
                }
            }
            try {
                try {
                    if (bl3) break block54;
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
                    throw new RuntimeException(matchException3);
                }
            }
            {
                if (!this.D.a().booleanValue()) break block54;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            object = this.a(objectArray);
            try {
                if (object == null) break block54;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (((vH)object).bn() >= 0) {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = ((vH)object).bn();
                    objectArray2[0] = l10;
                    tt_.b(new Object[0]).a(new Object[]{((vH)object).bm()}).c(objectArray2);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException4) {
                    throw new RuntimeException(matchException4);
                }
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l11;
            objectArray3[0] = ((vH)object).bl();
            tt_.a(new Object[0]).a(new Object[]{((vH)object).bk()}).a(objectArray3);
            bl3 = true;
        }
        try {
            try {
                if (!bl3) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            this.O = this.H.a(new Object[0]);
            bl2 = lg_.x.M.a();
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (!bl2) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            bl = ts_.a(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (bl) return;
            mz_.l.player.connection.send(new ServerboundContainerClosePacket(0));
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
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
    public void a(f3 var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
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
        Object[] v34 = new Object[0];
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object[] v44 = new Object[0];
        Object[] v45 = new Object[0];
        Object[] v46 = new Object[0];
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object[] v52 = new Object[0];
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object[] v59 = new Object[0];
        Object[] v6 = new Object[0];
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object v63 = null;
        Object v64 = null;
        Object v65 = null;
        Object v66 = null;
        Object[] v67 = new Object[0];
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
        Object[] v83 = new Object[0];
        Object[] v84 = new Object[0];
        Object v85 = null;
        Object v86 = null;
        Object v87 = null;
        Object[] v88 = new Object[0];
        Object[] v89 = new Object[0];
        Object v9 = null;
        Object v90 = null;
        Object v91 = null;
        Object v92 = null;
        Object v93 = null;
        Object[] v94 = new Object[0];
        Object[] v95 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        Object var20_11 = null;
        Object var21_12 = null;
        Object var22_13 = null;
        Object var23_14 = null;
        Object var23_15 = null;
        Object var24_16 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block174: {
            block175: {
                block173: {
                    block172: {
                        block176: {
                            block171: {
                                block170: {
                                    block169: {
                                        block166: {
                                            block168: {
                                                block167: {
                                                    block165: {
                                                        block164: {
                                                            v0 = var2_2 = mz_.bb ^ 61784511737004L;
                                                            var4_3 = v0 ^ 72093054600406L;
                                                            var6_4 = v0 ^ 47946970175509L;
                                                            var8_5 = v0 ^ 2093891801000L;
                                                            var10_6 = v0 ^ 91486014901911L;
                                                            var12_7 = v0 ^ 65853234340537L;
                                                            var14_8 = v0 ^ 114375334658664L;
                                                            var16_9 = v0 ^ 92815778069587L;
                                                            var18_10 = v0 ^ 67195157639070L;
                                                            var20_11 = b8.b();
                                                            try {
                                                                if (var1_1.a(new Object[0])) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (MatchException v1) {
                                                                throw new RuntimeException(v1);
                                                            }
                                                            v2 = new Object[1];
                                                            v2[0] = var6_4;
                                                            try {
                                                                try {
                                                                    if (r1.a(v2) == false) return;
                                                                }
                                                                catch (MatchException v3) {
                                                                    throw new RuntimeException(v3);
                                                                }
                                                                v4 = mz_.l.gui.screen() instanceof LevelLoadingScreen;
                                                            }
                                                            catch (MatchException v5) {
                                                                throw new RuntimeException(v5);
                                                            }
                                                            if (v4) {
                                                                return;
                                                            }
                                                            try {
                                                                v6 = new Object[1];
                                                                v6[0] = var16_9;
                                                                if (this.a(v6) != bZ.Ghost) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (MatchException v7) {
                                                                throw new RuntimeException(v7);
                                                            }
                                                            try {
                                                                v8 = mz_.l;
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
                                                            }
                                                            {
                                                                if (v8.gui.screen() instanceof InventoryScreen) break block164;
                                                                v15 = this;
                                                            }
                                                            v16 = new Object[1];
                                                            v16[0] = var4_3;
                                                            if (!v15.a(v16) || mz_.l.gui.screen() != null) {
                                                                this.P.a(new Object[0]);
                                                                this.Q = null;
                                                                this.R = this.L.d(new Object[0]) * 1000.0;
                                                                this.a(new Object[0]);
                                                                return;
                                                            }
                                                        }
                                                        var21_12 = mz_.l.player.inventoryMenu;
                                                        try {
                                                            v17 = var21_12;
                                                        }
                                                        catch (MatchException v18) {
                                                            try {
                                                                throw new RuntimeException(v18);
                                                            }
                                                            catch (MatchException v19) {
                                                                throw new RuntimeException(v19);
                                                            }
                                                        }
                                                        {
                                                            if (v17 == null) return;
                                                        }
                                                        try {
                                                            if (mz_.l.player.containerMenu != var21_12) {
                                                                return;
                                                            }
                                                        }
                                                        catch (MatchException v20) {
                                                            throw new RuntimeException(v20);
                                                        }
                                                        try {
                                                            v21 = this;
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
                                                            if (v21.Q != null) break block165;
                                                        }
                                                        this.Q = new Vec2((float)mz_.l.getWindow().getGuiScaledWidth() / 2.0f, (float)mz_.l.getWindow().getGuiScaledHeight() / 2.0f);
                                                    }
                                                    try {
                                                        v24 = mz_.l.gui.screen();
                                                    }
                                                    catch (MatchException v25) {
                                                        try {
                                                            throw new RuntimeException(v25);
                                                        }
                                                        catch (MatchException v26) {
                                                            throw new RuntimeException(v26);
                                                        }
                                                    }
                                                    {
                                                        var22_13 = v24 instanceof AbstractContainerScreen != false ? (HandledScreenAccessor)mz_.l.gui.screen() : null;
                                                    }
                                                    try {
                                                        v27 = this.S;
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
                                                        if (!v27) break block166;
                                                        // pseudo: if (mz_.l.gui.screen() instanceof InventoryScreen) goto lbl180
                                                    }
lbl_1000:
                                                    // 1 sources

                                                    {
                                                        this.a(new Object[0]);
                                                        return;
                                                    }
lbl180:
                                                    // 1 sources

                                                    try {
                                                        try {
                                                            if (!var21_12.getCarried().isEmpty()) break block167;
                                                        }
                                                        catch (MatchException v32) {
                                                            throw new RuntimeException(v32);
                                                        }
                                                        this.a(new Object[0]);
                                                        return;
                                                    }
                                                    catch (MatchException v33) {
                                                        throw new RuntimeException(v33);
                                                    }
                                                }
                                                v34 = new Object[2];
                                                v34[1] = this.R;
                                                v34[0] = var14_8;
                                                try {
                                                    if (!this.P.a(v34)) {
                                                        return;
                                                    }
                                                }
                                                catch (MatchException v35) {
                                                    throw new RuntimeException(v35);
                                                }
                                                try {
                                                    if (this.U != -1) {
                                                    }
                                                    // pseudo: GOTO lbl_1000
                                                }
                                                catch (MatchException v36) {
                                                    throw new RuntimeException(v36);
                                                }
                                                var23_14 = this.U;
                                                try {
                                                    this.U = -1;
                                                }
                                                catch (MatchException v37) {
                                                    try {
                                                        throw new RuntimeException(v37);
                                                    }
                                                    catch (MatchException v38) {
                                                        throw new RuntimeException(v38);
                                                    }
                                                }
lbl_1000:
                                                // 1 sources

                                                {
                                                    if (this.T == -1) { /* pseudo: GOTO lbl234 */ }
                                                }
                                                var23_14 = this.T;
                                                try {
                                                    this.T = -1;
                                                    break block168;
lbl234:
                                                    // 1 sources

                                                    v39 = new Object[2];
                                                    v39[1] = var21_12;
                                                    v39[0] = var18_10;
                                                    v40 = this.a(v39);
                                                }
                                                catch (MatchException v41) {
                                                    throw new RuntimeException(v41);
                                                }
                                                var23_14 = v40;
                                                try {
                                                    try {
                                                        if (var23_14 != -1) break block168;
                                                    }
                                                    catch (MatchException v42) {
                                                        throw new RuntimeException(v42);
                                                    }
                                                    this.S = false;
                                                    return;
                                                }
                                                catch (MatchException v43) {
                                                    throw new RuntimeException(v43);
                                                }
                                            }
                                            v44 = new Object[6];
                                            v44[5] = 0;
                                            v44[4] = ContainerInput.PICKUP;
                                            v44[3] = var23_14;
                                            v44[2] = var10_6;
                                            v44[1] = var21_12;
                                            v44[0] = var22_13;
                                            this.d(v44);
                                            this.W.a(new Object[0]);
                                            var1_1.b(new Object[]{true});
                                            return;
                                        }
                                        v45 = new Object[1];
                                        v45[0] = var12_7;
                                        try {
                                            if (!this.e(v45)) break block169;
                                            v46 = new Object[4];
                                            // pseudo: v46[3] = (BiPredicate<Slot, List>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)Z, d(net.minecraft.world.inventory.Slot java.util.List ), (Lnet/minecraft/world/inventory/Slot;Ljava/util/List;)Z)((mz_)this);
                                            v46[2] = this.Q;
                                            v46[1] = var22_13;
                                            v46[0] = var21_12;
                                            v47 = tv_.a(v46);
                                            break block170;
                                        }
                                        catch (MatchException v48) {
                                            throw new RuntimeException(v48);
                                        }
                                    }
                                    v47 = null;
                                }
                                var23_15 = v47;
                                try {
                                    if (var23_15 != null) break block171;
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
                                            throw new RuntimeException(v51);
                                        }
                                    }
                                }
                                {
                                    if (!this.D.a().booleanValue()) break block171;
                                }
                                v52 = new Object[1];
                                v52[0] = var8_5;
                                v53 = this.a(v52);
                                break block176;
                            }
                            v53 = null;
                        }
                        var24_16 = v53;
                        try {
                            if (var23_15 != null) break block172;
                        }
                        catch (MatchException v54) {
                            try {
                                throw new RuntimeException(v54);
                            }
                            catch (MatchException v55) {
                                try {
                                    throw new RuntimeException(v55);
                                }
                                catch (MatchException v56) {
                                    try {
                                        throw new RuntimeException(v56);
                                    }
                                    catch (MatchException v57) {
                                        throw new RuntimeException(v57);
                                    }
                                }
                            }
                        }
                        {
                            if (var24_16 != null) break block172;
                            v58 = mz_.l.gui.screen() instanceof InventoryScreen;
                        }
                        if (!v58) { /* pseudo: GOTO lbl442 */ }
                        v59 = new Object[1];
                        v59[0] = var4_3;
                        try {
                            try {
                                if (this.a(v59) == false) return;
                            }
                            catch (MatchException v60) {
                                throw new RuntimeException(v60);
                            }
                            v61 = this.X;
                        }
                        catch (MatchException v62) {
                            throw new RuntimeException(v62);
                        }
                        try {
                            try {
                                if (v61 == false) return;
                            }
                            catch (MatchException v63) {
                                throw new RuntimeException(v63);
                            }
                            v64 = var21_12.getCarried().isEmpty();
                        }
                        catch (MatchException v65) {
                            throw new RuntimeException(v65);
                        }
                        try {
                            try {
                                if (v64 == false) return;
                            }
                            catch (MatchException v66) {
                                throw new RuntimeException(v66);
                            }
                            v67 = new Object[2];
                            v67[1] = this.M.d(new Object[0]) * 1000.0;
                            v67[0] = var14_8;
                            v68 = this.W.a(v67);
                        }
                        catch (MatchException v69) {
                            throw new RuntimeException(v69);
                        }
                        try {
                            try {
                                if (v68 == false) return;
                            }
                            catch (MatchException v70) {
                                throw new RuntimeException(v70);
                            }
                        }
                        catch (MatchException v71) {
                            try {
                                throw new RuntimeException(v71);
                            }
                            catch (MatchException v72) {
                                throw new RuntimeException(v72);
                            }
                        }
                        {
                            mz_.l.player.closeContainer();
                            this.M.e(new Object[0]);
                            this.W.a(new Object[0]);
                            this.X = false;
                        }
                        try {
                            if (this.J.a() == false) return;
                            mz_.l.options.keyUp.setDown(this.Y);
                            mz_.l.options.keyDown.setDown(this.Z);
                            mz_.l.options.keyLeft.setDown(this.aa);
                            mz_.l.options.keyRight.setDown(this.ab);
                            mz_.l.options.keySprint.setDown(this.ac);
                            mz_.l.options.keyShift.setDown(this.ad);
                        }
                        catch (MatchException v73) {
                            throw new RuntimeException(v73);
                        }
                        try {
                            return;
lbl442:
                            // 1 sources

                            this.V.a(new Object[0]);
                            return;
                        }
                        catch (MatchException v74) {
                            throw new RuntimeException(v74);
                        }
                    }
                    try {
                        v75 = mz_.l.gui.screen() instanceof InventoryScreen;
                    }
                    catch (MatchException v76) {
                        try {
                            throw new RuntimeException(v76);
                        }
                        catch (MatchException v77) {
                            try {
                                throw new RuntimeException(v77);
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
                        }
                    }
                    {
                        if (v75) break block173;
                        this.P.a(new Object[0]);
                        this.Q = null;
                        this.R = this.L.d(new Object[0]) * 1000.0;
                        v83 = new Object[1];
                        v83[0] = var4_3;
                        if (this.a(v83) == false) return;
                    }
                    if (mz_.l.gui.screen() != null) return;
                    v84 = new Object[2];
                    v84[1] = this.K.d(new Object[0]) * 1000.0;
                    v84[0] = var14_8;
                    if (this.V.a(v84) == false) return;
                    this.X = true;
                    this.K.e(new Object[0]);
                    try {
                        if (this.J.a().booleanValue()) {
                            this.b(new Object[0]);
                        }
                    }
                    catch (MatchException v85) {
                        throw new RuntimeException(v85);
                    }
                    try {
                        if (this.I.a() == bY.Silent) {
                            r2.q = true;
                        }
                    }
                    catch (MatchException v86) {
                        throw new RuntimeException(v86);
                    }
                    ((KeyBindingAccessor)mz_.l.options.keyInventory).setClickCount(1);
                    return;
                }
                try {
                    if (!var21_12.getCarried().isEmpty()) {
                        return;
                    }
                }
                catch (MatchException v87) {
                    throw new RuntimeException(v87);
                }
                v88 = new Object[2];
                v88[1] = this.R;
                v88[0] = var14_8;
                if (!this.P.a(v88)) {
                    return;
                }
                try {
                    if (var23_15 != null) {
                        v89 = new Object[6];
                        v89[5] = 1;
                        v89[4] = ContainerInput.THROW;
                        v89[3] = var23_15.index;
                        v89[2] = var10_6;
                        v89[1] = var21_12;
                        v89[0] = var22_13;
                        this.d(v89);
                        break block174;
                    }
                }
                catch (MatchException v90) {
                    try {
                        throw new RuntimeException(v90);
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
                }
                {
                    if (var24_16.bn() < 0) break block175;
                }
                v94 = new Object[6];
                v94[5] = var24_16.bn();
                v94[4] = ContainerInput.SWAP;
                v94[3] = var24_16.bm();
                v94[2] = var10_6;
                v94[1] = var21_12;
                v94[0] = var22_13;
                this.d(v94);
                break block174;
            }
            this.S = true;
            this.T = var24_16.bk();
            this.U = var24_16.bl();
            v95 = new Object[6];
            v95[5] = 0;
            v95[4] = ContainerInput.PICKUP;
            v95[3] = var24_16.bk();
            v95[2] = var10_6;
            v95[1] = var21_12;
            v95[0] = var22_13;
            this.d(v95);
        }
        this.W.a(new Object[0]);
        var1_1.b(new Object[]{true});
    }

    // removed duplicate method

    static {
        bb = 87857137006753L;
        fb = new HashMap(13);
        x = new mz_();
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

