/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.b8;
import dev.boze.client.bX;
import dev.boze.client.e__;
import dev.boze.client.fW;
import dev.boze.client.g5;
import dev.boze.client.gH;
import dev.boze.client.lc_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.rE;
import dev.boze.client.s_;
import dev.boze.client.tB;
import dev.boze.client.tO;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BoatItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.FireworkRocketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.LingeringPotionItem;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.SplashPotionItem;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class my_
extends Module {
    public static final my_ x;
    public static boolean y;
    private final ModeOption z;
    public final BooleanOption A;
    private final BooleanOption B;
    private final IntOption C;
    private final IntOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    public final BooleanOption K;
    private final ModeOption L;
    private final rE M;
    private final BooleanOption N;
    private final FloatOption O;
    private final BooleanOption P;
    private final BooleanOption Q;
    private final BooleanOption R;
    private final BooleanOption S;
    private final BooleanOption T;
    private int U;
    private int V;
    private final g5 W;
    private final Timer X;
    public static boolean Y;
    private static final long Z;
    private static final Map cb;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a() {
        long l = Z ^ 0x60EA95CB6BF0L;
        long l10 = l ^ 0x5EEE9AEB36F7L;
        String string = b8.b();
        try {
            if (this.z.a() != bX.Anarchy) return false;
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
            objectArray[0] = l10;
            if (lc_.x.b(objectArray)) return false;
        }
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b() {
        long l = Z ^ 0x488C52F45F05L;
        long l10 = l ^ 0x76885DD40202L;
        String string = b8.b();
        try {
            if (this.z.a() == bX.Ghost) return true;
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
            objectArray[0] = l10;
            if (!lc_.x.b(objectArray)) return false;
        }
        return true;
    }

    public my_() {
        long l;
        long l10 = l = Z ^ 0x393ED098554L;
        long l11 = l10 ^ 0x392FDA559AA1L;
        long l12 = l10 ^ 0x1080AFFFFF9EL;
        super("FastUse", "Removes item use delay", ModuleCategory.Misc, l12);
        this.z = new ModeOption("Mode", bX.Anarchy, "Mode for FastUse\n - Anarchy: Removes item use delay (Blatant)\n - Ghost: Auto-clicks for items (Legit)\n", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = Z ^ 0x2A078FD91857L;
                    long l10 = l ^ 0x140380F94550L;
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
        this.A = new BooleanOption("NCPStrict", true, "NCP Strict", this::a);
        this.B = new BooleanOption("GhostFix", true, "Ghost Fix", this::a);
        this.C = new IntOption("Delay", 0, 0, 5, 1, "Delay for fast use", this::a);
        this.D = new IntOption("StartDelay", 0, 0, 10, 1, "Delay to start fast use", this::a);
        this.E = new BooleanOption("FastXP", true, "XP faster", this::a);
        this.F = new BooleanOption("FastPlace", false, "Place blocks faster", this::a);
        this.G = new BooleanOption("FastCrystal", false, "Place crystals faster", this::a);
        this.H = new BooleanOption("FastEat", false, "Remove eat delay", this::a);
        this.I = new BooleanOption("FastThrow", false, "Throw snowballs, eggs, potions faster", this::a);
        this.J = new BooleanOption("NoCrystalPlace", false, "Prevent manual crystal placing", this::a);
        this.K = new BooleanOption("PacketEat", false, "Keep eating if you stop right clicking", this::a);
        this.L = new ModeOption("Clicking", e__.Normal, "Click mode", this::b);
        this.M = new rE("CPS", new int[]{10, 14}, 1, 20, 1, "Clicks per second", this::b);
        this.N = new BooleanOption("Limit", false, "Limit clicks, strictly\nMakes high CPS harder to detect\n", this::b);
        this.O = new FloatOption("CooldownOffset", 0.0f, -2.5f, 2.5f, 0.05f, "The offset for vanilla clicking", () -> {
            my_ my_2;
            long l = Z ^ 0x6B9F5EA9310FL;
            String string = b8.b();
            try {
                my_2 = this;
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
                if (!my_2.b()) return false;
            }
            try {
                if (this.L.a() != e__.Vanilla) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.P = new BooleanOption("XP", true, "XP bottles faster", this::b);
        this.Q = new BooleanOption("Blocks", false, "Place blocks faster", this::b);
        this.R = new BooleanOption("Crystals", false, "Place crystals faster", this::b);
        this.S = new BooleanOption("Rockets", false, "Use firework rockets faster", this::b);
        this.T = new BooleanOption("Throwables", false, "Throw eggs, snowballs, and splash potions faster", this::b);
        this.W = new g5(this.L, this.M, this.N, this.O, l11);
        this.X = new Timer();
        this.p = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PrePlayerTickEvent prePlayerTickEvent) {
        block32: {
            my_ my_2;
            boolean bl;
            Minecraft minecraft;
            long l = Z ^ 0x22A5054091D3L;
            long l10 = l ^ 0x20B8BB066BC3L;
            String string = b8.b();
            try {
                minecraft = my_.l;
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
                if (minecraft.level == null) return;
            }
            try {
                if (my_.l.player == null) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                bl = this.a();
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
                if (!bl) return;
            }
            int n = ++this.U;
            try {
                try {
                    if (n <= this.C.a(new Object[0])) return;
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
                    throw new RuntimeException(matchException4);
                }
            }
            {
                my_2 = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            boolean bl2 = my_2.d(objectArray);
            try {
                if (!bl2) break block32;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException5) {
                    try {
                        throw new RuntimeException(matchException5);
                    }
                    catch (MatchException matchException6) {
                        throw new RuntimeException(matchException6);
                    }
                }
            }
            {
                ++this.V;
                this.U = 0;
                if (((MinecraftClientAccessor)((Object)my_.l)).getItemUseCooldown() == 0) return;
            }
            try {
                if (this.V <= this.D.a(new Object[0])) return;
                ((MinecraftClientAccessor)((Object)my_.l)).setItemUseCooldown(0);
                return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException7) {
                    throw new RuntimeException(matchException7);
                }
            }
        }
        this.V = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH gH2) {
        boolean bl;
        boolean bl2;
        Minecraft minecraft;
        long l;
        long l10 = l = Z ^ 0x7F94EE26BEEBL;
        long l11 = l10 ^ 0x44F414C44309L;
        long l12 = l10 ^ 0x633E858EEBAL;
        long l13 = l10 ^ 0x324615B76BF7L;
        long l14 = l10 ^ 0x2E0E118595A6L;
        String string = b8.b();
        try {
            minecraft = my_.l;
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
            if (minecraft.level == null) return;
        }
        try {
            if (my_.l.player == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            bl2 = this.b();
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
            if (!bl2) return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l11;
        objectArray[0] = a__.Vanilla;
        boolean bl3 = gH2.a(objectArray);
        try {
            if (bl3) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            bl = this.c(objectArray2);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (bl) {
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = gH2;
                objectArray3[2] = this.W;
                objectArray3[1] = l14;
                objectArray3[0] = my_.l.options.keyUse;
                this.a(objectArray3);
                return;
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
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l13;
        this.W.a(objectArray4);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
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
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_8 = null;
        Object var12_7 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block45: {
            v0 = var2_2 = my_.Z ^ 15964279257618L;
            var4_3 = v0 ^ 9169541778373L;
            var6_4 = v0 ^ 36151628254121L;
            var8_5 = v0 ^ 73791608639994L;
            var10_6 = b8.b();
            try {
                v1 = my_.l;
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
                if (v1.player == null) return;
            }
            try {
                if (my_.l.level == null) {
                    return;
                }
            }
            catch (MatchException v4) {
                throw new RuntimeException(v4);
            }
            try {
                v5 = this.a();
            }
            catch (MatchException v6) {
                try {
                    throw new RuntimeException(v6);
                }
                catch (MatchException v7) {
                    throw new RuntimeException(v7);
                }
            }
            {
                if (v5 == false) return;
            }
            try {
                try {
                    if (!this.B.a().booleanValue()) { /* pseudo: GOTO lbl106 */ }
                }
                catch (MatchException v8) {
                    throw new RuntimeException(v8);
                }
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
                v11 = new Object[1];
                v11[0] = var4_3;
                v12 = new Object[2];
                v12[1] = var6_4;
                v12[0] = tB.c(v11).getItem();
                if (!this.a(v12)) { /* pseudo: GOTO lbl106 */ }
            }
            var12_7 = var1_1.c;
            try {
                v13 = var12_7;
            }
            catch (MatchException v14) {
                try {
                    throw new RuntimeException(v14);
                }
                catch (MatchException v15) {
                    throw new RuntimeException(v15);
                }
            }
            {
                if (!(v13 instanceof ServerboundUseItemOnPacket)) break block45;
            }
            var11_8 = (ServerboundUseItemOnPacket)var12_7;
            try {
                v16 = new Object[2];
                v16[1] = var11_8.getHitResult().getBlockPos();
                v16[0] = var8_5;
                if (s_.e(v16)) {
                    return;
                }
            }
            catch (MatchException v17) {
                throw new RuntimeException(v17);
            }
            var1_1.a(new Object[0]);
        }
        try {
            return;
lbl106:
            // 2 sources

            v18 = this.J.a();
        }
        catch (MatchException v19) {
            throw new RuntimeException(v19);
        }
        try {
            try {
                if (v18 == false) return;
            }
            catch (MatchException v20) {
                throw new RuntimeException(v20);
            }
            v21 = var1_1.c instanceof ServerboundUseItemOnPacket;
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
            v24 = my_.l.player.getItemInHand(((ServerboundUseItemOnPacket)var1_1.c).getHand()).getItem() instanceof EndCrystalItem;
        }
        catch (MatchException v25) {
            throw new RuntimeException(v25);
        }
        try {
            if (v24 == false) return;
        }
        catch (MatchException v26) {
            throw new RuntimeException(v26);
        }
        try {
            if (my_.Y) {
            }
            // pseudo: GOTO lbl158
        }
        catch (MatchException v27) {
            throw new RuntimeException(v27);
        }
        try {
            my_.Y = false;
            return;
lbl158:
            // 1 sources

            var1_1.b(new Object[]{true});
            return;
        }
        catch (MatchException v28) {
            throw new RuntimeException(v28);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        Item item = (Item)objectArray[0];
        long l = (Long)objectArray[1];
        l = Z ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)8541871629787346085L, (long)l);
        boolean bl = item instanceof ExperienceBottleItem;
        if (callSite == null) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = item instanceof BoatItem;
        if (bl2) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        Object object;
        block90: {
            CallSite callSite;
            boolean bl;
            Item item;
            CallSite callSite2;
            Item item2;
            long l;
            long l10;
            block88: {
                block89: {
                    CallSite callSite3;
                    block85: {
                        block86: {
                            CallSite callSite4;
                            block82: {
                                block83: {
                                    CallSite callSite5;
                                    block79: {
                                        block80: {
                                            l10 = (Long)objectArray[0];
                                            l = (l10 = Z ^ l10) ^ 0x28D55F92C07AL;
                                            item2 = my_.l.player.getMainHandItem().getItem();
                                            callSite2 = StringDecryptor.a("r", (long)6296178786199934287L, (long)l10);
                                            item = my_.l.player.getOffhandItem().getItem();
                                            bl = this.P.a();
                                            if (callSite2 != null) {
                                                block78: {
                                                    try {
                                                        if (!bl) break block78;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    boolean bl2 = item2 instanceof ExperienceBottleItem;
                                                    if (bl2) return true;
                                                    bl = item instanceof ExperienceBottleItem;
                                                    callSite5 = callSite2;
                                                    if (l10 <= 0L) break block79;
                                                    if (callSite5 == null) break block80;
                                                    if (bl) {
                                                        return true;
                                                    }
                                                }
                                                bl = this.Q.a();
                                            }
                                        }
                                        callSite5 = callSite2;
                                    }
                                    if (callSite5 != null) {
                                        block81: {
                                            try {
                                                if (!bl) break block81;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            boolean bl3 = item2 instanceof BlockItem;
                                            if (callSite2 == null) return bl3;
                                            if (bl3) return true;
                                            bl = item instanceof BlockItem;
                                            callSite4 = callSite2;
                                            if (l10 <= 0L) break block82;
                                            if (callSite4 == null) break block83;
                                            if (bl) {
                                                return true;
                                            }
                                        }
                                        bl = this.R.a();
                                    }
                                }
                                callSite4 = callSite2;
                            }
                            if (callSite4 != null) {
                                block84: {
                                    try {
                                        if (!bl) break block84;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    boolean bl4 = item2 instanceof EndCrystalItem;
                                    if (callSite2 == null) return bl4;
                                    if (bl4) return true;
                                    bl = item instanceof EndCrystalItem;
                                    callSite3 = callSite2;
                                    if (l10 < 0L) break block85;
                                    if (callSite3 == null) break block86;
                                    if (bl) {
                                        return true;
                                    }
                                }
                                bl = this.S.a();
                            }
                        }
                        callSite3 = callSite2;
                    }
                    if (callSite3 != null) {
                        block87: {
                            try {
                                if (!bl) break block87;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            boolean bl5 = item2 instanceof FireworkRocketItem;
                            if (callSite2 == null) return bl5;
                            if (bl5) return true;
                            bl = item instanceof FireworkRocketItem;
                            callSite = callSite2;
                            if (l10 < 0L) break block88;
                            if (callSite == null) break block89;
                            if (bl) {
                                return true;
                            }
                        }
                        bl = this.T.a();
                    }
                }
                callSite = callSite2;
            }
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
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = item2;
            objectArray2[0] = l;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)6113299989721758967L, (long)l10);
            if (callSite2 == null) return (boolean)object;
            if (object != false) break block90;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = item;
            objectArray3[0] = l;
            CallSite callSite6 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)6113299989721758967L, (long)l10);
            if (callSite6 == false) return false;
        }
        object = true;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Item item = (Item)objectArray[1];
        l = Z ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)3178636705512255027L, (long)l);
        boolean bl = item instanceof EggItem;
        if (callSite == null) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = item instanceof SnowballItem;
        if (bl2) return true;
        boolean bl3 = item instanceof SplashPotionItem;
        if (bl3) return true;
        boolean bl4 = item instanceof LingeringPotionItem;
        if (bl4) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] objectArray) {
        Object object;
        block95: {
            CallSite callSite;
            boolean bl;
            CallSite callSite2;
            Item item;
            Item item2;
            long l;
            long l10;
            block93: {
                block94: {
                    CallSite callSite3;
                    long l11;
                    block90: {
                        block91: {
                            CallSite callSite4;
                            block86: {
                                block87: {
                                    CallSite callSite5;
                                    block82: {
                                        block83: {
                                            l10 = (Long)objectArray[0];
                                            long l12 = l10 = Z ^ l10;
                                            l = l12 ^ 0x536FE7AA6A3BL;
                                            l11 = l12 ^ 0x28E196280A86L;
                                            item2 = my_.l.player.getMainHandItem().getItem();
                                            item = my_.l.player.getOffhandItem().getItem();
                                            callSite2 = StringDecryptor.a("r", (long)-206604256907313394L, (long)l10);
                                            bl = this.E.a();
                                            if (callSite2 != null) {
                                                block81: {
                                                    try {
                                                        if (!bl) break block81;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    boolean bl2 = item2 instanceof ExperienceBottleItem;
                                                    if (bl2) return true;
                                                    bl = item instanceof ExperienceBottleItem;
                                                    callSite5 = callSite2;
                                                    if (l10 < 0L) break block82;
                                                    if (callSite5 == null) break block83;
                                                    if (bl) {
                                                        return true;
                                                    }
                                                }
                                                bl = this.F.a();
                                            }
                                        }
                                        callSite5 = callSite2;
                                    }
                                    if (callSite5 != null) {
                                        block84: {
                                            block85: {
                                                try {
                                                    if (!bl) break block84;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                boolean bl3 = item2 instanceof BlockItem;
                                                if (callSite2 == null) return bl3;
                                                if (l10 <= 0L) return bl3;
                                                if (bl3) break block85;
                                                bl = item instanceof BlockItem;
                                                callSite4 = callSite2;
                                                if (l10 <= 0L) break block86;
                                                if (callSite4 == null) break block87;
                                                if (!bl) break block84;
                                            }
                                            ((MinecraftClientAccessor)((Object)my_.l)).setItemUseCooldown(0);
                                            return true;
                                        }
                                        bl = this.G.a();
                                    }
                                }
                                callSite4 = callSite2;
                            }
                            if (callSite4 != null) {
                                block88: {
                                    block89: {
                                        try {
                                            if (!bl) break block88;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        boolean bl4 = item2 instanceof EndCrystalItem;
                                        if (callSite2 == null) return bl4;
                                        if (l10 < 0L) return bl4;
                                        if (bl4) break block89;
                                        bl = item instanceof EndCrystalItem;
                                        callSite3 = callSite2;
                                        if (l10 < 0L) break block90;
                                        if (callSite3 == null) break block91;
                                        if (!bl) break block88;
                                    }
                                    ((MinecraftClientAccessor)((Object)my_.l)).setItemUseCooldown(0);
                                    return true;
                                }
                                bl = this.H.a();
                            }
                        }
                        callSite3 = callSite2;
                    }
                    if (callSite3 != null) {
                        block92: {
                            try {
                                if (!bl) break block92;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = my_.l.player.getMainHandItem();
                            objectArray2[0] = l11;
                            bl = tO.a(objectArray2);
                            callSite = callSite2;
                            if (l10 <= 0L) break block93;
                            if (callSite == null) break block94;
                            if (!bl) break block92;
                            ((MinecraftClientAccessor)((Object)my_.l)).setItemUseCooldown(0);
                            return true;
                        }
                        bl = this.I.a();
                    }
                }
                callSite = callSite2;
            }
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
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = item2;
            objectArray3[0] = l;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-101412038504671562L, (long)l10);
            if (callSite2 == null) return (boolean)object;
            if (l10 < 0L) return (boolean)object;
            if (object != false) break block95;
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = item;
            objectArray4[0] = l;
            CallSite callSite6 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-101412038504671562L, (long)l10);
            if (callSite6 == false) return false;
        }
        ((MinecraftClientAccessor)((Object)l)).setItemUseCooldown(0);
        object = true;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        Z = 110861969373958L;
        cb = new HashMap(13);
        x = new my_();
        y = false;
        Y = false;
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

