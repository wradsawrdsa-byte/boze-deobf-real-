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
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.dk_;
import dev.boze.client.dx_;
import dev.boze.client.fV;
import dev.boze.client.g0;
import dev.boze.client.gT;
import dev.boze.client.gZ;
import dev.boze.client.j_;
import dev.boze.client.pJ;
import dev.boze.client.qX;
import dev.boze.client.qs_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.s_;
import dev.boze.client.t2;
import dev.boze.client.u4;
import dev.boze.client.ub_;
import dev.boze.client.vP;
import dev.boze.client.vQ;
import it.unimi.dsi.fastutil.longs.Long2ObjectMap;
import it.unimi.dsi.fastutil.longs.Long2ObjectOpenHashMap;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockUpdatePacket;
import net.minecraft.network.protocol.game.ClientboundSectionBlocksUpdatePacket;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.chunk.ChunkAccess;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nO
extends Module
implements j_ {
    public static final nO x;
    private static final List y;
    private static final List z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final ModeOption C;
    private final IntOption D;
    private final IntOption E;
    private final IntOption F;
    private final BooleanOption G;
    private final FloatOption H;
    private final FloatOption I;
    private final BooleanOption J;
    private final FloatOption K;
    private final rt_ L;
    private final FloatOption M;
    private final BooleanOption N;
    private final FloatOption O;
    private final rt_ P;
    private final FloatOption Q;
    private final BooleanOption R;
    private final FloatOption S;
    private final rt_ T;
    private final FloatOption U;
    private final BooleanOption V;
    private final FloatOption W;
    private final rt_ X;
    private final FloatOption Y;
    private final qX Z;
    private List aa;
    private List ab;
    private List ac;
    private List ad;
    private List ae;
    private List af;
    private final Long2ObjectMap ag;
    private final Set ah;
    private double ai;
    private double aj;
    private int ak;
    private static final long bb;
    private static final Map fb;

    public nO() {
        long l;
        long l10 = l = bb ^ 0x54000369914BL;
        long l11 = l10 ^ 0x66EB5DBC304EL;
        long l12 = l10 ^ 0x4EBC4996F26L;
        int n = (int)(l12 >>> 32);
        int n10 = (int)(l12 << 32 >>> 48);
        int n11 = (int)(l12 << 48 >>> 48);
        long l13 = l10 ^ 0x6464CFA2687DL;
        super("Holes", "Shows holes for Crystal PVP, and void holes", ModuleCategory.Render, l13);
        this.A = new BooleanOption("Double", true, "Scan double holes");
        this.B = new BooleanOption("Unreachable", false, "When enabled, shows holes with only 2 air blocks above (unreachable standing)\nWhen disabled, requires 3 air blocks to enter (reachable without pearl/crawl)\nThis accounts for double holes with one 2 block one 3 block air space\n");
        this.C = new ModeOption("IgnoreOwn", dk_.Off, "Don't render your own hole");
        this.D = new IntOption("Range", 16, 4, 56, 1, "Horizontal range for hole scanning");
        this.E = new IntOption("DownRange", 5, 0, 50, 1, "Downwards range for hole scanning");
        this.F = new IntOption("UpRange", 2, 0, 50, 1, "Upwards range for hole scanning");
        this.G = new BooleanOption("SidesOnly", false, "Only render sides of holes");
        this.H = new FloatOption("AnimHeight", 0.25f, 0.0f, 1.0f, 0.01f, "Height animation range (0 = no animation, 1 = animate entire range)");
        this.I = new FloatOption("AnimOpacity", 0.25f, 0.0f, 1.0f, 0.01f, "Opacity animation range (0 = no animation, 1 = animate entire range)");
        this.J = new BooleanOption("Safe", true, "Show safe holes");
        this.K = new FloatOption("Height", 1.0f, -2.0f, 2.0f, n, 0.1f, "Height for safe holes", (short)n10, this.J, n11);
        this.L = new rt_(l11, "Color", qx_.n, "Color for safe holes", (Option)this.J);
        this.M = new FloatOption("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out safe render\nPositive for upwards\nNegative for downwards\n", (short)n10, this.J, n11);
        this.N = new BooleanOption("Unsafe", true, "Show unsafe holes");
        this.O = new FloatOption("Height", 1.0f, -2.0f, 2.0f, n, 0.1f, "Height for unsafe holes", (short)n10, this.N, n11);
        this.P = new rt_(l11, "Color", qx_.l, "Color for unsafe holes", (Option)this.N);
        this.Q = new FloatOption("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out unsafe render\nPositive for upwards\nNegative for downwards\n", (short)n10, this.N, n11);
        this.R = new BooleanOption("Void", false, "Show void holes");
        this.S = new FloatOption("Height", 1.0f, -2.0f, 2.0f, n, 0.1f, "Height for rendering void holes", (short)n10, this.R, n11);
        this.T = new rt_(l11, "Color", qx_.f, "Color for void holes", (Option)this.R);
        this.U = new FloatOption("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out void render\nPositive for upwards\nNegative for downwards\n", (short)n10, this.R, n11);
        this.V = new BooleanOption("Burrows", false, "Show burrowed players");
        this.W = new FloatOption("Height", 1.0f, -2.0f, 2.0f, n, 0.1f, "Height for burrow render", (short)n10, this.V, n11);
        this.X = new rt_(l11, "Color", qx_.l, "Color for burrows", (Option)this.V);
        this.Y = new FloatOption("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out burrow render\nPositive for upwards\nNegative for downwards\n", (short)n10, this.V, n11);
        this.Z = new qX();
        this.aa = new ArrayList();
        this.ab = new ArrayList();
        this.ac = new ArrayList();
        this.ad = new ArrayList();
        this.ae = new ArrayList();
        this.af = new ArrayList();
        this.ag = new Long2ObjectOpenHashMap();
        this.ah = ConcurrentHashMap.newKeySet();
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return Integer.toString(this.ak);
    }

    @EventHandler
    private void a(PrePlayerTickEvent prePlayerTickEvent) {
        long l;
        long l10 = l = bb ^ 0x5EBC91837BDAL;
        long l11 = l10 ^ 0x2BE8B24BD1A8L;
        long l12 = l10 ^ 0x67E477ACCBDBL;
        long l13 = l10 ^ 0x6B92C43790B7L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)4981490951277106372L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)4984147030820068974L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l13;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)4975208832308993004L, (long)l);
    }

    @EventHandler
    private void a(g0 g02) {
        long l = bb ^ 0x6CD0750B4017L;
        long l10 = l ^ 0x7440973FB627L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = g02.a(new Object[0]);
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)9028953904631353536L, (long)l);
    }

    @EventHandler
    private void a(gZ gZ2) {
        long l = bb ^ 0x701467B75230L;
        long l10 = l ^ 0x68848583A400L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = gZ2.a(new Object[0]);
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)8028323264731382503L, (long)l);
    }

    @EventHandler
    private void a(fV fV2) {
        block6: {
            Packet packet;
            block5: {
                long l = bb ^ 0x565532F432E5L;
                long l10 = l ^ 0x4EC5D0C0C4D5L;
                packet = fV2.c;
                int n = di_.c();
                if (!(packet instanceof ClientboundBlockUpdatePacket)) break block5;
                ClientboundBlockUpdatePacket clientboundBlockUpdatePacket = (ClientboundBlockUpdatePacket)packet;
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = clientboundBlockUpdatePacket.getPos();
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)1134752317171753522L, (long)l);
                break block6;
            }
            packet = fV2.c;
            boolean bl = packet instanceof ClientboundSectionBlocksUpdatePacket;
            if (bl) {
                ClientboundSectionBlocksUpdatePacket clientboundSectionBlocksUpdatePacket = (ClientboundSectionBlocksUpdatePacket)packet;
                clientboundSectionBlocksUpdatePacket.runUpdates((blockPos, blockState) -> {
                    long l = bb ^ 0x1EEBBF3CD6E4L;
                    long l10 = l ^ 0x67B5D0820D4L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l10;
                    objectArray[0] = blockPos;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-1459663778603203021L, (long)l);
                });
            }
        }
    }

    @Override
    public void l() {
        this.ag.clear();
        this.ah.clear();
        this.aa = new ArrayList();
        this.ab = new ArrayList();
        this.ac = new ArrayList();
        this.ad = new ArrayList();
        this.ae = new ArrayList();
        this.af = new ArrayList();
    }

    @EventHandler
    private void a(gT gT2) {
        Object object;
        Iterator iterator;
        int n;
        long l;
        long l10;
        block25: {
            block24: {
                long l11;
                block23: {
                    block22: {
                        long l12;
                        block21: {
                            long l13 = l10 = bb ^ 0xF9334060346L;
                            l12 = l13 ^ 0x5B69528FA755L;
                            long l14 = l13 ^ 0x4FFF4CFD33D7L;
                            l11 = l13 ^ 0x78476D078CFDL;
                            l = l13 ^ 0xCDE9B0CE5BDL;
                            this.ak = 0;
                            this.ai = nO.l.player.getEyePosition((float)gT2.e).y;
                            n = di_.b();
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l14;
                            objectArray[0] = nO.l.player;
                            this.aj = t2.a((Object[])objectArray).y;
                            iterator = this.aa.iterator();
                            while (iterator.hasNext()) {
                                object = (BlockPos)iterator.next();
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = object;
                                objectArray2[0] = l12;
                                Object[] objectArray3 = new Object[5];
                                objectArray3[4] = l;
                                objectArray3[3] = Float.valueOf(this.M.a(new Object[0]).floatValue());
                                objectArray3[2] = this.L.a(new Object[0]);
                                objectArray3[1] = new AABB(((Vec3i)object).getX(), ((Vec3i)object).getY(), ((Vec3i)object).getZ(), ((Vec3i)object).getX() + 1, (double)((Vec3i)object).getY() + (double)this.K.a(new Object[0]).floatValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)4446428350745790420L, (long)l10), ((Vec3i)object).getZ() + 1);
                                objectArray3[0] = gT2;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)4460330623475602150L, (long)l10);
                                if (n == 0) {
                                    continue;
                                }
                                break block21;
                            }
                            iterator = this.ab.iterator();
                        }
                        while (iterator.hasNext()) {
                            object = (BlockPos)iterator.next();
                            Object[] objectArray = new Object[2];
                            objectArray[1] = object;
                            objectArray[0] = l12;
                            Object[] objectArray4 = new Object[5];
                            objectArray4[4] = l;
                            objectArray4[3] = Float.valueOf(this.Q.a(new Object[0]).floatValue());
                            objectArray4[2] = this.P.a(new Object[0]);
                            objectArray4[1] = new AABB(((Vec3i)object).getX(), ((Vec3i)object).getY(), ((Vec3i)object).getZ(), ((Vec3i)object).getX() + 1, (double)((Vec3i)object).getY() + (double)this.O.a(new Object[0]).floatValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)4446428350745790420L, (long)l10), ((Vec3i)object).getZ() + 1);
                            objectArray4[0] = gT2;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)4460330623475602150L, (long)l10);
                            if (n == 0) {
                                continue;
                            }
                            break block22;
                        }
                        iterator = this.ac.iterator();
                    }
                    while (iterator.hasNext()) {
                        object = (vP)iterator.next();
                        Object[] objectArray = new Object[2];
                        objectArray[1] = object;
                        objectArray[0] = l11;
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = (double)this.K.a(new Object[0]).floatValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)4464809229251957930L, (long)l10);
                        objectArray5[0] = object;
                        Object[] objectArray6 = new Object[5];
                        objectArray6[4] = l;
                        objectArray6[3] = Float.valueOf(this.M.a(new Object[0]).floatValue());
                        objectArray6[2] = this.L.a(new Object[0]);
                        objectArray6[1] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)4561079060247013326L, (long)l10);
                        objectArray6[0] = gT2;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)4460330623475602150L, (long)l10);
                        if (n == 0) {
                            continue;
                        }
                        break block23;
                    }
                    iterator = this.ad.iterator();
                }
                while (iterator.hasNext()) {
                    object = (vP)iterator.next();
                    Object[] objectArray = new Object[2];
                    objectArray[1] = object;
                    objectArray[0] = l11;
                    Object[] objectArray7 = new Object[2];
                    objectArray7[1] = (double)this.O.a(new Object[0]).floatValue() * StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)4464809229251957930L, (long)l10);
                    objectArray7[0] = object;
                    Object[] objectArray8 = new Object[5];
                    objectArray8[4] = l;
                    objectArray8[3] = Float.valueOf(this.Q.a(new Object[0]).floatValue());
                    objectArray8[2] = this.P.a(new Object[0]);
                    objectArray8[1] = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)4561079060247013326L, (long)l10);
                    objectArray8[0] = gT2;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)4460330623475602150L, (long)l10);
                    if (n == 0) {
                        continue;
                    }
                    break block24;
                }
                iterator = this.ae.iterator();
            }
            while (iterator.hasNext()) {
                object = (BlockPos)iterator.next();
                Object[] objectArray = new Object[5];
                objectArray[4] = l;
                objectArray[3] = Float.valueOf(this.U.a(new Object[0]).floatValue());
                objectArray[2] = this.T.a(new Object[0]);
                objectArray[1] = new AABB(((Vec3i)object).getX(), ((Vec3i)object).getY(), ((Vec3i)object).getZ(), ((Vec3i)object).getX() + 1, (float)((Vec3i)object).getY() + this.S.a(new Object[0]).floatValue(), ((Vec3i)object).getZ() + 1);
                objectArray[0] = gT2;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)4460330623475602150L, (long)l10);
                if (n == 0) {
                    continue;
                }
                break block25;
            }
            iterator = this.af.iterator();
        }
        while (iterator.hasNext()) {
            object = (BlockPos)iterator.next();
            Object[] objectArray = new Object[5];
            objectArray[4] = l;
            objectArray[3] = Float.valueOf(this.Y.a(new Object[0]).floatValue());
            objectArray[2] = this.X.a(new Object[0]);
            objectArray[1] = new AABB(((Vec3i)object).getX(), ((Vec3i)object).getY(), ((Vec3i)object).getZ(), ((Vec3i)object).getX() + 1, (float)((Vec3i)object).getY() + this.W.a(new Object[0]).floatValue(), ((Vec3i)object).getZ() + 1);
            objectArray[0] = gT2;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)4460330623475602150L, (long)l10);
            if (n == 0) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        float f;
        qv_ qv_2;
        AABB aABB;
        gT gT2;
        block42: {
            double d;
            block43: {
                gT2 = (gT)objectArray[0];
                aABB = (AABB)objectArray[1];
                qv_2 = (qv_)objectArray[2];
                f = ((Float)objectArray[3]).floatValue();
                l11 = (Long)objectArray[4];
                long l12 = l11 = bb ^ l11;
                l10 = l12 ^ 0x352ED50BD6F3L;
                l = l12 ^ 0x36DEEE1D2B18L;
                CallSite callSite = StringDecryptor.a("r", (long)-2285771225389667364L, (long)l11);
                try {
                    if (this.C.a() == dk_.Off) break block42;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!aABB.intersects(nO.l.player.getBoundingBox())) break block42;
                Enum enum_ = this.C.a();
                dk_ dk_2 = dk_.Eye;
                if (enum_ != dk_2) break block43;
                double d9 = aABB.maxY - (this.ai - 0.25);
                double d10 = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                if (d10 <= 0) break block42;
                AABB aABB2 = aABB;
                if (!(aABB2.minY < this.ai - 0.25)) {
                    return;
                }
                aABB = aABB.setMaxY(this.ai - 0.25);
                break block42;
            }
            if (this.C.a() != dk_.Feet) {
                return;
            }
            try {
                double d11 = aABB.maxY - this.aj;
                d = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (d <= 0) break block42;
            AABB aABB3 = aABB;
            if (!(aABB3.minY < this.aj)) {
                return;
            }
            aABB = aABB.setMaxY(this.aj);
        }
        ++this.ak;
        float f5 = 1.0f - Math.max(0.0f, f);
        float f10 = 1.0f + Math.min(0.0f, f);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = aABB;
        objectArray2[0] = l10;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2237389582712344081L, (long)l11);
        float f11 = (float)((double)f5 * callSite);
        float f12 = (float)((double)f10 * callSite);
        int n = this.G.a() != false ? 6 : 0;
        float f13 = f12;
        float f14 = f11;
        Object[] objectArray3 = new Object[8];
        objectArray3[7] = n;
        objectArray3[6] = Float.valueOf(f13);
        objectArray3[5] = Float.valueOf(f14);
        objectArray3[4] = l;
        objectArray3[3] = dx_.Full;
        objectArray3[2] = qv_2;
        objectArray3[1] = aABB;
        objectArray3[0] = gT2;
        this.Z.l(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private void c(Object[] objectArray) {
        ChunkAccess chunkAccess = (ChunkAccess)objectArray[0];
        pJ pJ2 = (pJ)objectArray[1];
        int n = pJ2.d;
        pJ2.c = true;
        int n10 = n;
        ChunkAccess chunkAccess2 = chunkAccess;
        pJ pJ3 = pJ2;
        nO nO2 = this;
        ub_.b(new Object[]{() -> {
            long l = bb ^ 0x6C8CA1980BCBL;
            long l10 = l ^ 0xBF637E0BFB2L;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = chunkAccess2;
                pJ2.a = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)4028100005991823608L, (long)l);
                pJ2.b = n10;
            }
            finally {
                pJ2.c = false;
            }
        }});
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        Object var5_6 = null;
        Object var6_4 = null;
        Object var7_5 = null;
        var4_2 = (BlockPos)var1_1[0];
        var2_3 = (Long)var1_1[1];
        var2_3 = nO.bb ^ var2_3;
        var6_4 = var4_2.getX() >> 4;
        var7_5 = var4_2.getZ() >> 4;
        var5_6 = StringDecryptor.a("r", (long)-997100533633208715L, (long)var2_3);
        this.ah.add(ChunkPos.pack(var6_4, var7_5));
        v0 = var4_2.getX() & 0;
        if (var5_6 == false) {
            block25: {
                try {
                    if (v0 != 0) break block25;
                }
                catch (MatchException v1) {
                    throw v1;
                }
                catch (MatchException v2) {
                    throw v2;
                }
                this.ah.add(ChunkPos.pack(var6_4 - 1, var7_5));
            }
            v0 = var4_2.getX() & 0;
        }
        v3 /* !! */  = 0;
        if (var2_3 >= 0L) {
            if (var5_6 == false) {
                block26: {
                    try {
                        if (v0 != v3 /* !! */ ) break block26;
                    }
                    catch (MatchException v4) {
                        throw v4;
                    }
                    catch (MatchException v5) {
                        throw v5;
                    }
                    this.ah.add(ChunkPos.pack(var6_4 + 1, var7_5));
                }
                v6 = var4_2.getZ();
                v7 = 0;
            }
            v0 = v6 & v7;
            v3 /* !! */  = (int)var5_6;
        }
        if (var2_3 > 0L) {
            if (v3 /* !! */  == 0) {
                block27: {
                    try {
                        if (v0 != 0) break block27;
                    }
                    catch (MatchException v8) {
                        throw v8;
                    }
                    catch (MatchException v9) {
                        throw v9;
                    }
                    this.ah.add(ChunkPos.pack(var6_4, var7_5 - 1));
                }
                v0 = var4_2.getZ() & 0;
            }
            v3 /* !! */  = (int)var5_6;
        }
        if (var2_3 < 0L) { /* pseudo: GOTO lbl58 */ }
        if (v3 /* !! */  != 0) return;
        try {
            v3 /* !! */  = 0;
lbl58:
            // 2 sources

            if (v0 != v3 /* !! */ ) return;
        }
        catch (MatchException v10) {
            throw v10;
        }
        catch (MatchException v11) {
            throw v11;
        }
        v0 = (int)this.ah.add(ChunkPos.pack(var6_4, var7_5 + 1));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        Iterator iterator = this.ah.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-5469419914254358460L, (long)l);
        while (iterator.hasNext()) {
            Object object;
            block11: {
                block12: {
                    Object object2;
                    block13: {
                        pJ pJ2;
                        pJ pJ3;
                        block14: {
                            pJ pJ4;
                            Long l10 = (Long)iterator.next();
                            Set<Object> set = this.ah;
                            if (callSite == false) {
                                try {
                                    object = set.remove(l10);
                                    if (l <= 0L) break block11;
                                    if (!object) break block12;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                set = this.ag.get(l10);
                            }
                            pJ3 = pJ4 = (pJ)((Object)set);
                            object2 = callSite;
                            if (l <= 0L) break block13;
                            if (object2 != false) break block14;
                            if (pJ3 == null) break block12;
                            pJ2 = pJ4;
                        }
                        pJ3 = pJ2;
                        object2 = pJ2.d + 1;
                    }
                    pJ3.d = (int)object2;
                }
                object = callSite;
            }
            if (!object) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] var1_1) {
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
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object[] v23 = new Object[0];
        Object v24 = null;
        Object v25 = null;
        Object[] v28 = new Object[0];
        Object v29 = null;
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object[] v37 = new Object[0];
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        Object var16_11 = null;
        Object var17_12 = null;
        Object var18_13 = null;
        Object var19_14 = null;
        Object var20_15 = null;
        Object var21_16 = null;
        Object var22_17 = null;
        Object var23_18 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block99: {
            block98: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = nO.bb ^ var2_2;
                var4_3 = v0 ^ 21886241548454L;
                var6_4 = v0 ^ 54881115032786L;
                var8_5 = v0 ^ 44255557679362L;
                var10_6 = v0 ^ 100101821258322L;
                var12_7 = StringDecryptor.a("r", (long)-1192121403739950296L, (long)var2_2);
                var13_8 = this.J.a() != false ? new ArrayList<E>(this.aa.size()) : nO.y;
                var14_9 = this.N.a() != false ? new ArrayList<E>(this.ab.size()) : nO.y;
                v1 = this.J.a();
                if (var2_2 < 0L || var12_7 != false) break block98;
                try {
                    if (v1) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (MatchException v2) {
                    throw v2;
                }
                catch (MatchException v3) {
                    throw v3;
                }
                v1 = this.A.a();
            }
            if (v1) {
                v4 = new ArrayList<E>(this.ac.size());
            } else lbl_1000:
            // 2 sources

            {
                v4 = nO.z;
            }
            var15_10 = v4;
            v5 = this.N.a();
            if (var2_2 <= 0L || var12_7 != false) break block99;
            try {
                if (v5) {
                }
                // pseudo: GOTO lbl_1000
            }
            catch (MatchException v6) {
                throw v6;
            }
            catch (MatchException v7) {
                throw v7;
            }
            v5 = this.A.a();
        }
        if (v5) {
            v8 = new ArrayList<E>(this.ad.size());
        } else lbl_1000:
        // 2 sources

        {
            v8 = nO.z;
        }
        var16_11 = v8;
        var17_12 = this.R.a() != false ? new ArrayList<E>(this.ae.size()) : nO.y;
        var18_13 = (int)nO.l.player.getX();
        var19_14 = (int)nO.l.player.getY();
        var20_15 = (int)nO.l.player.getZ();
        var21_16 = this.ag.values().iterator();
        block63: while (true) {
            v9 /* !! */  = var21_16.hasNext();
            while (v9 /* !! */ ) {
                block101: {
                    block100: {
                        block94: {
                            block93: {
                                block91: {
                                    block92: {
                                        var22_17 = (pJ)var21_16.next();
                                        var23_18 = var22_17.a;
                                        if (var2_2 > 0L && var23_18 == null) continue block63;
                                        v10 = this.J.a();
                                        v11 = var12_7;
                                        if (var2_2 >= 0L) {
                                            if (v11 == false) {
                                                block88: {
                                                    try {
                                                        if (!v10) break block88;
                                                    }
                                                    catch (MatchException v12) {
                                                        throw v12;
                                                    }
                                                    catch (MatchException v13) {
                                                        throw v13;
                                                    }
                                                    v14 = new Object[6];
                                                    v14[5] = var20_15;
                                                    v14[4] = var19_14;
                                                    v14[3] = var18_13;
                                                    v14[2] = var13_8;
                                                    v14[1] = var8_5;
                                                    v14[0] = var23_18.a;
                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)-1182850996509312899L, (long)var2_2);
                                                }
                                                v10 = this.N.a();
                                            }
                                            v11 = var12_7;
                                        }
                                        if (var2_2 >= 0L) {
                                            if (v11 == false) {
                                                block89: {
                                                    try {
                                                        if (!v10) break block89;
                                                    }
                                                    catch (MatchException v15) {
                                                        throw v15;
                                                    }
                                                    catch (MatchException v16) {
                                                        throw v16;
                                                    }
                                                    v17 = new Object[6];
                                                    v17[5] = var20_15;
                                                    v17[4] = var19_14;
                                                    v17[3] = var18_13;
                                                    v17[2] = var14_9;
                                                    v17[1] = var8_5;
                                                    v17[0] = var23_18.b;
                                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v17, (long)-1182850996509312899L, (long)var2_2);
                                                }
                                                v10 = this.J.a();
                                            }
                                            v11 = var12_7;
                                        }
                                        if (v11 == false) {
                                            block90: {
                                                try {
                                                    if (!v10) break block90;
                                                }
                                                catch (MatchException v18) {
                                                    throw v18;
                                                }
                                                catch (MatchException v19) {
                                                    throw v19;
                                                }
                                                v10 = this.A.a();
                                                v20 = var12_7;
                                                if (var2_2 < 0L) break block91;
                                                if (v20 != false) break block92;
                                                if (!v10) break block90;
                                                v23 = new Object[6];
                                                v23[5] = var20_15;
                                                v23[4] = var19_14;
                                                v23[3] = var18_13;
                                                v23[2] = var10_6;
                                                v23[1] = var15_10;
                                                v23[0] = var23_18.c;
                                                StringDecryptor.a("\u00fd", (Object)this, (Object)v23, (long)-1260713486741583772L, (long)var2_2);
                                            }
                                            v10 = this.N.a();
                                        }
                                    }
                                    v20 = var12_7;
                                }
                                if (v20 != false) break block94;
                                try {
                                    if (!v10) break block93;
                                }
                                catch (MatchException v24) {
                                    throw v24;
                                }
                                catch (MatchException v25) {
                                    throw v25;
                                }
                                v10 = this.A.a();
                                if (var12_7 != false) break block94;
                                if (!v10) break block93;
                                v28 = new Object[6];
                                v28[5] = var20_15;
                                v28[4] = var19_14;
                                v28[3] = var18_13;
                                v28[2] = var10_6;
                                v28[1] = var16_11;
                                v28[0] = var23_18.d;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v28, (long)-1260713486741583772L, (long)var2_2);
                            }
                            v29 = this;
                            if (var12_7 != false) break block100;
                            v10 = v29.R.a();
                        }
                        if (!v10) break block101;
                        v29 = this;
                    }
                    v30 = new Object[6];
                    v30[5] = var4_3;
                    v30[4] = var20_15;
                    v30[3] = var19_14;
                    v30[2] = var18_13;
                    v30[1] = var17_12;
                    v30[0] = var23_18.e;
                    StringDecryptor.a("\u00fd", (Object)v29, (Object)v30, (long)-1236146849903795951L, (long)var2_2);
                }
                v9 /* !! */  = var12_7;
                if (var2_2 <= 0L) continue;
                if (v9 /* !! */ ) break block63;
                continue block63;
            }
            break;
        }
        var21_16 = nO.y;
        if (var2_2 >= 0L) {
            v31 = this;
            if (var12_7 == false) {
                block95: {
                    if (v31.V.a().booleanValue()) {
                        var21_16 = new ArrayList<BlockPos>();
                        var22_17 = nO.l.level.players().iterator();
                        block65: while (true) {
                            v32 /* !! */  = var22_17.hasNext();
                            while (v32 /* !! */ ) {
                                block97: {
                                    block96: {
                                        var23_18 = (Player)var22_17.next();
                                        if (var2_2 <= 0L) break block95;
                                        try {
                                            v33 = var23_18;
                                            if (var2_2 <= 0L) break block96;
                                        }
                                        catch (MatchException v34) {
                                            throw v34;
                                        }
                                        catch (MatchException v35) {
                                            throw v35;
                                        }
                                        if (v33 == nO.l.player) {
                                            continue block65;
                                        }
                                        v33 = var23_18;
                                    }
                                    v37 = new Object[2];
                                    v37[1] = var6_4;
                                    v37[0] = v33;
                                    try {
                                        if (!s_.d(v37)) break block97;
                                    }
                                    catch (MatchException v38) {
                                        throw v38;
                                    }
                                    catch (MatchException v39) {
                                        throw v39;
                                    }
                                    var21_16.add(BlockPos.containing(var23_18.getX(), var23_18.getY(), var23_18.getZ()));
                                }
                                v32 /* !! */  = var12_7;
                                if (var2_2 <= 0L) continue;
                                if (v32 /* !! */ ) break block65;
                                continue block65;
                            }
                            break;
                        }
                    }
                    this.aa = var13_8;
                    this.ab = var14_9;
                    this.ac = var15_10;
                    this.ad = var16_11;
                    this.ae = var17_12;
                }
                v31 = this;
            }
            v31.af = var21_16;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        List list = (List)objectArray[0];
        long l = (Long)objectArray[1];
        List list2 = (List)objectArray[2];
        int n = (Integer)objectArray[3];
        int n10 = (Integer)objectArray[4];
        int n11 = (Integer)objectArray[5];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x5DDEA09AD1B7L;
        long l12 = l10 ^ 0x7861C36EC8B2L;
        Iterator iterator = list.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-6041272487741511758L, (long)l);
        while (iterator.hasNext()) {
            block14: {
                BlockPos blockPos = (BlockPos)iterator.next();
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = n11;
                objectArray2[3] = l11;
                objectArray2[2] = n10;
                objectArray2[1] = n;
                objectArray2[0] = blockPos;
                Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5868920307877723713L, (long)l);
                CallSite callSite2 = callSite;
                if (l >= 0L) {
                    if (callSite2 != false) {
                        try {
                            if (object == false) break block14;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = blockPos;
                        objectArray3[0] = l12;
                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-5818503050099047530L, (long)l);
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != false) {
                    try {
                        if (object == false) break block14;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = list2.add(blockPos);
                }
            }
            if (callSite != false) continue;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void x(Object[] objectArray) {
        List list = (List)objectArray[0];
        List list2 = (List)objectArray[1];
        int n = (Integer)objectArray[2];
        int n10 = (Integer)objectArray[3];
        int n11 = (Integer)objectArray[4];
        long l = (Long)objectArray[5];
        long l10 = (l = bb ^ l) ^ 0x667965F68013L;
        Iterator iterator = list.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-60535115517287564L, (long)l);
        while (iterator.hasNext()) {
            block7: {
                BlockPos blockPos = (BlockPos)iterator.next();
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = n11;
                objectArray2[3] = l10;
                objectArray2[2] = n10;
                objectArray2[1] = n;
                objectArray2[0] = blockPos;
                Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-60425083462414309L, (long)l);
                if (callSite == false) {
                    try {
                        if (object == false) break block7;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = list2.add(blockPos);
                }
            }
            if (callSite == false) continue;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void y(Object[] objectArray) {
        List list = (List)objectArray[0];
        List list2 = (List)objectArray[1];
        long l = (Long)objectArray[2];
        int n = (Integer)objectArray[3];
        int n10 = (Integer)objectArray[4];
        int n11 = (Integer)objectArray[5];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0x2E94692EF2E7L;
        long l12 = l10 ^ 0x189A2A345958L;
        Iterator iterator = list.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-8224514861271363200L, (long)l);
        while (iterator.hasNext()) {
            block14: {
                vP vP2 = (vP)iterator.next();
                Object[] objectArray2 = new Object[5];
                objectArray2[4] = n11;
                objectArray2[3] = l11;
                objectArray2[2] = n10;
                objectArray2[1] = n;
                objectArray2[0] = vP2.a;
                Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8224387271677484305L, (long)l);
                CallSite callSite2 = callSite;
                if (l >= 0L) {
                    if (callSite2 == false) {
                        try {
                            if (object == false) break block14;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = vP2.b;
                        objectArray3[1] = vP2.a;
                        objectArray3[0] = l12;
                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8096956624986146061L, (long)l);
                    }
                    callSite2 = callSite;
                }
                if (callSite2 == false) {
                    try {
                        if (object == false) break block14;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = list2.add(vP2);
                }
            }
            if (callSite == false) continue;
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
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
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private boolean h(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)388386991943014719L, (long)l);
                bl = this.ae.isEmpty();
                if (callSite != false) break block2;
                if (bl) break block3;
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    private boolean i(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                l = bb ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)6919218673496714141L, (long)l);
                bl = this.af.isEmpty();
                if (callSite == false) break block2;
                if (bl) break block3;
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        bb = 78768063396090L;
        fb = new HashMap(13);
        x = new nO();
        y = List.of();
        z = List.of();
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

