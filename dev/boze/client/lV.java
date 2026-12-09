/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.e__;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.fY;
import dev.boze.client.g5;
import dev.boze.client.gH;
import dev.boze.client.lc_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.nL;
import dev.boze.client.r1;
import dev.boze.client.rE;
import dev.boze.client.rv_;
import dev.boze.client.tg_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.equipment.Equippable;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lV
extends Module {
    public static final lV x;
    private final FloatOption y;
    public final BooleanOption z;
    private final BooleanOption A;
    public final BooleanOption B;
    private final rv_ C;
    private final ModeOption D;
    private final rE E;
    private final BooleanOption F;
    private final FloatOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final rv_ J;
    private final ModeOption K;
    private final rE L;
    private final BooleanOption M;
    private final FloatOption N;
    private final BooleanOption O;
    private final BooleanOption P;
    private final BooleanOption Q;
    private final BooleanOption R;
    private final BooleanOption S;
    private final BooleanOption T;
    private final BooleanOption U;
    private final BooleanOption V;
    private final g5 W;
    private final g5 X;
    private final tg_ Y;
    private final tg_ Z;
    private float aa;
    private final HashMap ab;
    private final HashMap ac;
    private boolean ad;
    private static final long bb;
    private static final Map fb;

    public lV() {
        long l;
        long l10 = l = bb ^ 0xEBC2200C05AL;
        long l11 = l10 ^ 0x768927BF2FFL;
        int n = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        long l13 = l10 ^ 0x8880322A9C1L;
        long l14 = l10 ^ 0x139659B259D1L;
        long l15 = l10 ^ 0x4A0312FFD0AEL;
        long l16 = l10 ^ 0x636254BB17EEL;
        long l17 = l10 ^ 0x5C48E9567AB0L;
        int n10 = (int)(l17 >>> 48);
        int n11 = (int)(l17 << 16 >>> 48);
        int n12 = (int)(l17 << 32 >>> 32);
        long l18 = l10 ^ 0x21277688CCFEL;
        super("AutoClicker", "Automatically clicks for you", ModuleCategory.Legit, l18);
        this.y = new FloatOption("Jitter", 0.0f, 0.0f, 2.0f, 0.01f, "Mouse jitter amount");
        this.z = new BooleanOption("LeftClick", true, "Left Click");
        this.A = new BooleanOption("OnlyWeapon", false, l16, "Only left click when holding a weapon", (Option)this.z);
        this.B = new BooleanOption("OnlyWhenHolding", false, l16, "Only click when holding left click", (Option)this.z);
        this.C = new rv_("StartDelay", new double[]{0.0, 0.0}, 0.0, (char)n10, 10.0, 0.1, "Delay before clicking on hold for OnlyWhenHolding", (char)n11, this.B::a, this.z, n12);
        this.D = new ModeOption("Mode", e__.Normal, "Left Click Mode", l14, (Option)this.z);
        BooleanOption booleanOption = this.z;
        String string = "Left clicks per second";
        int n13 = 1;
        int n14 = 20;
        int n15 = 1;
        int[] nArray = new int[]{6, 10};
        String string2 = "CPS";
        this.E = new rE(n, string2, l12, nArray, n15, n14, n13, string, (Option)booleanOption);
        this.F = new BooleanOption("Limit", false, l16, "Limit clicks, strictly\nMakes high CPS harder to detect\n", (Option)this.z);
        this.G = new FloatOption("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            long l = bb ^ 0x231571842E39L;
            boolean bl = this.D.a() == e__.Vanilla;
            return bl;
        }, l15, this.z);
        this.H = new BooleanOption("RightClick", false, "Right Click");
        this.I = new BooleanOption("OnlyWhenHolding", false, l16, "Only click when holding right click", (Option)this.H);
        this.J = new rv_("StartDelay", new double[]{0.0, 0.0}, 0.0, (char)n10, 10.0, 0.1, "Delay before clicking on hold for OnlyWhenHolding", (char)n11, this.I::a, this.H, n12);
        this.K = new ModeOption("RightMode", e__.Normal, "Right Click Mode", l14, (Option)this.H);
        booleanOption = this.H;
        string = "Right clicks per second";
        n13 = 1;
        n14 = 20;
        n15 = 1;
        nArray = new int[]{6, 10};
        string2 = "CPS";
        this.L = new rE(n, string2, l12, nArray, n15, n14, n13, string, (Option)booleanOption);
        this.M = new BooleanOption("Limit", false, l16, "Limit clicks, strictly\nMakes high CPS harder to detect\n", (Option)this.H);
        this.N = new FloatOption("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            long l = bb ^ 0x33EC706BFCDBL;
            boolean bl = this.K.a() == e__.Vanilla;
            return bl;
        }, l15, this.H);
        this.O = new BooleanOption("NoPearls", false, l16, "Don't right click when holding pearls", (Option)this.H);
        this.P = new BooleanOption("NoRods", false, l16, "Don't right click when holding fishing rods", (Option)this.H);
        this.Q = new BooleanOption("NoBuckets", false, l16, "Don't right click when holding buckets", (Option)this.H);
        this.R = new BooleanOption("NoArmor", false, l16, "Don't right click when holding armor", (Option)this.H);
        this.S = new BooleanOption("NoContainers", false, l16, "Don't right click when looking at containers", (Option)this.H);
        this.T = new BooleanOption("NoEntities", false, l16, "Don't right click when looking at entities", (Option)this.H);
        this.U = new BooleanOption("DisableOnDeath", true, "Disable when you die");
        this.V = new BooleanOption("DisableOnTP", true, "Disable when you get teleported");
        this.W = new g5(this.D, this.E, this.F, this.G, l13);
        this.X = new g5(this.K, this.L, this.M, this.N, l13);
        this.Y = new tg_();
        this.Z = new tg_();
        this.aa = 0.0f;
        this.ad = true;
        this.ab = new HashMap();
        this.ab.put(lV.l.options.keyAttack, new Timer());
        this.ab.put(lV.l.options.keyUse, new Timer());
        this.ac = new HashMap();
        this.ac.put(lV.l.options.keyAttack, this.C);
        this.ac.put(lV.l.options.keyUse, this.J);
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.aa = 0.0f;
        this.ad = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=55)
    public void a(f4 f42) {
        block13: {
            long l = bb ^ 0x419DD669278BL;
            int n = nL.l();
            float f = this.aa - 0.0f;
            float f5 = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
            if (n == 0) {
                try {
                    if (f5 <= 0) break block13;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                f5 = (float)f42.a(new Object[0]);
            }
            if (f5 == false) {
                double d = (double)(this.aa * this.y.a(new Object[0]).floatValue()) * Math.random();
                double d9 = (double)(this.aa * this.y.a(new Object[0]).floatValue()) * Math.random();
                double d10 = Math.random() - 0.5;
                double d11 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
                if (n == 0) {
                    double d12;
                    if (d11 > 0) {
                        d *= -1.0;
                    }
                    d11 = (d12 = Math.random() - 0.5) == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
                }
                if (d11 > 0) {
                    d9 *= -1.0;
                }
                f42.d += d;
                f42.e += d9;
                f42.b(new Object[]{true});
                this.aa = 0.0f;
            }
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH gH2) {
        long l;
        block103: {
            long l10;
            long l11;
            block104: {
                lV lV2;
                block106: {
                    block101: {
                        long l12;
                        long l13;
                        block105: {
                            long l14;
                            block100: {
                                long l15 = l11 = bb ^ 0x487DCAF70C5EL;
                                long l16 = l15 ^ 0x4F95266B87D2L;
                                l10 = l15 ^ 0x25EF59F64D0BL;
                                l13 = l15 ^ 0x469D23ECC4F7L;
                                l = l15 ^ 0x39272718AF2CL;
                                l14 = l15 ^ 0x419A9827CC56L;
                                l12 = l15 ^ 0x5131D1BA8EE4L;
                                int n = nL.m();
                                Object[] objectArray = new Object[2];
                                objectArray[1] = l16;
                                objectArray[0] = a__.Vanilla;
                                if (gH2.a(objectArray)) {
                                    return;
                                }
                                try {
                                    if (lV.l.gui.screen() == null) break block100;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (lV.l.gui.screen() instanceof wo) break block100;
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l;
                                this.W.a(objectArray2);
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l;
                                this.X.a(objectArray3);
                                return;
                                if (true) { // pseudo catch (MatchException matchException)
                                    throw matchException;
                                }
                            }
                            if (this.ad) {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l;
                                this.W.a(objectArray);
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l;
                                this.X.a(objectArray4);
                                this.ad = false;
                            }
                            if (!this.H.a().booleanValue()) break block101;
                            boolean bl = lV.l.player.isUsingItem();
                            try {
                                if (bl) break block101;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (this.O.a().booleanValue()) {
                                try {
                                    if (lV.l.player.getMainHandItem().getItem() == Items.ENDER_PEARL) break block101;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                            }
                            if (this.P.a().booleanValue()) {
                                try {
                                    if (lV.l.player.getMainHandItem().getItem() == Items.FISHING_ROD) break block101;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                            }
                            if (this.Q.a().booleanValue()) {
                                boolean bl2 = lV.l.player.getMainHandItem().getItem() instanceof BucketItem;
                                if (!bl2) {
                                }
                                break block101;
                            }
                            lV lV3 = this;
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l14;
                            if (StringDecryptor.a("\u00fd", (Object)lV3, (Object)objectArray, (long)-4291930953940414240L, (long)l11) != false) break block101;
                            break block105;
                            if (true) { // pseudo catch (MatchException matchException)
                                throw matchException;
                            }
                        }
                        lV lV4 = this;
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l12;
                        if (StringDecryptor.a("\u00fd", (Object)lV4, (Object)objectArray, (long)-4042252581892013611L, (long)l11) == false) {
                        }
                        break block101;
                        lV lV5 = this;
                        Object[] objectArray5 = new Object[1];
                        objectArray5[0] = l13;
                        if (StringDecryptor.a("\u00fd", (Object)lV5, (Object)objectArray5, (long)-4072197841686383952L, (long)l11) != false) break block101;
                        Object[] objectArray6 = new Object[5];
                        objectArray6[4] = (boolean)this.I.a();
                        objectArray6[3] = gH2;
                        objectArray6[2] = l10;
                        objectArray6[1] = this.X;
                        objectArray6[0] = lV.l.options.keyUse;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-4047228255000136950L, (long)l11);
                        break block106;
                        if (true) { // pseudo catch (MatchException matchException)
                            throw matchException;
                        }
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    this.X.a(objectArray);
                }
                if (this.z.a().booleanValue()) {
                }
                break block103;
                boolean bl = lV.l.gameMode.isDestroying();
                if (!bl) {
                }
                break block103;
                try {
                    lV2 = this;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (lV2.A.a().booleanValue()) {
                    Item item = lV.l.player.getMainHandItem().getItem();
                    if (!lV.l.player.getMainHandItem().is(ItemTags.SWORDS)) {
                        boolean bl3 = item instanceof AxeItem;
                        try {
                            if (bl3) break block104;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (!(item instanceof TridentItem) && !(item instanceof MaceItem)) {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l;
                            this.W.a(objectArray);
                            return;
                        }
                    }
                }
            }
            Object[] objectArray = new Object[5];
            objectArray[4] = (boolean)this.B.a();
            objectArray[3] = gH2;
            objectArray[2] = l10;
            objectArray[1] = this.W;
            objectArray[0] = lV.l.options.keyAttack;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-4047228255000136950L, (long)l11);
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        this.W.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fY fY2) {
        block10: {
            long l = bb ^ 0x77D1993B276EL;
            long l10 = l ^ 0x3688D2F7EB63L;
            int n = nL.l();
            boolean bl = fY2.d instanceof DeathScreen;
            if (n == 0) {
                try {
                    if (!bl) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lV lV2 = this;
                bl = lV2.U.a();
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                this.m(objectArray);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        long l;
        long l10 = l = bb ^ 0x68AC6B27336CL;
        long l11 = l10 ^ 0x29F520EBFF61L;
        long l12 = l10 ^ 0x6CBD6D9A321CL;
        Packet packet = fV2.c;
        int n = nL.m();
        Packet packet2 = packet;
        if (n != 0) {
            try {
                if (!(packet2 instanceof ClientboundPlayerPositionPacket)) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            packet2 = packet;
        }
        ClientboundPlayerPositionPacket clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet2;
        int n10 = this.V.a().booleanValue();
        if (n != 0) {
            try {
                if (n10 == 0) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            n10 = r1.a(objectArray) ? 1 : 0;
        }
        if (n != 0) {
            try {
                if (n10 == 0) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n10 = clientboundPlayerPositionPacket.relatives().contains((Object)Relative.X) ? 1 : 0;
        }
        if (n != 0) {
            try {
                if (n10 == 0) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            double d = lV.l.player.position().distanceTo(clientboundPlayerPositionPacket.change().position()) - lc_.x.I.a(new Object[0]);
            n10 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        if (n10 <= 0) return;
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        this.m(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        Object var8_8 = null;
        String string;
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0L;
        long l12 = l10 ^ 0x1AC6F6172688L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        float f = this.Y.a(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        float f5 = this.Z.a(objectArray3);
        StringBuilder stringBuilder = new StringBuilder();
        reference var8_8 = StringDecryptor.a("r", (long)-4979822372250041522L, (long)l);
        float f10 = f - 0.0f;
        float f11 = f10 == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
        if (var8_8 == false) {
            float f12;
            block19: {
                try {
                    if (f11 <= 0) break block19;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                stringBuilder.append(String.format("%.1f", Float.valueOf(f))).append("L");
            }
            f11 = (f12 = f5 - 0.0f) == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
        }
        if (var8_8 == false) {
            block20: {
                block21: {
                    try {
                        if (f11 <= 0) break block20;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (!(f > 0.0f)) break block21;
                    stringBuilder.append(", ");
                }
                stringBuilder.append(String.format("%.1f", Float.valueOf(f5))).append("R");
            }
            f11 = stringBuilder.length();
        }
        if (f11 > 0) {
            string = stringBuilder.toString();
        } else {
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l11;
            string = super.b(objectArray4);
        }
        if (StringDecryptor.a("r", (long)-5131244993180966078L, (long)l) == false) return string;
        StringDecryptor.a("r", (int)(++var8_8), (long)-5139901440515847950L, (long)l);
        return string;
    }

    private boolean a(Object[] objectArray) {
        boolean bl;
        block10: {
            block9: {
                Equippable equippable;
                block8: {
                    long l;
                    block7: {
                        boolean bl2;
                        block6: {
                            l = (Long)objectArray[0];
                            l = bb ^ l;
                            CallSite callSite = StringDecryptor.a("r", (long)-4232805414780717230L, (long)l);
                            bl2 = this.R.a();
                            if (callSite == false) break block6;
                            if (bl2) break block7;
                            bl2 = false;
                        }
                        return bl2;
                    }
                    ItemStack itemStack = lV.l.player.getMainHandItem();
                    Equippable equippable2 = itemStack.get(DataComponents.EQUIPPABLE);
                    equippable = equippable2;
                    if (l <= 0L) break block8;
                    if (equippable == null) break block9;
                    equippable = equippable2;
                }
                if (!equippable.slot().isArmor()) break block9;
                bl = true;
                break block10;
            }
            bl = false;
        }
        return bl;
    }

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean c(Object[] objectArray) {
        boolean bl;
        block5: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-3565591035077249234L, (long)l);
            bl = this.T.a();
            if (callSite != false) return bl;
            if (bl) break block5;
            return false;
        }
        bl = lV.l.hitResult instanceof EntityHitResult;
        return bl;
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        bb = 97152264293736L;
        fb = new HashMap(13);
        x = new lV();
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

