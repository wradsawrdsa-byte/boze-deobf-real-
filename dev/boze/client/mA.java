/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.b0;
import dev.boze.client.b1;
import dev.boze.client.b2;
import dev.boze.client.b3;
import dev.boze.client.b8;
import dev.boze.client.f3;
import dev.boze.client.lc_;
import dev.boze.client.mixin.HandledScreenAccessor;
import dev.boze.client.qt_;
import dev.boze.client.r1;
import dev.boze.client.rv_;
import dev.boze.client.tN;
import dev.boze.client.tR;
import dev.boze.client.tv_;
import dev.boze.client.ub_;
import dev.boze.client.vI;
import dev.boze.client.vJ;
import dev.boze.client.vK;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mA
extends Module {
    public static final mA x;
    private final ModeOption y;
    private final rv_ z;
    private final DoubleOption A;
    public final BooleanOption B;
    public final BooleanOption C;
    public final ModeOption D;
    public final ModeOption E;
    public final ModeOption F;
    public final BooleanOption G;
    public final BooleanOption H;
    public final BooleanOption I;
    public final BooleanOption J;
    public final BooleanOption K;
    public final BooleanOption L;
    public final BooleanOption M;
    private final Queue N;
    private final Timer O;
    private Vec2 P;
    private long Q;
    private AbstractContainerScreen R;
    private int S;
    private AbstractContainerMenu T;
    private int U;
    public String V;
    public boolean W;
    private static final long X;
    private static final Map ab;

    public mA() {
        long l;
        long l10 = l = X ^ 0x1E9AD6C18824L;
        long l11 = l10 ^ 0x799B10784E39L;
        long l12 = l10 ^ 0x96F1D710006L;
        long l13 = l10 ^ 0x3D18264F37E3L;
        long l14 = l10 ^ 0x4B2A3F42DB16L;
        super("InventoryTweaks", "Various inventory tweaks and improvements", ModuleCategory.Misc, l14);
        this.y = new ModeOption("Mode", b2.Anarchy, "Anarchy: no click delays, Ghost: rate limited clicking", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = X ^ 0xB478F06EA4FL;
                    long l10 = l ^ 0x73E02B539EB0L;
                    String string = b8.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        if (lc_.x.b(objectArray)) break block2;
                    }
                    catch (MatchException matchException) {
                        throw mA.a((Exception)matchException);
                    }
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.z = new rv_("Delay", new double[]{2.0, 5.0}, 0.0, 20.0, 0.01, "Delay between clicks");
        this.A = new DoubleOption("RandomDelay", 0.25, 0.0, 1.0, 0.01, "Random click delay");
        this.B = new BooleanOption("ShiftDrag", false, "Lets you shift+click-drag across items to move them to container", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = X ^ 0x4B31C0951E95L;
                    long l10 = l ^ 0x5596313DA724L;
                    String string = b8.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        if (this.a(objectArray)) break block2;
                    }
                    catch (MatchException matchException) {
                        throw mA.a((Exception)matchException);
                    }
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.C = new BooleanOption("GuiButtons", true, "Show Steal/Dump buttons in GUIs");
        this.D = new ModeOption("Steal", b3.Both, "Where the Steal button puts the container's items\n - HotBar: Only fill your hotbar\n - Inventory: Only fill your main inventory\n - Both: Fill anywhere\n", l11, (Option)this.C);
        this.E = new ModeOption("Dump", b3.Both, "Which of your items the Dump button moves into the container\n - HotBar: Only your hotbar\n - Inventory: Only your main inventory\n - Both: Your whole inventory\n", l11, (Option)this.C);
        this.F = new ModeOption("Drop", b0.Off, "Show a Drop button in inventory GUIs to throw items on the ground\n - Off: No drop button\n - HotBar: Only drop items from your hotbar\n - Inv: Only drop items from your inventory\n - Chest: Only drop items from the container\n - All: Drop items from both your inventory and the container\n", l11, (Option)this.C);
        this.G = new BooleanOption("Offhand", false, "Also drop offhand item", l13, () -> {
            boolean bl;
            long l = X ^ 0x3C9226A06A89L;
            try {
                bl = this.F.a() != b0.Off;
            }
            catch (MatchException matchException) {
                throw mA.a((Exception)matchException);
            }
            return bl;
        }, this.C);
        this.H = new BooleanOption("Armor", false, "Also drop armor items", l13, () -> {
            boolean bl;
            long l = X ^ 0x2AB4A8DBE4C4L;
            try {
                bl = this.F.a() != b0.Off;
            }
            catch (MatchException matchException) {
                throw mA.a((Exception)matchException);
            }
            return bl;
        }, this.C);
        this.I = new BooleanOption("BeaconSelector", false, "Lets you select any beacon effect, regardless of pyramid size\nOnly works on servers running 26.1.2 or older,\nLater ones kick you for a selection the pyramid cannot support\n", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = X ^ 0x3F60B57B08ABL;
                    long l10 = l ^ 0x21C744D3B11AL;
                    String string = b8.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        if (this.a(objectArray)) break block2;
                    }
                    catch (MatchException matchException) {
                        throw mA.a((Exception)matchException);
                    }
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        });
        this.J = new BooleanOption("ShulkerSidebar", false, "Show previews of all shulkers in your inventory beside inventory screens");
        this.K = new BooleanOption("PickUp", true, l12, "Pick up a shulker by clicking its sidebar preview", (Option)this.J);
        this.L = new BooleanOption("ShowEmpty", false, l12, "Show empty shulkers in the sidebar", (Option)this.J);
        this.M = new BooleanOption("ChestSplit", false, l12, "Show container shulkers on the left and inventory shulkers on the right", (Option)this.J);
        this.N = new ConcurrentLinkedQueue();
        this.O = new Timer();
        this.P = null;
        this.Q = 0L;
        this.R = null;
        this.S = -1;
        this.T = null;
        this.U = -1;
        this.V = "";
        this.W = false;
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-527173119310685047L, (long)l);
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-529798736677631361L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        Object object;
        block9: {
            block8: {
                long l = (Long)objectArray[0];
                long l10 = (l = X ^ l) ^ 0x4477EEC55FB0L;
                CallSite callSite = StringDecryptor.a("r", (long)-4719523646352458577L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)-4641521962091631977L, (long)l);
                if (callSite == null) return (boolean)object;
                try {
                    if (object != false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (this.y.a() != b2.Ghost) break block9;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        Object object;
        block15: {
            long l = (Long)objectArray[0];
            long l10 = (l = X ^ l) ^ 0x65C799186B06L;
            CallSite callSite = StringDecryptor.a("r", (long)5150048209849681239L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)5104474153254416203L, (long)l);
            if (callSite != null) {
                try {
                    if (object == false) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.B.a();
            }
            CallSite callSite2 = callSite;
            if (l >= 0L) {
                if (callSite2 != null) {
                    try {
                        if (object == false) break block15;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)4909422697001484121L, (long)l);
                }
                callSite2 = callSite;
            }
            if (callSite2 == null) return (boolean)object;
            if (object == false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = X ^ l) ^ 0x3DE4EDB4DC08L;
        CallSite callSite = StringDecryptor.a("r", (long)-1119428538008161703L, (long)l);
        Object object = this.I.a();
        if (callSite != null) {
            try {
                if (!object) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-923345890638313385L, (long)l);
        }
        if (callSite == null) return object;
        if (object) return false;
        return true;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean d(Object[] objectArray) {
        int n;
        Iterator<Object> iterator;
        long l;
        int n10;
        long l10;
        block85: {
            CallSite callSite;
            boolean bl;
            block83: {
                CallSite callSite2;
                block84: {
                    ItemStack itemStack;
                    long l11;
                    block82: {
                        vK vK2;
                        AbstractContainerScreen abstractContainerScreen;
                        block81: {
                            CallSite callSite3;
                            int n11;
                            block79: {
                                block80: {
                                    long l12;
                                    long l13;
                                    double d;
                                    double d9;
                                    block75: {
                                        Object object;
                                        block74: {
                                            abstractContainerScreen = (AbstractContainerScreen)objectArray[0];
                                            d9 = (Double)objectArray[1];
                                            d = (Double)objectArray[2];
                                            l10 = (Long)objectArray[3];
                                            n10 = (Integer)objectArray[4];
                                            long l14 = l10 = X ^ l10;
                                            long l15 = l14 ^ 0x4C0EEA65D4E2L;
                                            l = l14 ^ 0x2FB7BA20778DL;
                                            l13 = l14 ^ 0x263148FFCC52L;
                                            l12 = l14 ^ 0x17B7CB0B8ACAL;
                                            l11 = l14 ^ 0x2625E313DFBBL;
                                            callSite2 = StringDecryptor.a("r", (long)-6422767134468152078L, (long)l10);
                                            Object[] objectArray2 = new Object[2];
                                            objectArray2[1] = abstractContainerScreen;
                                            objectArray2[0] = l15;
                                            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6613619476769487338L, (long)l10);
                                            if (callSite2 == null) return (boolean)object;
                                            try {
                                                if (object == false) break block74;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            mA mA2 = this;
                                            if (mA2.K.a().booleanValue()) break block75;
                                        }
                                        object = false;
                                        return (boolean)object;
                                    }
                                    Object[] objectArray3 = new Object[2];
                                    objectArray3[1] = l12;
                                    objectArray3[0] = abstractContainerScreen;
                                    CallSite callSite4 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-6561705868118650350L, (long)l10);
                                    if (callSite4.isEmpty()) {
                                        return false;
                                    }
                                    vK2 = null;
                                    iterator = callSite4.iterator();
                                    while (iterator.hasNext()) {
                                        vK vK3 = (vK)iterator.next();
                                        try {
                                            if (StringDecryptor.a("\u00fd", (Object)vK3, (double)d9, (double)d, (long)-6540132912464658013L, (long)l10) == false) continue;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        vK2 = vK3;
                                        break;
                                    }
                                    vK vK4 = vK2;
                                    if (l10 >= 0L) {
                                        block77: {
                                            block78: {
                                                mA mA3;
                                                block76: {
                                                    try {
                                                        if (vK4 != null) break block76;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    if (l10 <= 0L) break block77;
                                                    mA3 = this;
                                                    if (l10 <= 0L) break block78;
                                                    Object[] objectArray4 = new Object[4];
                                                    objectArray4[3] = d;
                                                    objectArray4[2] = d9;
                                                    objectArray4[1] = callSite4;
                                                    objectArray4[0] = l13;
                                                    if (StringDecryptor.a("\u00fd", (Object)mA3, (Object)objectArray4, (long)-6507305659210933002L, (long)l10) == false) {
                                                        return false;
                                                    }
                                                }
                                                mA3 = this;
                                            }
                                            mA3.R = abstractContainerScreen;
                                            this.S = n10;
                                        }
                                        vK4 = vK2;
                                    }
                                    if (vK4 == null) return 1 != 0;
                                    try {
                                        n11 = n10;
                                        callSite3 = callSite2;
                                        if (l10 <= 0L) break block79;
                                        if (callSite3 == null) break block80;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (n11 == 0) break block81;
                                    n11 = n10;
                                }
                                callSite3 = callSite2;
                            }
                            if (callSite3 == null) return n11 != 0;
                            try {
                                if (n11 == 1) break block81;
                                return 1 != 0;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                        }
                        iterator = abstractContainerScreen.getMenu();
                        n = vK2.a;
                        try {
                            if (n < 0) return true;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        int n12 = n;
                        if (n12 >= ((AbstractContainerMenu)((Object)iterator)).slots.size()) {
                            return true;
                        }
                        itemStack = ((AbstractContainerMenu)((Object)iterator)).getSlot(n).getItem();
                        bl = itemStack.isEmpty();
                        callSite = callSite2;
                        if (l10 <= 0L) break block83;
                        if (callSite == null) break block84;
                        try {
                            if (!bl) break block82;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        boolean bl2 = vK2.h;
                        if (bl2) break block85;
                        if (l10 >= 0L) return true;
                    }
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l11;
                    objectArray5[0] = itemStack;
                    bl = tR.a(objectArray5);
                }
                callSite = callSite2;
            }
            if (callSite == null) return bl;
            try {
                if (!bl) {
                    return true;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
        }
        mA.l.gameMode.handleContainerInput(((AbstractContainerMenu)((Object)iterator)).containerId, n, n10, ContainerInput.PICKUP, mA.l.player);
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = n;
        objectArray6[1] = iterator;
        objectArray6[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-6409364887816024643L, (long)l10);
        return true;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_8 = null;
        Object var12_9 = null;
        Object var14_10 = null;
        Object var17_12 = null;
        double var2_4 = 0.0;
        double var4_5 = 0.0;
        Object var6_3 = null;
        long var7_2 = 0L;
        Object var9_7 = null;
        var7_2 = (Long)var1_1[0];
        var6_3 = (List)var1_1[1];
        var2_4 = (Double)var1_1[2];
        var4_5 = (Double)var1_1[3];
        var7_2 = mA.X ^ var7_2;
        var10_6 = var6_3.iterator();
        var9_7 = StringDecryptor.a("r", (long)-544448381179676066L, (long)var7_2);
        while (var10_6.hasNext() != false) {
            block35: {
                block32: {
                    block33: {
                        block31: {
                            block34: {
                                block36: {
                                    block30: {
                                        var11_8 = (vK)var10_6.next();
                                        cfr_temp_0 = var2_4 - var11_8.c;
                                        v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                                        if (var7_2 <= 0L) return (boolean)v0;
                                        v1 = var9_7;
                                        if (var7_2 < 0L) { /* pseudo: GOTO lbl19 */ }
                                        if (v1 == null) return (boolean)v0;
                                        try {
                                            v1 = var9_7;
lbl19:
                                            // 2 sources

                                            if (v1 == null) break block30;
                                        }
                                        catch (MatchException v2) {
                                            throw v2;
                                        }
                                        catch (MatchException v3) {
                                            throw v3;
                                        }
                                        if (v0 < 0) continue;
                                        v4 = var2_4;
                                        if (var9_7 == null) break block36;
                                        cfr_temp_1 = v4 - (var11_8.c + var11_8.e);
                                        v5 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 > 0.0 ? 1 : -1);
                                    }
                                    if (v5 >= 0) continue;
                                    v4 = var11_8.d;
                                }
                                var12_9 = v4;
                                var14_10 = var11_8.d + var11_8.f;
                                for (vK var17_12 : var6_3) {
                                    v6 = var17_12.c;
                                    if (var7_2 >= 0L) {
                                        v7 = var11_8.c;
                                        if (var7_2 <= 0L) break block31;
                                        if (var9_7 != null) {
                                            try {
                                                cfr_temp_2 = v6 - v7;
                                                v8 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                                                v9 = var9_7;
                                                if (var7_2 < 0L) break block32;
                                                if (v9 == null) break block33;
                                            }
                                            catch (MatchException v10) {
                                                throw v10;
                                            }
                                            catch (MatchException v11) {
                                                throw v11;
                                            }
                                            if (v8 != false && var7_2 >= 0L) continue;
                                            var12_9 = Math.min(var12_9, var17_12.d);
                                            v12 = var14_10;
                                            v13 = var17_12.d + var17_12.f;
                                        }
                                        v6 = Math.max(v12, v13);
                                    }
                                    if (var7_2 > 0L) {
                                        var14_10 = v6;
                                        if (var9_7 != null) continue;
                                    }
                                    break block34;
                                }
                                v6 = var4_5;
                            }
                            v7 = var12_9;
                        }
                        v8 = (cfr_temp_3 = v6 - v7) == 0.0 ? 0 : (cfr_temp_3 > 0.0 ? 1 : -1);
                    }
                    v9 = var9_7;
                }
                if (var7_2 > 0L) {
                    if (v9 != null) {
                        try {
                            if (v8 < 0) break block35;
                        }
                        catch (MatchException v14) {
                            throw v14;
                        }
                        catch (MatchException v15) {
                            throw v15;
                        }
                        v8 = var4_5 == var14_10 ? 0 : (var4_5 < var14_10 ? -1 : 1);
                    }
                    v9 = var9_7;
                }
                if (v9 == null) return (boolean)v8;
                if (v8 < 0) {
                    v8 = (double)true;
                    return (boolean)v8;
                }
            }
            if (var9_7 == null) break;
        }
        return (boolean)0;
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        AbstractContainerScreen abstractContainerScreen = (AbstractContainerScreen)objectArray[0];
        long l = (Long)objectArray[1];
        int n = (Integer)objectArray[2];
        l = X ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-2000545696696457709L, (long)l);
        mA mA2 = this;
        if (callSite != null) {
            try {
                if (mA2.R != abstractContainerScreen) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            mA2 = this;
        }
        int n10 = mA2.S;
        if (callSite == null) return n10 != 0;
        try {
            if (n10 != n) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        this.R = null;
        this.S = -1;
        return 1 != 0;
    }

    /*
     * Loose catch block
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
    private boolean g(Object[] objectArray) {
        CallSite callSite;
        Object object;
        block32: {
            CallSite callSite2;
            block30: {
                long l;
                AbstractContainerScreen abstractContainerScreen;
                long l10;
                block31: {
                    Minecraft minecraft;
                    block29: {
                        l10 = (Long)objectArray[0];
                        abstractContainerScreen = (AbstractContainerScreen)objectArray[1];
                        l = (l10 = X ^ l10) ^ 0x4C3333DB6012L;
                        callSite2 = StringDecryptor.a("r", (long)-2251288354557156626L, (long)l10);
                        Object object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-2202321144940607246L, (long)l10);
                        if (callSite2 != null) {
                            try {
                                if (object2 == false) return false;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            object2 = this.J.a();
                        }
                        if (object2 == false) return false;
                        try {
                            minecraft = mA.l;
                            if (l10 <= 0L || callSite2 == null) break block29;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (minecraft.player == null) return false;
                        minecraft = mA.l;
                    }
                    if (minecraft.gui.screen() != abstractContainerScreen) return false;
                    try {
                        object = abstractContainerScreen instanceof InventoryScreen;
                        if (callSite2 == null) break block30;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (l10 < 0L) break block30;
                    if (object) break block31;
                    object = abstractContainerScreen instanceof ContainerScreen;
                    callSite = callSite2;
                    if (l10 <= 0L) break block32;
                    if (callSite == null) break block30;
                    if (!object) return false;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = abstractContainerScreen;
                objectArray2[0] = l;
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2205138844903861738L, (long)l10);
            }
            callSite = callSite2;
        }
        if (callSite == null) return object;
        if (object) return false;
        return true;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        AbstractContainerScreen abstractContainerScreen = (AbstractContainerScreen)objectArray[1];
        l = X ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)1309913553641558018L, (long)l);
        AbstractContainerScreen abstractContainerScreen2 = abstractContainerScreen;
        if (callSite != null) {
            try {
                if (!(abstractContainerScreen2 instanceof AbstractRecipeBookScreen)) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            abstractContainerScreen2 = abstractContainerScreen;
        }
        AbstractRecipeBookScreen abstractRecipeBookScreen = (AbstractRecipeBookScreen)abstractContainerScreen2;
        boolean bl = abstractRecipeBookScreen.recipeBookComponent.isVisible();
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 != null) {
                try {
                    if (!bl) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = abstractRecipeBookScreen.widthTooNarrow;
            }
            callSite2 = callSite;
        }
        if (callSite2 == null) return bl;
        if (!bl) return false;
        return true;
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
    private boolean i(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v9 = null;
        Object var10_9 = null;
        Object var11_10 = null;
        Object var12_11 = null;
        Object var13_12 = null;
        Object var14_13 = null;
        Object var2_4 = null;
        long var3_3 = 0L;
        Object var5_2 = null;
        Object var6_6 = null;
        Object var7_5 = null;
        Object var8_7 = null;
        Object var9_8 = null;
        block28: {
            var5_2 = (AbstractContainerScreen)var1_1[0];
            var3_3 = (Long)var1_1[1];
            var2_4 = (List)var1_1[2];
            var3_3 = mA.X ^ var3_3;
            var7_5 = mA.l.player.getActiveEffects().size();
            var6_6 = StringDecryptor.a("r", (long)-294787716881729081L, (long)var3_3);
            v0 = var7_5;
            if (var6_6 == null) return (boolean)v0;
            if (v0 == 0) {
                return (boolean)0;
            }
            var8_7 = (HandledScreenAccessor)var5_2;
            var9_8 = var8_7.getX() + var8_7.getImageWidth();
            var10_9 = var8_7.getY();
            v1 = var7_5;
            if (var3_3 > 0L) {
                block25: {
                    try {
                        if (v1 <= 5) break block25;
                    }
                    catch (MatchException v2) {
                        throw v2;
                    }
                    catch (MatchException v3) {
                        throw v3;
                    }
                    v1 = 0 / (var7_5 - 1);
                    break block28;
                }
                v1 = 0;
            }
        }
        var11_10 = v1;
        var12_11 = var10_9 + (var7_5 - 1) * var11_10 + 0;
        var13_12 = var2_4.iterator();
        while (var13_12.hasNext() != false) {
            block26: {
                block27: {
                    var14_13 = (vK)var13_12.next();
                    cfr_temp_0 = var14_13.c - (double)var9_8;
                    v4 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                    v5 = var6_6;
                    if (var3_3 < 0L) { /* pseudo: GOTO lbl41 */ }
                    if (v5 == null) return (boolean)v4;
                    try {
                        v5 = var6_6;
lbl41:
                        // 2 sources

                        if (var3_3 < 0L) break block26;
                        if (v5 == null) break block27;
                    }
                    catch (MatchException v6) {
                        throw v6;
                    }
                    catch (MatchException v7) {
                        throw v7;
                    }
                    if (v4 < 0) continue;
                    cfr_temp_1 = var14_13.d - (double)var12_11;
                    v4 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                }
                v5 = var6_6;
            }
            if (var3_3 > 0L) {
                if (v5 != null) {
                    try {
                        if (v4 >= 0) continue;
                    }
                    catch (MatchException v9) {
                        throw v9;
                    }
                    catch (MatchException v10) {
                        throw v10;
                    }
                    cfr_temp_2 = var14_13.d + var14_13.f - (double)var10_9;
                    v4 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 > 0.0 ? 1 : -1);
                }
                v5 = var6_6;
            }
            if (v5 == null) return (boolean)v4;
            if (v4 > 0) { /* pseudo: break */ }
        }
        return (boolean)0;
        return (boolean)1;
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(f3 var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [30[CATCHBLOCK]], but top level block is 9[TRYBLOCK]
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
    public void x(Object[] objectArray) {
        boolean bl;
        int n;
        int n10;
        AbstractContainerMenu abstractContainerMenu;
        block12: {
            long l = (Long)objectArray[0];
            abstractContainerMenu = (AbstractContainerMenu)objectArray[1];
            long l10 = l = X ^ l;
            long l11 = l10 ^ 0x36C84B908754L;
            long l12 = l10 ^ 0x1CF5306C0762L;
            long l13 = l10 ^ 0x4175E7A1FF11L;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = 9;
            int n11 = tv_.a(objectArray2);
            CallSite callSite = StringDecryptor.a("r", (long)-3211205906230177472L, (long)l);
            if (this.E.a() == b3.HotBar) {
                n10 = n11 + 27;
                n = n11 + 36;
            } else if (this.E.a() == b3.Inventory) {
                n10 = n11;
                n = n11 + 27;
            } else {
                n10 = n11;
                n = n11 + 36;
            }
            bl = abstractContainerMenu instanceof ShulkerBoxMenu;
            try {
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l13;
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-3443317075568039090L, (long)l) == false) break block12;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray4 = new Object[5];
            objectArray4[4] = l11;
            objectArray4[3] = bl;
            objectArray4[2] = n;
            objectArray4[1] = n10;
            objectArray4[0] = abstractContainerMenu;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-3376674007015277500L, (long)l);
            return;
        }
        boolean bl2 = bl;
        int n12 = n;
        int n13 = n10;
        AbstractContainerMenu abstractContainerMenu2 = abstractContainerMenu;
        mA mA2 = this;
        ub_.b(new Object[]{() -> {
            long l = X ^ 0x312CE6BE9C19L;
            long l10 = l ^ 0x6B26ADEA5454L;
            Object[] objectArray = new Object[5];
            objectArray[4] = bl2;
            objectArray[3] = l10;
            objectArray[2] = n12;
            objectArray[1] = n13;
            objectArray[0] = abstractContainerMenu2;
            this.E(objectArray);
        }});
    }

    /*
     * Exception decompiling
     */
    public void y(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [38[CATCHBLOCK], 39[CATCHBLOCK]], but top level block is 5[TRYBLOCK]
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

    public void z(Object[] objectArray) {
        int n;
        long l = (Long)objectArray[0];
        long l10 = l = X ^ l;
        long l11 = l10 ^ 0x4EF697831333L;
        long l12 = l10 ^ 0x73EB0A500C17L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        if (!r1.a(objectArray2)) {
            return;
        }
        InventoryMenu inventoryMenu = mA.l.player.inventoryMenu;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l12;
        objectArray3[0] = 9;
        int n10 = tv_.a(objectArray3);
        int n11 = n = n10 + 36;
        int n12 = n10;
        InventoryMenu inventoryMenu2 = inventoryMenu;
        mA mA2 = this;
        ub_.b(new Object[]{() -> {
            long l = X ^ 0x6832DC811AEAL;
            long l10 = l ^ 0x6524C1F9E75L;
            Object[] objectArray = new Object[5];
            objectArray[4] = false;
            objectArray[3] = n11;
            objectArray[2] = n12;
            objectArray[1] = l10;
            objectArray[0] = inventoryMenu2;
            this.A(objectArray);
            Object[] objectArray2 = new Object[5];
            objectArray2[4] = true;
            objectArray2[3] = 9;
            objectArray2[2] = 5;
            objectArray2[1] = l10;
            objectArray2[0] = inventoryMenu2;
            this.A(objectArray2);
            Object[] objectArray3 = new Object[5];
            objectArray3[4] = false;
            objectArray3[3] = 46;
            objectArray3[2] = 45;
            objectArray3[1] = l10;
            objectArray3[0] = inventoryMenu2;
            this.A(objectArray3);
        }});
    }

    /*
     * Exception decompiling
     */
    private void A(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
     * Exception decompiling
     */
    private void B(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
     * Exception decompiling
     */
    private void C(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
    // removed duplicate method

    /*
     * Unable to fully structure code
     */
    private void D(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object var10_8 = null;
        Object var11_9 = null;
        Object var12_10 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        Object var5_4 = null;
        long var6_5 = 0L;
        Object var8_7 = null;
        Object var9_6 = null;
        var4_2 = (AbstractContainerMenu)var1_1[0];
        var2_3 = (Long)var1_1[1];
        var5_4 = (List)var1_1[2];
        var6_5 = (var2_3 = mA.X ^ var2_3) ^ 71289206505664L;
        var9_6 = var5_4.iterator();
        var8_7 = StringDecryptor.a("r", (long)5470149526191344070L, (long)var2_3);
        while (var9_6.hasNext()) {
            block12: {
                var10_8 = (Integer)var9_6.next();
                var11_9 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)5265314344836996924L, (long)var2_3);
                try {
                    if (var2_3 <= 0L) break block12;
                    v0 = var11_9;
                    if (var8_7 != null) {
                        if (v0 <= 0) break block12;
                    }
                    // pseudo: GOTO lbl23
                }
                catch (InterruptedException v1) {
                    throw StringDecryptor.a("r", (Object)v1, (long)5197243432984945686L, (long)var2_3);
                }
                try {
                    v0 = var11_9;
lbl23:
                    // 2 sources

                    Thread.sleep((long)v0);
                }
                catch (InterruptedException var12_10) {
                    // empty catch block
                }
            }
            try {
                if (mA.l.gui.screen() == null) break;
            }
            catch (InterruptedException v2) {
                try {
                    throw StringDecryptor.a("r", (Object)v2, (long)5197243432984945686L, (long)var2_3);
                }
                catch (InterruptedException v3) {
                    throw StringDecryptor.a("r", (Object)v3, (long)5197243432984945686L, (long)var2_3);
                }
            }
            v4 = new Object[1];
            v4[0] = var6_5;
            if (!r1.a(v4)) {
                break;
            }
            mA.l.gameMode.handleContainerInput(var4_2.containerId, var10_8, 0, ContainerInput.PICKUP, mA.l.player);
            if (var8_7 != null) continue;
        }
    }

    /*
     * Exception decompiling
     */
    private void E(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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
     * Exception decompiling
     */
    private void F(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$drop$0(AbstractContainerMenu abstractContainerMenu, int n, int n10, boolean bl, boolean bl2) {
        long l;
        block7: {
            boolean bl3;
            long l10 = X ^ 0x5668F3F2137AL;
            l = l10 ^ 0x6630D24A5491L;
            String string = b8.b();
            Object[] objectArray = new Object[4];
            objectArray[3] = l;
            objectArray[2] = n10;
            objectArray[1] = n;
            objectArray[0] = abstractContainerMenu;
            this.F(objectArray);
            String string2 = string;
            try {
                bl3 = bl;
            }
            catch (MatchException matchException) {
                try {
                    throw mA.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw mA.a((Exception)matchException2);
                }
            }
            {
                if (!bl3) break block7;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = l;
            objectArray2[2] = 9;
            objectArray2[1] = 5;
            objectArray2[0] = abstractContainerMenu;
            this.F(objectArray2);
        }
        try {
            if (!bl2) return;
            Object[] objectArray = new Object[4];
            objectArray[3] = l;
            objectArray[2] = 46;
            objectArray[1] = 45;
            objectArray[0] = abstractContainerMenu;
            this.F(objectArray);
            return;
        }
        catch (MatchException matchException) {
            throw mA.a((Exception)matchException);
        }
    }

    private /* synthetic */ void lambda$steal$1(AbstractContainerMenu abstractContainerMenu, List list) {
        long l = X ^ 0x4AB62AA505C0L;
        long l10 = l ^ 0x562D65FF4918L;
        Object[] objectArray = new Object[3];
        objectArray[2] = list;
        objectArray[1] = l10;
        objectArray[0] = abstractContainerMenu;
        this.D(objectArray);
    }

    static {
        X = 37897637499646L;
        ab = new HashMap(13);
        x = new mA();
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

