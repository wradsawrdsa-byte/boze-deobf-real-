/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Boze;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a__;
import dev.boze.client.az_;
import dev.boze.client.dJ;
import dev.boze.client.dP;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.f4;
import dev.boze.client.fV;
import dev.boze.client.g2;
import dev.boze.client.g4;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.gT;
import dev.boze.client.hb_;
import dev.boze.client.j_;
import dev.boze.client.lN;
import dev.boze.client.oA;
import dev.boze.client.oh_;
import dev.boze.client.ok_;
import dev.boze.client.ol_;
import dev.boze.client.om_;
import dev.boze.client.oo_;
import dev.boze.client.op_;
import dev.boze.client.oq_;
import dev.boze.client.ot_;
import dev.boze.client.ov_;
import dev.boze.client.ow_;
import dev.boze.client.ox_;
import dev.boze.client.oy_;
import dev.boze.client.oz_;
import dev.boze.client.qs_;
import dev.boze.client.r1;
import dev.boze.client.rP;
import dev.boze.client.tB;
import dev.boze.client.tD;
import dev.boze.client.uX;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Position;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lK
extends Module
implements j_ {
    public static final lK x;
    private final g4 y;
    public static boolean z;
    public static boolean A;
    public final ox_ B;
    public final oh_ C;
    public final oz_ D;
    public final uX E;
    public final oo_ F;
    public final ov_ G;
    public final ok_ H;
    public final BooleanOption I;
    public final rP J;
    public final BooleanOption K;
    public final BooleanOption L;
    public final IntOption M;
    public final BooleanOption N;
    public final BooleanOption O;
    public final BooleanOption P;
    public final BooleanOption Q;
    public final IntOption R;
    public final FloatOption S;
    public final FloatOption T;
    public final FloatOption U;
    public final BooleanOption V;
    public final FloatOption W;
    public final FloatOption X;
    public final FloatOption Y;
    public final ot_ Z;
    public boolean aa;
    public final op_ ab;
    public final om_ ac;
    public final ol_ ad;
    public oq_ ae;
    public final ow_ af;
    private oy_ ag;
    public final oA ah;
    private static final long bb;
    private static final Map fb;

    @Override
    public g2 a(Object[] objectArray) {
        return this.y;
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x4905FFD882D5L;
        CallSite callSite = StringDecryptor.a("r", (long)960007196126242331L, (long)l);
        Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
        if (callSite == false) {
            try {
                if (object == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.B.b.a();
        }
        if (callSite == false) {
            try {
                if (object == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            ox_ ox_2 = this.B;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            object = ox_2.d.a(objectArray2);
        }
        if (object == false) return false;
        ox_ ox_3 = this.B;
        if (callSite == false) {
            try {
                if (ox_3.r == null) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            ox_3 = this.B;
        }
        boolean bl = ox_3.c.a((Object[])new Object[0]).b instanceof qs_;
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    }

    public lK() {
        long l;
        long l10 = l = bb ^ 0x5D42518FBDEFL;
        long l11 = l10 ^ 0x3234A095BAADL;
        long l12 = l10 ^ 0x56322EE8AF2AL;
        long l13 = l10 ^ 0x2D36B0A64C3AL;
        long l14 = l10 ^ 0x1619B992653AL;
        long l15 = l10 ^ 0x1DB2D6DE7E31L;
        int n = (int)(l15 >>> 32);
        int n10 = (int)(l15 << 32 >>> 48);
        int n11 = (int)(l15 << 48 >>> 48);
        long l16 = l10 ^ 0x3F78FFD6A27AL;
        long l17 = l10 ^ 0x4DBC460F99F8L;
        long l18 = l10 ^ 0x87C5656233BL;
        long l19 = l10 ^ 0x69FBCA0CBCD7L;
        int n12 = (int)(l19 >>> 56);
        long l20 = l19 << 8 >>> 8;
        long l21 = l10 ^ 0x369D47706FEL;
        int n13 = (int)(l21 >>> 32);
        int n14 = (int)(l21 << 32 >>> 48);
        int n15 = (int)(l21 << 48 >>> 48);
        long l22 = l10 ^ 0x67D905009C0L;
        long l23 = l22 >>> 32;
        int n16 = (int)(l22 << 32 >>> 32);
        long l24 = l10 ^ 0x69A511CE2863L;
        long l25 = l10 ^ 0x17D0279E0448L;
        long l26 = l10 ^ 0x7D3DDDE5796AL;
        long l27 = l10 ^ 0x560F051B7867L;
        int n17 = (int)(l27 >>> 32);
        int n18 = (int)(l27 << 32 >>> 48);
        int n19 = (int)(l27 << 48 >>> 48);
        super("AutoCrystal", "Automatically places and breaks crystals to attack enemies\nGhost mode is experimental, please report any issues to the developers\nAdvanced settings are pre-configured to optimal options, only change if expert\n", ModuleCategory.Combat, l26);
        this.y = new g4(this, (byte)n12, l20);
        this.B = new ox_(this, l13);
        this.C = new oh_(l12, this);
        this.D = new oz_(this, l18);
        this.E = new uX();
        this.F = new oo_(this, n13, (short)n14, n15);
        this.G = new ov_(l25, this);
        this.H = new ok_(this, l24);
        this.I = new BooleanOption("ProMode", false, "Show advanced options", () -> false);
        this.J = new rP("Advanced", "Advanced options\nDon't touch them unless you know what you're doing\n.set autocrystal promode false to hide\n", this.I::a);
        this.K = new BooleanOption("DelaySync", false, l16, "Sync delays to server TPS", (Option)this.J);
        this.L = new BooleanOption("PlaceSync", true, l16, "Sync placements to once a cycle\nFor context; cycle = targeting calculation to damage applied time\nImproves performance and consistency\n", (Option)this.J);
        this.M = new IntOption(n17, (short)n18, "EnemyHitTicks", 0, (char)n19, 0, 20, 0, "Amount of ticks to assume the enemy hit their (new) crystal for\nWhen a crystal spawns, even if you don't hit it, it will be considered dead\n", this.J);
        this.N = new BooleanOption("DontBreak", false, l16, "Don't break crystals", (Option)this.J);
        this.O = new BooleanOption("DontPlace", false, l16, "Don't place crystals", (Option)this.J);
        this.P = new BooleanOption("Protocol", false, l16, "1.12 Placement", (Option)this.J);
        this.Q = new BooleanOption("DamageSync", false, l16, "Sync damage calculations to server damage ticks", (Option)this.J);
        this.R = new IntOption(n17, (short)n18, "ExtraLimit", 0, (char)n19, 0, 3, 1, "Additional attack limit", this.J);
        this.S = new FloatOption("TicksExisted", 0.0f, 0.0f, 25.0f, n, 0.1f, "Min ticks to wait after a crystal's spawn before attacking it", (short)n10, this.J, n11);
        this.T = new FloatOption("TargetRange", 8.0f, 4.0f, 16.0f, n, 0.5f, "Range from which to select targets", (short)n10, this.J, n11);
        this.U = new FloatOption("CrystalRange", 6.0f, 1.0f, 16.0f, n, 0.5f, "Max range from target to place crystals\nTechnical detail: union, not intersection with target range", (short)n10, this.J, n11);
        this.V = new BooleanOption("AutoMinDmg", false, l16, "Automatically choose min damage", (Option)this.J);
        this.W = new FloatOption("HoleMinDmg", 1.2f, 0.0f, 20.0f, 0.1f, "Minimum amount of damage for players in holes", this.V::a, l14, this.J);
        this.X = new FloatOption("StillMinDmg", 6.3f, 0.0f, 20.0f, 0.1f, "Minimum amount of damage for still players", this.V::a, l14, this.J);
        this.Y = new FloatOption("MovingMinDmg", 7.0f, 0.0f, 20.0f, 0.1f, "Minimum amount of damage for moving players", this.V::a, l14, this.J);
        this.Z = new ot_(l11, this);
        this.aa = false;
        this.ab = new op_(this);
        this.ac = new om_(this);
        this.ad = new ol_(this, l17);
        this.ae = new oq_();
        this.af = new ow_(this);
        this.ag = new oy_(this);
        this.ah = new oA(l23, n16, this);
        Boze.d.subscribe(this.B);
        this.j(new Object[]{new Option[]{this.B.o}});
        this.p = true;
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x1A6011C5E0FL;
        long l12 = l10 ^ 0x7756AC0C3FCCL;
        int n = (int)(l12 >>> 32);
        int n10 = (int)(l12 << 32 >>> 48);
        int n11 = (int)(l12 << 48 >>> 48);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        StringDecryptor.a("\u00fd", (Object)this.y, (Object)objectArray2, (long)-492849481452942200L, (long)l);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = (int)((char)n11);
        objectArray3[1] = (int)((short)n10);
        objectArray3[0] = n;
        StringDecryptor.a("\u00fd", (Object)this.ah, (Object)objectArray3, (long)-556173862413461437L, (long)l);
        StringDecryptor.a("\u00fd", (Object)this.B, (Object)new Object[0], (long)-445752768391799856L, (long)l);
        StringDecryptor.a("\u00fd", (Object)this.C, (Object)new Object[0], (long)-323365758055885068L, (long)l);
        StringDecryptor.a("\u00fd", (Object)this.C, (Object)new Object[0], (long)-482056689267899803L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        long l;
        long l10 = l = bb ^ 0x2339FBA104C9L;
        long l11 = l10 ^ 0x28CC25FECD98L;
        long l12 = l10 ^ 0x53A5F217B1E2L;
        long l13 = l10 ^ 0x48243AD9CCC8L;
        long l14 = l10 ^ 0x634847944258L;
        long l15 = l10 ^ 0x6EF869312ABEL;
        int n = oz_.b();
        Object[] objectArray = new Object[1];
        objectArray[0] = l14;
        this.y.b(objectArray);
        int n10 = n;
        this.C.d(new Object[0]);
        if (n10 == 0) {
            block12: {
                block13: {
                    try {
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l11;
                        if (!r1.a(objectArray2)) break block12;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l13;
                    if (!tB.c(objectArray3)) break block13;
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l12;
                    if (tB.a(objectArray4) != this) break block13;
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = l15;
                    objectArray5[0] = this;
                    tB.i(objectArray5);
                }
                lN.x.b(new Object[0]);
            }
            this.C.f(new Object[0]);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(gT gT2) {
        lK lK2;
        long l;
        block5: {
            block6: {
                long l10;
                long l11 = l10 = bb ^ 0x19F60BDB4D0EL;
                long l12 = l11 ^ 0x2282CA06E8BEL;
                l = l11 ^ 0x6894B607E3CDL;
                int n = oz_.c();
                lK2 = this;
                if (n == 0) break block5;
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                if (!lK2.y.a(objectArray)) break block6;
                return;
            }
            lK2 = this;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = gT2;
        objectArray[0] = l;
        lK2.af.b(objectArray);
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
    @EventHandler
    public void a(fV fV2) {
        long l;
        long l10 = l = bb ^ 0x3229E66F89E4L;
        long l11 = l10 ^ 0x32BE8ECC60B2L;
        long l12 = l10 ^ 0x95D27B22C54L;
        long l13 = l10 ^ 0x5A552948580L;
        long l14 = l10 ^ 0x6C78F82D5B0FL;
        int n = oz_.b();
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        if (this.y.a(objectArray)) {
            return;
        }
        Packet packet = fV2.c;
        boolean bl = packet instanceof ClientboundAddEntityPacket;
        if (n == 0) {
            block22: {
                if (bl) {
                    ClientboundAddEntityPacket clientboundAddEntityPacket;
                    block23: {
                        clientboundAddEntityPacket = (ClientboundAddEntityPacket)packet;
                        try {
                            if (StringDecryptor.a("\u00fd", (Object)clientboundAddEntityPacket, (long)-8365385673211712305L, (long)l) != EntityTypes.END_CRYSTAL) break block22;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        boolean bl2 = this.F.f.a();
                        if (!bl2) break block22;
                        if (!tD.a) break block23;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = "AC.onAddEntityPacket";
                        objectArray2[0] = l11;
                        tD.b(objectArray2);
                    }
                    long l15 = System.nanoTime();
                    Vec3 vec3 = new Vec3(clientboundAddEntityPacket.getX(), clientboundAddEntityPacket.getY(), clientboundAddEntityPacket.getZ());
                    BlockPos blockPos = BlockPos.containing(vec3).below();
                    Object[] objectArray3 = new Object[4];
                    objectArray3[3] = l14;
                    objectArray3[2] = clientboundAddEntityPacket.getId();
                    objectArray3[1] = vec3;
                    objectArray3[0] = blockPos;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8420073668535939393L, (long)l);
                    long l16 = System.nanoTime();
                    if (!A) return;
                    System.out.println("[AutoCrystal.Time] (B) " + (float)(l16 - l15) / 1000000.0f + " ms");
                    return;
                }
            }
            packet = fV2.c;
            bl = packet instanceof ClientboundExplodePacket;
        }
        if (!bl) return;
        ClientboundExplodePacket clientboundExplodePacket = (ClientboundExplodePacket)packet;
        long l17 = System.nanoTime();
        BlockPos blockPos = BlockPos.containing((Position)((Object)StringDecryptor.a("\u00fd", (Object)clientboundExplodePacket, (long)-8628898966688372593L, (long)l)));
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = blockPos;
        objectArray4[0] = l13;
        this.ah.b(objectArray4);
        long l18 = System.nanoTime();
        if (!A) return;
        System.out.println("[AutoCrystal.Time] (C) " + (float)(l18 - l17) / 1000000.0f + " ms");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        long l;
        long l10;
        block7: {
            BlockPos blockPos = (BlockPos)objectArray[0];
            Vec3 vec3 = (Vec3)objectArray[1];
            int n = (Integer)objectArray[2];
            l10 = (Long)objectArray[3];
            long l11 = l10 = bb ^ l10;
            long l12 = l11 ^ 0x36A0FBA06145L;
            long l13 = l11 ^ 0x7E86FB61D6CFL;
            l = System.nanoTime();
            CallSite callSite = StringDecryptor.a("r", (long)-3108732861440409710L, (long)l10);
            oA oA2 = this.ah;
            BlockPos blockPos2 = blockPos;
            if (callSite == false) {
                try {
                    if (StringDecryptor.a("\u00fd", (Object)oA2, (Object)new Object[]{blockPos2}, (long)-2890038785204183612L, (long)l10) == false) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                oA2 = this.ah;
                blockPos2 = blockPos;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = blockPos2;
            objectArray2[0] = l13;
            StringDecryptor.a("\u00fd", (Object)oA2, (Object)objectArray2, (long)-3015458640759352712L, (long)l10);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = l12;
            objectArray3[2] = n;
            objectArray3[1] = vec3;
            objectArray3[0] = blockPos;
            StringDecryptor.a("\u00fd", (Object)this.ag, (Object)objectArray3, (long)-3134394464935194833L, (long)l10);
        }
        long l14 = System.nanoTime();
        if (l10 < 0L) return;
        if (!A) return;
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.c>" + (float)(l14 - l) / 1000000.0f + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.c>");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(hb_ hb_2) {
        block6: {
            long l;
            long l10 = l = bb ^ 0x4B73524EDEA3L;
            long l11 = l10 ^ 0x700793937B13L;
            long l12 = l10 ^ 0x4EA7BE268EDFL;
            int n = oz_.c();
            g4 g42 = this.y;
            if (n != 0) {
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l11;
                    if (!g42.a(objectArray)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                g42 = this.y;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = hb_2;
            objectArray[0] = l12;
            g42.d(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(RotationEvent rotationEvent) {
        boolean bl;
        long l;
        long l10;
        block58: {
            long l11;
            block54: {
                String string;
                boolean bl2;
                long l12;
                long l13;
                block59: {
                    block55: {
                        boolean bl3;
                        int n;
                        long l14;
                        long l15;
                        long l16;
                        long l17;
                        long l18;
                        block56: {
                            long l19;
                            block50: {
                                String string2;
                                int n10;
                                block57: {
                                    block51: {
                                        long l20 = l18 = bb ^ 0xE8CAE4F0596L;
                                        l17 = l20 ^ 0x6632E217D74CL;
                                        long l21 = l20 ^ 0x35F86F92A026L;
                                        l16 = l20 ^ 0x7E10A7F9B0BDL;
                                        l13 = l20 ^ 0x3DEC3BC089B4L;
                                        l15 = l20 ^ 0x7AA4EBE4EF0EL;
                                        l12 = l20 ^ 0x70F3F03A73E6L;
                                        l11 = l20 ^ 0x1FB57FC0F275L;
                                        l19 = l20 ^ 0x666C887D4181L;
                                        l14 = l20 ^ 0x2734089DD50AL;
                                        n = oz_.b();
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l21;
                                        bl3 = this.y.a(objectArray);
                                        if (n == 0) {
                                            if (bl3) {
                                                return;
                                            }
                                            bl3 = tB.b;
                                        }
                                        if (n != 0) break block56;
                                        try {
                                            if (!bl3) break block50;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        LocalPlayer localPlayer = lK.l.player;
                                        if (localPlayer == null) break block50;
                                        n10 = lK.l.player.tickCount;
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l16;
                                        try {
                                            if (tB.a(objectArray2) == null) break block51;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        Object[] objectArray3 = new Object[1];
                                        objectArray3[0] = l16;
                                        string2 = tB.a((Object[])objectArray3).c;
                                        break block57;
                                    }
                                    string2 = "null";
                                }
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l12;
                                int n11 = tB.c(new Object[0]);
                                int n12 = tB.b(objectArray);
                                String string3 = string2;
                                int n13 = n10;
                                Object[] objectArray4 = new Object[2];
                                objectArray4[1] = "AC.onRotate START @" + n13 + " swappedMod=" + string3 + " swappedSlot=" + n12 + " stackDepth=" + n11;
                                objectArray4[0] = l13;
                                tB.b(objectArray4);
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l19;
                            objectArray[0] = rotationEvent;
                            bl3 = this.C.h(objectArray);
                        }
                        if (bl3) {
                            return;
                        }
                        l10 = System.nanoTime();
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l15;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)562526817438681702L, (long)l18);
                        l = System.nanoTime();
                        bl = A;
                        if (n == 0) {
                            block52: {
                                try {
                                    if (!bl) break block52;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                System.out.println("[AutoCrystal.Time] (E) " + (float)(l - l10) / 1000000.0f + " ms");
                            }
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = rotationEvent;
                            objectArray5[0] = l17;
                            bl = this.C.j(objectArray5);
                        }
                        if (n == 0) {
                            if (bl) {
                                return;
                            }
                            l10 = System.nanoTime();
                            Object[] objectArray6 = new Object[1];
                            objectArray6[0] = l14;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)355659413227280172L, (long)l18);
                            l = System.nanoTime();
                            bl = A;
                        }
                        if (n == 0) {
                            block53: {
                                try {
                                    if (!bl) break block53;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                System.out.println("[AutoCrystal.Time] (F) " + (float)(l - l10) / 1000000.0f + " ms");
                            }
                            bl = tB.b;
                        }
                        if (n != 0) break block58;
                        try {
                            if (!bl) break block54;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (lK.l.player == null) break block54;
                        bl2 = this.aa;
                        Object[] objectArray7 = new Object[1];
                        objectArray7[0] = l16;
                        Module module = tB.a(objectArray7);
                        if (module == null) break block55;
                        Object[] objectArray8 = new Object[1];
                        objectArray8[0] = l16;
                        string = tB.a((Object[])objectArray8).c;
                        break block59;
                    }
                    string = "null";
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                int n = tB.c(new Object[0]);
                int n14 = tB.b(objectArray);
                String string4 = string;
                boolean bl4 = bl2;
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = "AC.onRotate AFTER tickLogic: tickActive=" + bl4 + " swappedMod=" + string4 + " swappedSlot=" + n14 + " stackDepth=" + n;
                objectArray9[0] = l13;
                tB.b(objectArray9);
            }
            l10 = System.nanoTime();
            Object[] objectArray = new Object[2];
            objectArray[1] = rotationEvent;
            objectArray[0] = l11;
            this.C.e(objectArray);
            l = System.nanoTime();
            bl = A;
        }
        if (!bl) return;
        System.out.println("[AutoCrystal.Time] (G) " + (float)(l - l10) / 1000000.0f + " ms");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(gH gH2) {
        long l;
        block79: {
            String string;
            int n;
            long l10;
            block82: {
                block80: {
                    LocalPlayer localPlayer;
                    int n10;
                    long l11;
                    block78: {
                        long l12;
                        long l13;
                        long l14;
                        long l15;
                        block74: {
                            String string2;
                            String string3;
                            int n11;
                            block81: {
                                block75: {
                                    LocalPlayer localPlayer2;
                                    block73: {
                                        long l16;
                                        long l17 = l16 = bb ^ 0x2585BDDA9A8FL;
                                        long l18 = l17 ^ 0x2512D57973D9L;
                                        l15 = l17 ^ 0x103B79305517L;
                                        long l19 = l17 ^ 0x1EF17C073F3FL;
                                        l11 = l17 ^ 0x5519B46C2FA4L;
                                        l10 = l17 ^ 0x16E5285516ADL;
                                        l14 = l17 ^ 0x5BFAE3AFECFFL;
                                        long l20 = l17 ^ 0x1F29A0E0E8DL;
                                        l13 = l17 ^ 0x1FB73DBC7861L;
                                        l12 = l17 ^ 0x1F37177A8225L;
                                        n10 = oz_.b();
                                        boolean bl = tD.a;
                                        if (n10 == 0) {
                                            block71: {
                                                try {
                                                    if (!bl) break block71;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                Object[] objectArray = new Object[2];
                                                objectArray[1] = "AC.onInteract(" + String.valueOf((Object)gH2.b) + ")";
                                                objectArray[0] = l18;
                                                tD.b(objectArray);
                                            }
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l19;
                                            bl = this.y.a(objectArray);
                                        }
                                        if (n10 == 0) {
                                            block72: {
                                                try {
                                                    if (!bl) break block72;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                if (gH2.b != a__.Vanilla) return;
                                                Object[] objectArray = new Object[2];
                                                objectArray[1] = gH2;
                                                objectArray[0] = l20;
                                                this.y.f(objectArray);
                                                return;
                                            }
                                            bl = tB.b;
                                        }
                                        if (!bl) break block74;
                                        try {
                                            localPlayer2 = lK.l.player;
                                            if (n10 != 0) break block73;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (localPlayer2 == null) break block74;
                                        localPlayer2 = lK.l.player;
                                    }
                                    n11 = localPlayer2.tickCount;
                                    string3 = String.valueOf((Object)gH2.b);
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l11;
                                    Module module = tB.a(objectArray);
                                    if (n10 == 0) {
                                        try {
                                            if (module == null) break block75;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l11;
                                        module = tB.a(objectArray2);
                                    }
                                    string2 = module.c;
                                    break block81;
                                }
                                string2 = "null";
                            }
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l14;
                            String string4 = lK.l.player.getMainHandItem().getHoverName().getString();
                            int n12 = tB.c(new Object[0]);
                            int n13 = tB.b(objectArray);
                            String string5 = string2;
                            boolean bl = this.aa;
                            String string6 = string3;
                            int n14 = n11;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = "AC.onInteract START @" + n14 + " type=" + string6 + " tickActive=" + bl + " swappedMod=" + string5 + " swappedSlot=" + n13 + " stackDepth=" + n12 + " mainHand=" + string4;
                            objectArray3[0] = l10;
                            tB.b(objectArray3);
                        }
                        l = System.nanoTime();
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l12;
                        objectArray[0] = gH2;
                        this.C.g(objectArray);
                        boolean bl = this.aa;
                        if (n10 == 0) {
                            block76: {
                                try {
                                    if (!bl) break block76;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                lK lK2 = this;
                                if (lK2.C.j.a() != dP.Alt) break block76;
                                Object[] objectArray4 = new Object[1];
                                objectArray4[0] = l11;
                                if (tB.a(objectArray4) == this) {
                                    block77: {
                                        try {
                                            Object[] objectArray5 = new Object[1];
                                            objectArray5[0] = l15;
                                            if (tB.c(objectArray5).getItem() != Items.END_CRYSTAL) break block76;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        boolean bl2 = tB.b;
                                        if (!bl2) break block77;
                                        if (lK.l.player == null) break block77;
                                        Object[] objectArray6 = new Object[1];
                                        objectArray6[0] = l14;
                                        Object[] objectArray7 = new Object[2];
                                        objectArray7[1] = "AC.onInteract RE-REQUEST: tickActive=true, slot=" + tB.b(objectArray6);
                                        objectArray7[0] = l10;
                                        tB.b(objectArray7);
                                    }
                                    Object[] objectArray8 = new Object[1];
                                    objectArray8[0] = l14;
                                    Object[] objectArray9 = new Object[5];
                                    objectArray9[4] = l13;
                                    objectArray9[3] = tB.b(objectArray8);
                                    objectArray9[2] = (dP)this.C.j.a();
                                    objectArray9[1] = 25;
                                    objectArray9[0] = this;
                                    tB.e(objectArray9);
                                }
                            }
                            bl = tB.b;
                        }
                        if (!bl) break block79;
                        try {
                            localPlayer = lK.l.player;
                            if (n10 != 0) break block78;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (localPlayer == null) break block79;
                        localPlayer = lK.l.player;
                    }
                    n = localPlayer.tickCount;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l11;
                    Module module = tB.a(objectArray);
                    if (n10 == 0) {
                        try {
                            if (module == null) break block80;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray10 = new Object[1];
                        objectArray10[0] = l11;
                        module = tB.a(objectArray10);
                    }
                    string = module.c;
                    break block82;
                }
                string = "null";
            }
            int n15 = tB.c(new Object[0]);
            String string7 = string;
            int n16 = n;
            Object[] objectArray = new Object[2];
            objectArray[1] = "AC.onInteract END @" + n16 + " swappedMod=" + string7 + " stackDepth=" + n15;
            objectArray[0] = l10;
            tB.b(objectArray);
        }
        long l21 = System.nanoTime();
        if (!A) return;
        System.out.println("[AutoCrystal.Time] (I) " + (float)(l21 - l) / 1000000.0f + " ms");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(gE gE2) {
        block6: {
            long l;
            long l10 = l = bb ^ 0x604B34B4239EL;
            long l11 = l10 ^ 0x5B3FF569862EL;
            long l12 = l10 ^ 0x2DC175D3EBCDL;
            int n = oz_.b();
            g4 g42 = this.y;
            if (n == 0) {
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l11;
                    if (!g42.a(objectArray)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                g42 = this.y;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l12;
            objectArray[0] = gE2;
            g42.j(objectArray);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=50)
    public void a(f4 f42) {
        block6: {
            long l;
            long l10 = l = bb ^ 0x1F0326D0B284L;
            long l11 = l10 ^ 0x2477E70D1734L;
            long l12 = l10 ^ 0x35F01CDA71F8L;
            int n = oz_.b();
            g4 g42 = this.y;
            if (n == 0) {
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l11;
                    if (!g42.a(objectArray)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                g42 = this.y;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = f42;
            objectArray[0] = l12;
            g42.e(objectArray);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    private void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x1753535AAA88L;
        long l12 = l10 ^ 0x19EF33586301L;
        long l13 = l10 ^ 0x22D840C94AA3L;
        long l14 = l10 ^ 0x1F7A852B8AD0L;
        long l15 = l10 ^ 0x602995EC6F51L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l15;
        StringDecryptor.a("\u00fd", (Object)this.ae, (Object)objectArray2, (long)-1210841164311373184L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l13;
        StringDecryptor.a("\u00fd", (Object)this.af, (Object)objectArray3, (long)-1316092709051399223L, (long)l);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l14;
        StringDecryptor.a("\u00fd", (Object)this.af, (Object)objectArray4, (long)-1284377477535719836L, (long)l);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        StringDecryptor.a("\u00fd", (Object)this.ah, (Object)objectArray5, (long)-1439172272195551589L, (long)l);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l12;
        StringDecryptor.a("\u00fd", (Object)this.ah, (Object)objectArray6, (long)-1262313015531766870L, (long)l);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] objectArray) {
        boolean bl;
        long l;
        long l10;
        block68: {
            block69: {
                block55: {
                    CallSite callSite;
                    Object object;
                    Object object2;
                    block67: {
                        lK lK2;
                        block53: {
                            block52: {
                                CallSite callSite2;
                                long l11;
                                block65: {
                                    block66: {
                                        block57: {
                                            boolean bl2;
                                            long l12;
                                            long l13;
                                            block64: {
                                                CallSite callSite3;
                                                long l14;
                                                long l15;
                                                block62: {
                                                    block63: {
                                                        block60: {
                                                            block61: {
                                                                block51: {
                                                                    block58: {
                                                                        block59: {
                                                                            long l16;
                                                                            block50: {
                                                                                boolean bl3;
                                                                                long l17;
                                                                                block56: {
                                                                                    block49: {
                                                                                        l10 = (Long)objectArray[0];
                                                                                        long l18 = l10 = bb ^ l10;
                                                                                        l17 = l18 ^ 0x253362017FBEL;
                                                                                        l15 = l18 ^ 0x60F1B58F45B5L;
                                                                                        l11 = l18 ^ 0x1821CCDB8D7EL;
                                                                                        l14 = l18 ^ 0x29BA025DD659L;
                                                                                        l16 = l18 ^ 0x5C1D3D685400L;
                                                                                        l = l18 ^ 0x7C7F480D78E5L;
                                                                                        long l19 = l18 ^ 0x76CF2C103A9CL;
                                                                                        object2 = false;
                                                                                        object = false;
                                                                                        CallSite callSite4 = StringDecryptor.a("r", (long)-2977732543227183643L, (long)l10);
                                                                                        Object[] objectArray2 = new Object[2];
                                                                                        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>";
                                                                                        objectArray2[0] = l14;
                                                                                        StringDecryptor.a("r", (Object)objectArray2, (long)-3053497959020363174L, (long)l10);
                                                                                        l13 = System.nanoTime();
                                                                                        callSite = callSite4;
                                                                                        Object[] objectArray3 = new Object[1];
                                                                                        objectArray3[0] = l19;
                                                                                        StringDecryptor.a("\u00fd", (Object)this.D, (Object)objectArray3, (long)-3011603231825584906L, (long)l10);
                                                                                        l12 = System.nanoTime();
                                                                                        bl3 = A;
                                                                                        if (callSite != false) break block56;
                                                                                        if (!bl3) break block49;
                                                                                        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>" + (float)(l12 - l13) / 1000000.0f + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>");
                                                                                        break block49;
                                                                                        if (true) { // pseudo catch (MatchException matchException)
                                                                                            throw matchException;
                                                                                        }
                                                                                    }
                                                                                    bl3 = StringDecryptor.a("\u00fd", (Object)this.D, (Object)new Object[0], (long)-2949748524975635268L, (long)l10).isEmpty();
                                                                                }
                                                                                if (bl3) break block57;
                                                                                Object[] objectArray4 = new Object[2];
                                                                                objectArray4[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>";
                                                                                objectArray4[0] = l14;
                                                                                StringDecryptor.a("r", (Object)objectArray4, (long)-3053497959020363174L, (long)l10);
                                                                                l13 = System.nanoTime();
                                                                                Object[] objectArray5 = new Object[1];
                                                                                objectArray5[0] = l17;
                                                                                object2 = StringDecryptor.a("\u00fd", (Object)this.F, (Object)objectArray5, (long)-3099448642056853846L, (long)l10);
                                                                                l12 = System.nanoTime();
                                                                                bl2 = A;
                                                                                callSite3 = callSite;
                                                                                if (l10 <= 0L) break block58;
                                                                                if (callSite3 != false) break block59;
                                                                                if (!bl2) break block50;
                                                                                System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>" + (float)(l12 - l13) / 1000000.0f + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>");
                                                                                break block50;
                                                                                if (true) { // pseudo catch (MatchException matchException)
                                                                                    throw matchException;
                                                                                }
                                                                            }
                                                                            l13 = System.nanoTime();
                                                                            Object[] objectArray6 = new Object[1];
                                                                            objectArray6[0] = l16;
                                                                            object = StringDecryptor.a("\u00fd", (Object)this.G, (Object)objectArray6, (long)-2981822867741961473L, (long)l10);
                                                                            l12 = System.nanoTime();
                                                                            bl2 = A;
                                                                        }
                                                                        callSite3 = callSite;
                                                                    }
                                                                    if (l10 <= 0L) break block60;
                                                                    if (callSite3 != false) break block61;
                                                                    if (!bl2) break block51;
                                                                    System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>" + (float)(l12 - l13) / 1000000.0f + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>");
                                                                    break block51;
                                                                    if (true) { // pseudo catch (MatchException matchException)
                                                                        throw matchException;
                                                                    }
                                                                }
                                                                bl2 = object2;
                                                            }
                                                            callSite3 = callSite;
                                                        }
                                                        if (l10 < 0L) break block62;
                                                        if (callSite3 != false) break block63;
                                                        if (bl2) break block57;
                                                        bl2 = object;
                                                    }
                                                    if (l10 < 0L) break block64;
                                                    callSite3 = callSite;
                                                }
                                                if (callSite3 != false) break block64;
                                                if (bl2) break block57;
                                                Object[] objectArray7 = new Object[2];
                                                objectArray7[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>";
                                                objectArray7[0] = l14;
                                                StringDecryptor.a("r", (Object)objectArray7, (long)-3053497959020363174L, (long)l10);
                                                l13 = System.nanoTime();
                                                lK2 = this;
                                                callSite2 = callSite;
                                                if (l10 <= 0L) break block65;
                                                if (callSite2 != false) break block66;
                                                Object[] objectArray8 = new Object[1];
                                                objectArray8[0] = l15;
                                                StringDecryptor.a("\u00fd", (Object)lK2.ad, (Object)objectArray8, (long)-2956441859595579718L, (long)l10);
                                                l12 = System.nanoTime();
                                                bl2 = A;
                                            }
                                            if (bl2) {
                                                System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>" + (float)(l12 - l13) / 1000000.0f + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lK.e>");
                                            }
                                        }
                                        lK2 = this;
                                    }
                                    callSite2 = callSite;
                                }
                                if (callSite2 != false) break block53;
                                if (lK2.C.i.a() != az_.Tick) {
                                }
                                break block52;
                                lK2 = this;
                                if (callSite == false) {
                                }
                                break block53;
                                if (l10 <= 0L) break block53;
                                if (lK2.ah.k == null) break block52;
                                Object[] objectArray9 = new Object[2];
                                objectArray9[1] = l11;
                                objectArray9[0] = object;
                                StringDecryptor.a("\u00fd", (Object)this.ag, (Object)objectArray9, (long)-3168243622126517417L, (long)l10);
                                if (l10 > 0L) {
                                    // empty if block
                                }
                                break block67;
                                if (true) { // pseudo catch (MatchException matchException)
                                    throw matchException;
                                }
                            }
                            lK2 = this;
                        }
                        StringDecryptor.a("\u00fd", (Object)lK2.ag, (Object)new Object[0], (long)-3098367571055439928L, (long)l10);
                    }
                    bl = object2;
                    if (callSite != false) break block68;
                    if (!bl) {
                    }
                    break block55;
                    boolean bl4 = object;
                    if (!bl4) break block69;
                    break block55;
                    if (true) { // pseudo catch (MatchException matchException)
                        throw matchException;
                    }
                }
                bl = true;
                break block68;
            }
            bl = false;
        }
        this.aa = bl;
        if (l10 <= 0L) return;
        if (this.aa) return;
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l;
        StringDecryptor.a("r", (Object)objectArray10, (long)-3006756415962006741L, (long)l10);
    }

    @EventHandler
    private void a(f1 f12) {
        long l;
        long l10 = l = bb ^ 0x34C62CFAB7EAL;
        long l11 = l10 ^ 0xFB2ED27125AL;
        long l12 = l10 ^ 0x4FF92B59628CL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        if (this.y.a(objectArray)) {
            return;
        }
        if (f12.f == dJ.Press) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = f12;
            objectArray2[0] = l12;
            this.ad.c(objectArray2);
        }
    }

    @EventHandler
    private void a(f0 f02) {
        long l;
        long l10 = l = bb ^ 0x388EA3CAA93L;
        long l11 = l10 ^ 0x38FC2BE10F23L;
        long l12 = l10 ^ 0xC4BF53A5041L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        if (this.y.a(objectArray)) {
            return;
        }
        if (f02.g == dJ.Press) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = f02;
            this.ad.d(objectArray2);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    static {
        bb = 96451523839305L;
        fb = new HashMap(13);
        x = new lK();
        z = false;
        A = false;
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

