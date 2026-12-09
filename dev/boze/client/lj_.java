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
import dev.boze.client.Option;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dN;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.gH;
import dev.boze.client.lg_;
import dev.boze.client.r1;
import dev.boze.client.sL;
import dev.boze.client.tB;
import dev.boze.client.tP;
import dev.boze.client.tp_;
import dev.boze.client.tr_;
import dev.boze.client.ts_;
import dev.boze.client.uf_;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import dev.boze.client.v__;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lj_
extends Module {
    public static final lj_ x;
    private final ModeOption y;
    private final BooleanOption z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final ModeOption C;
    private final BooleanOption D;
    private final IntOption E;
    public final BooleanOption F;
    public final FloatOption G;
    public final BooleanOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private float K;
    private int L;
    private boolean M;
    private static final long N;
    private static final Map Q;

    public lj_() {
        long l;
        long l10 = l = N ^ 0x63E7AFFB1B3FL;
        long l11 = l10 ^ 0x761421BE50A5L;
        int n = (int)(l11 >>> 32);
        int n10 = (int)(l11 << 32 >>> 48);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x54DE08B68CEEL;
        long l13 = l10 ^ 0x169B2A8557FEL;
        super("AutoMend", "Automatically mends your armor", ModuleCategory.Combat, l13);
        this.y = new ModeOption("Mode", RotationMode.NCP, "Interaction mode");
        this.z = new BooleanOption("Rotate", true, "Rotate");
        this.A = new BooleanOption("TickShift", false, "Always TickShift rotations\nWill flag on most servers\n", () -> {
            boolean bl;
            lj_ lj_2;
            long l = N ^ 0x362E329998D3L;
            int[] nArray = v__.b();
            try {
                lj_2 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            try {
                bl = lj_2.z.a();
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new BooleanOption("Swing", true, "Swing");
        this.C = new ModeOption("Swap", dN.Silent, "Auto swap mode");
        this.D = new BooleanOption("MultiTask", false, "Throw XP while already using items");
        this.E = new IntOption("Delay", 1, 0, 4, 1, "Delay for throwing XP");
        this.F = new BooleanOption("MendRemove", true, "Remove armor when mending using AutoArmor");
        this.G = new FloatOption("Threshold", 1.0f, 0.5f, 1.0f, n, 0.01f, "Durability threshold for removing mended armor\n1.0 = 100% (fully repaired)\n0.95 = 95% (remove slightly early)\n", (short)n10, this.F, n11);
        this.H = new BooleanOption("UseXCarry", false, l12, "Move mended armor to XCarry slots first\nFalls back to regular inventory if no XCarry slot is available\nRequires XCarry to be enabled\n", (Option)this.F);
        this.I = new BooleanOption("DamageDisable", true, "Disable on damage");
        this.J = new BooleanOption("CrystalDisable", true, "Disable when crystals placed nearby");
        this.M = false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x288D2387FEB3L;
        long l12 = l10 ^ 0x6DC56EF633CEL;
        CallSite callSite = StringDecryptor.a("r", (long)-379796809992056598L, (long)l);
        if (callSite == null) {
            block6: {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l12;
                    if (r1.a(objectArray2)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-431489584630601287L, (long)l);
                return;
            }
            this.M = false;
            this.K = lj_.l.player.getHealth() + lj_.l.player.getAbsorptionAmount();
        }
    }

    @Override
    public void l() {
        boolean bl;
        int[] nArray = v__.b();
        try {
            bl = this.M;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        try {
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        try {
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException4) {
                throw new RuntimeException(matchException4);
            }
        }
        try {
            if (!bl) {
                lj_.l.player.connection.send(new ServerboundContainerClosePacket(0));
            }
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
    @Override
    public boolean n(Object[] objectArray) {
        long l;
        boolean bl;
        block23: {
            bl = (Boolean)objectArray[0];
            long l10 = (Long)objectArray[1];
            long l11 = l10;
            long l12 = l11 ^ 0x151456F5034FL;
            long l13 = l11 ^ 0x505C1B84CE32L;
            long l14 = l11 ^ 0x456CBA05DA54L;
            l = l11 ^ 0L;
            CallSite callSite = StringDecryptor.a("r", (long)524261752128023830L, (long)l10);
            try {
                if (!bl) break block23;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l13;
            boolean bl2 = r1.a(objectArray2);
            if (bl2) {
                boolean bl3 = false;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l14;
                objectArray3[0] = lj_.l.player;
                for (ItemStack itemStack : tp_.a(objectArray3)) {
                    try {
                        if (itemStack.isEmpty()) continue;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    boolean bl4 = itemStack.isDamaged();
                    if (!bl4) continue;
                    bl3 = true;
                    break;
                }
                if (!bl3) {
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l12;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)576239867281609797L, (long)l10);
                    return false;
                }
            }
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = bl;
        return super.n(objectArray5);
    }

    @EventHandler(priority=5)
    public void a(RotationEvent rotationEvent) {
        int n;
        long l = N ^ 0x2A82BA7BD0D4L;
        long l10 = l ^ 0x313C20415CBCL;
        int[] nArray = v__.b();
        try {
            if (rotationEvent.a(new Object[0]) != this.y.a()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            n = this.L;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        try {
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
                    throw new RuntimeException(matchException4);
                }
            }
        }
        try {
            if (n == 0) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                this.m(objectArray);
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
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
        try {
            if (this.z.a().booleanValue()) {
                rotationEvent.f = 90.0f;
                rotationEvent.b(new Object[]{true});
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @EventHandler(priority=110)
    public void a(gH gH2) {
        int[] nArray = v__.b();
        try {
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        boolean bl;
        boolean bl2;
        long l;
        long l10;
        block65: {
            InteractionHand interactionHand;
            LocalPlayer localPlayer;
            block68: {
                block66: {
                    Object object;
                    long l11;
                    long l12;
                    long l13;
                    long l14;
                    Float f;
                    long l15;
                    block64: {
                        long l16;
                        block61: {
                            block62: {
                                boolean bl3;
                                long l17;
                                block67: {
                                    boolean bl4;
                                    block63: {
                                        long l18;
                                        long l19;
                                        long l20;
                                        long l21;
                                        long l22;
                                        block60: {
                                            l15 = (Long)objectArray[0];
                                            f = (Float)objectArray[1];
                                            long l23 = l15 = N ^ l15;
                                            l14 = l23 ^ 0x465BE1792077L;
                                            l22 = l23 ^ 0x6B3976D83809L;
                                            l13 = l23 ^ 0x94AB29D632EL;
                                            l10 = l23 ^ 0x77DAB5E941CL;
                                            l12 = l23 ^ 0x4174CB23DCC2L;
                                            l16 = l23 ^ 0x1AD9DC30AB02L;
                                            l21 = l23 ^ 0x3D58B6BDEBC3L;
                                            l20 = l23 ^ 0xED16FE1CEECL;
                                            l19 = l23 ^ 0xAE777668DE4L;
                                            l18 = l23 ^ 0x787A7BE19170L;
                                            l17 = l23 ^ 0x76992C22522BL;
                                            l11 = l23 ^ 0x27CAC6FF2079L;
                                            l = l23 ^ 0x4527E0C70A2CL;
                                            CallSite callSite = StringDecryptor.a("r", (long)2629783352053730862L, (long)l15);
                                            try {
                                                if (this.L >= this.E.a(new Object[0])) break block60;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            ++this.L;
                                            return;
                                        }
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l20;
                                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)2827209579745675842L, (long)l15) == false) {
                                            return;
                                        }
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = l19;
                                        objectArray3[0] = (boolean)this.D.a();
                                        if (StringDecryptor.a("r", (Object)objectArray3, (long)2757868135893220289L, (long)l15) != false) {
                                            return;
                                        }
                                        Object[] objectArray4 = new Object[1];
                                        objectArray4[0] = l22;
                                        if (StringDecryptor.a("r", (Object)objectArray4, (long)2717245690366230247L, (long)l15) != false) {
                                            return;
                                        }
                                        bl2 = this.C.a() == dN.Silent;
                                        bl = false;
                                        try {
                                            if (!bl2) break block61;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        boolean bl5 = this.M;
                                        if (!bl5) break block61;
                                        Object[] objectArray5 = new Object[1];
                                        objectArray5[0] = l18;
                                        if (tB.a(objectArray5) != this) break block62;
                                        Object[] objectArray6 = new Object[1];
                                        objectArray6[0] = l21;
                                        if (tB.c(objectArray6).getItem() != Items.EXPERIENCE_BOTTLE) break block63;
                                        bl4 = true;
                                        break block67;
                                    }
                                    bl4 = bl3 = false;
                                }
                                if (bl3) {
                                    Object[] objectArray7 = new Object[1];
                                    objectArray7[0] = l17;
                                    Object[] objectArray8 = new Object[5];
                                    objectArray8[4] = tB.b(objectArray7);
                                    objectArray8[3] = l12;
                                    objectArray8[2] = (dN)this.C.a();
                                    objectArray8[1] = 110;
                                    objectArray8[0] = this;
                                    tB.f(objectArray8);
                                    bl = true;
                                    object = false;
                                    break block64;
                                } else {
                                    Object[] objectArray9 = new Object[2];
                                    objectArray9[1] = l;
                                    objectArray9[0] = this;
                                    tB.i(objectArray9);
                                    this.M = false;
                                    Object[] objectArray10 = new Object[1];
                                    objectArray10[0] = l16;
                                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)2650629154178725799L, (long)l15);
                                }
                                break block64;
                            }
                            this.M = false;
                            Object[] objectArray11 = new Object[1];
                            objectArray11[0] = l16;
                            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)2650629154178725799L, (long)l15);
                            break block64;
                        }
                        Object[] objectArray12 = new Object[1];
                        objectArray12[0] = l16;
                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)2650629154178725799L, (long)l15);
                    }
                    if (!bl) {
                        if (object == -1) {
                            Object[] objectArray13 = new Object[2];
                            objectArray13[1] = l11;
                            objectArray13[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)2745307158647665785L, (long)l15)), "No XP bottles found", dv_.WARNING, dR.Yellow);
                            uq_.a(objectArray13);
                            Object[] objectArray14 = new Object[1];
                            objectArray14[0] = l14;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray14, (long)2650197219905451901L, (long)l15);
                            return;
                        }
                        Object[] objectArray15 = new Object[5];
                        objectArray15[4] = (int)object;
                        objectArray15[3] = l12;
                        objectArray15[2] = (dN)this.C.a();
                        objectArray15[1] = 110;
                        objectArray15[0] = this;
                        if (!tB.f(objectArray15)) {
                            return;
                        }
                        if (bl2) {
                            this.M = true;
                        }
                    }
                    if (f != null) {
                        lj_.l.player.connection.send(new ServerboundMovePlayerPacket.PosRot(lj_.l.player.getX(), lj_.l.player.getY(), lj_.l.player.getZ(), f.floatValue(), 90.0f, lj_.l.player.onGround(), lj_.l.player.horizontalCollision));
                    }
                    Object[] objectArray16 = new Object[2];
                    objectArray16[1] = l13;
                    objectArray16[0] = object == -2 ? InteractionHand.OFF_HAND : InteractionHand.MAIN_HAND;
                    uf_.a(objectArray16);
                    try {
                        if (!this.B.a().booleanValue()) break block65;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    localPlayer = lj_.l.player;
                    if (object != -2) break block66;
                    interactionHand = InteractionHand.OFF_HAND;
                    break block68;
                }
                interactionHand = InteractionHand.MAIN_HAND;
            }
            localPlayer.swing(interactionHand);
        }
        this.L = 0;
        if (!bl2) {
            Object[] objectArray17 = new Object[2];
            objectArray17[1] = l;
            objectArray17[0] = this;
            tB.i(objectArray17);
        }
        if (lg_.x.M.a() == false) return;
        Object[] objectArray18 = new Object[1];
        objectArray18[0] = l10;
        if (ts_.a(objectArray18)) return;
        if (bl) return;
        lj_.l.player.connection.send(new ServerboundContainerClosePacket(0));
    }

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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PostPlayerTickEvent var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object[] v17 = new Object[0];
        Object v18 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var11_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_6 = null;
        Object var9_5 = null;
        block29: {
            block28: {
                v0 = var2_2 = lj_.N ^ 129488884132537L;
                var4_3 = v0 ^ 121471888942801L;
                var6_4 = v0 ^ 22322170975492L;
                var9_5 = lj_.l.player.getHealth() + lj_.l.player.getAbsorptionAmount();
                var8_6 = v__.b();
                try {
                    v1 = this.I.a();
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
                                throw new RuntimeException(v5);
                            }
                        }
                    }
                }
                {
                    if (!v1) break block28;
                    cfr_temp_0 = var9_5 - this.K;
                    // pseudo: if ((cfr_temp_0 == 0.0f ? 0 : (cfr_temp_0 < 0.0f ? -1 : 1)) >= 0) goto lbl41
                }
                // 1 sources

                {
                    v6 = new Object[1];
                    v6[0] = var4_3;
                    this.m(v6);
                    return;
                }
            }
            try {
                v7 = this.J.a();
            }
            catch (MatchException v8) {
                throw new RuntimeException(v8);
            }
            if (!v7) break block29;
            for (Entity var11_8 : lj_.l.level.entitiesForRendering()) {
                try {
                    try {
                        v9 = var11_8 instanceof EndCrystal;
                    }
                    catch (MatchException v10) {
                        throw new RuntimeException(v10);
                    }
                }
                catch (MatchException v11) {
                    try {
                        throw new RuntimeException(v11);
                    }
                    catch (MatchException v12) {
                        throw new RuntimeException(v12);
                    }
                }
                {
                    if (!v9) continue;
                }
                try {
                    try {
                        cfr_temp_1 = var11_8.distanceTo(lj_.l.player) - 6.0f;
                        if ((cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 < 0.0f ? -1 : 1)) >= 0) continue;
                    }
                    catch (MatchException v13) {
                        throw new RuntimeException(v13);
                    }
                    v14 = new Object[3];
                    v14[2] = var11_8.position();
                    v14[1] = var6_4;
                    v14[0] = lj_.l.player;
                    cfr_temp_2 = sL.c(v14) - Math.min(2.0f, var9_5);
                    v15 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                }
                catch (MatchException v16) {
                    throw new RuntimeException(v16);
                }
                try {
                    if (v15 < 0) continue;
                    v17 = new Object[1];
                    v17[0] = var4_3;
                    this.m(v17);
                }
                catch (MatchException v18) {
                    throw new RuntimeException(v18);
                }
            }
        }
        this.K = var9_5;
    }

    static {
        N = 3005802188045L;
        Q = new HashMap(13);
        x = new lj_();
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

