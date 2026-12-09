/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.dx_;
import dev.boze.client.gT;
import dev.boze.client.j_;
import dev.boze.client.nY;
import dev.boze.client.qX;
import dev.boze.client.qh_;
import dev.boze.client.qk_;
import dev.boze.client.qs_;
import dev.boze.client.qt_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.t2;
import dev.boze.client.u6;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Mth;
import net.minecraft.util.debug.DebugValueSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.equine.AbstractChestedHorse;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.vehicle.boat.ChestBoat;
import net.minecraft.world.entity.vehicle.boat.ChestRaft;
import net.minecraft.world.entity.vehicle.minecart.AbstractMinecartContainer;
import net.minecraft.world.entity.vehicle.minecart.MinecartChest;
import net.minecraft.world.entity.vehicle.minecart.MinecartFurnace;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.entity.AbstractFurnaceBlockEntity;
import net.minecraft.world.level.block.entity.BarrelBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.entity.EnderChestBlockEntity;
import net.minecraft.world.level.block.entity.HopperBlockEntity;
import net.minecraft.world.level.block.entity.ShulkerBoxBlockEntity;
import net.minecraft.world.level.block.entity.TrappedChestBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class n0
extends Module
implements j_ {
    public static final n0 x;
    private final IntOption y;
    private final qX z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final BooleanOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private final BooleanOption K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final BooleanOption N;
    private final BooleanOption O;
    private final FloatOption P;
    private final FloatOption Q;
    private final rt_ R;
    private final rt_ S;
    private final rt_ T;
    private final rt_ U;
    private final rt_ V;
    private final rt_ W;
    private final rt_ X;
    private final rt_ Y;
    private final rt_ Z;
    private final rt_ aa;
    private final rt_ ab;
    private final rt_ ac;
    private int ad;
    private static final long bb;
    private static final Map fb;

    public n0() {
        long l;
        long l10 = l = bb ^ 0x2F77FFDAB68EL;
        long l11 = l10 ^ 0x6E309C4A252EL;
        long l12 = l10 ^ 0x2C75BE79FE3EL;
        super("Storages", "Draws boxes around containers", ModuleCategory.Render, l12);
        this.y = new IntOption("Range", 250, 10, 500, 10, "Maximum render distance");
        this.z = new qX();
        this.A = new BooleanOption("Tracers", false, "Draw tracers");
        this.B = new BooleanOption("Shader", false, l11, "Apply line bloom to tracers\nThickness in Shader module controls bloom strength\n", (Option)this.A);
        this.C = new BooleanOption("Chests", true, "Apply ESP to Chests");
        this.D = new BooleanOption("TrappedChests", true, "Apply ESP to Trapped Chests");
        this.E = new BooleanOption("Barrels", true, "Apply ESP to Barrels");
        this.F = new BooleanOption("EnderChests", true, "Apply ESP to Ender Chests");
        this.G = new BooleanOption("Shulkers", true, "Apply ESP to Shulkers");
        this.H = new BooleanOption("Dynamic", true, l11, "Use vanilla shulker colors", (Option)this.G);
        this.I = new BooleanOption("Other", false, "Apply ESP to other containers");
        this.J = new BooleanOption("ChestBoats", true, "Apply ESP to Chest Boats");
        this.K = new BooleanOption("ChestRafts", true, "Apply ESP to Chest Rafts");
        this.L = new BooleanOption("ChestMinecarts", true, "Apply ESP to Chest Minecarts");
        this.M = new BooleanOption("FurnaceMinecarts", true, "Apply ESP to Furnace Minecarts");
        this.N = new BooleanOption("StorageMinecarts", true, "Apply ESP to Storage Minecarts");
        this.O = new BooleanOption("ChestAnimals", true, "Apply ESP to Donkeys/Mules/Llamas with chests");
        this.P = new FloatOption("Animate", 0.1f, 0.0f, 1.0f, 0.01f, "Opacity animation range (0 = no animation, 1 = animate entire range)\nRange has to be lower than render distance for this to function\n");
        this.Q = new FloatOption("Fade", 0.0f, -1.0f, 1.0f, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n");
        this.R = new rt_("Chest", qx_.B, "Color for chest boxes", this.C::a);
        this.S = new rt_("TrappedChest", qx_.C, "Color for trapped chest boxes", this.D::a);
        this.T = new rt_("Barrel", qx_.D, "Color for barrels", this.E::a);
        this.U = new rt_("EnderChest", qx_.E, "Color for ender chest boxes", this.F::a);
        this.V = new rt_("Shulker", qx_.F, "Color for shulker boxes", this.G::a);
        this.W = new rt_("Other", qx_.G, "Color for container boxes", this.I::a);
        this.X = new rt_("ChestBoat", qx_.B, "Color for chest boat boxes", this.J::a);
        this.Y = new rt_("ChestRaft", qx_.B, "Color for chest raft boxes", this.K::a);
        this.Z = new rt_("ChestMinecart", qx_.B, "Color for chest minecart boxes", this.L::a);
        this.aa = new rt_("FurnaceMinecart", qx_.G, "Color for furnace minecart boxes", this.M::a);
        this.ab = new rt_("StorageMinecart", qx_.B, "Color for storage minecart boxes", this.N::a);
        this.ac = new rt_("ChestAnimal", qx_.B, "Color for chest animal boxes", this.O::a);
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gT gT2) {
        qk_ qk_2;
        long l;
        long l10;
        long l11;
        long l12;
        long l13;
        long l14;
        long l15;
        long l16;
        long l17;
        long l18;
        long l19;
        block45: {
            long l20 = l19 = bb ^ 0x4D25C6E7B423L;
            l18 = l20 ^ 0x22D1DCDA914L;
            l17 = l20 ^ 0x4787D301940FL;
            l16 = l20 ^ 0x1F175CF84A65L;
            l15 = l20 ^ 0x698CB9F1AF7BL;
            l14 = l20 ^ 0x40146EEC95AFL;
            long l21 = l20 ^ 0x224CD10F7810L;
            l13 = l20 ^ 0x21A7D4EC0568L;
            long l22 = l20 ^ 0x330A96EDC374L;
            l12 = l20 ^ 0x4D6C170834C9L;
            l11 = l20 ^ 0x18F6755B154FL;
            l10 = l20 ^ 0x6F3B74921371L;
            l = l20 ^ 0x262EC39DAEF4L;
            this.ad = 0;
            qk_2 = null;
            int n = di_.c();
            try {
                if (!this.A.a().booleanValue()) break block45;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (this.B.a().booleanValue()) {
                Object[] objectArray = new Object[2];
                objectArray[1] = l22;
                objectArray[0] = (int)nY.x.I.a(new Object[0]);
                qX.e(objectArray);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l21;
                qk_2 = qX.a(objectArray2);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l16;
        Iterator<Object> iterator = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)4320037715769733790L, (long)l19).iterator();
        while (true) {
            CallSite callSite;
            CallSite callSite2;
            DebugValueSource debugValueSource;
            block48: {
                float f;
                double d;
                block47: {
                    if (iterator.hasNext()) {
                        debugValueSource = (BlockEntity)iterator.next();
                        if (debugValueSource == null) continue;
                    }
                    iterator = n0.l.level.entitiesForRendering().iterator();
                    while (true) {
                        block46: {
                            if (!iterator.hasNext()) {
                                return;
                            }
                            debugValueSource = (Entity)iterator.next();
                            if (debugValueSource == null) continue;
                            Object[] objectArray3 = new Object[2];
                            objectArray3[1] = l11;
                            objectArray3[0] = debugValueSource;
                            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)4163792093410363449L, (long)l19) == false) continue;
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l14;
                            d = ((Entity)debugValueSource).getEyePosition().distanceTo(t2.b(objectArray4));
                            try {
                                if (d > (double)this.y.a(new Object[0]).intValue()) {
                                    continue;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray5 = new Object[2];
                            objectArray5[1] = d;
                            objectArray5[0] = l17;
                            callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)4293153149136444603L, (long)l19);
                            Object[] objectArray6 = new Object[2];
                            objectArray6[1] = l15;
                            objectArray6[0] = debugValueSource;
                            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)4043633724731035912L, (long)l19);
                            if (this.A.a().booleanValue()) {
                                f = ((qv_)((Object)callSite)).d * (float)callSite2;
                                Object[] objectArray7 = new Object[10];
                                objectArray7[9] = Float.valueOf(f);
                                objectArray7[8] = Float.valueOf(f);
                                objectArray7[7] = ((qv_)((Object)callSite)).b;
                                objectArray7[6] = ((Entity)debugValueSource).getZ();
                                objectArray7[5] = l18;
                                objectArray7[4] = ((Entity)debugValueSource).getY() + (double)(((Entity)debugValueSource).getBbHeight() / 2.0f);
                                objectArray7[3] = ((Entity)debugValueSource).getX();
                                objectArray7[2] = qh_.e.z;
                                objectArray7[1] = qh_.e.y;
                                objectArray7[0] = qh_.e.x;
                                gT2.d.p(objectArray7);
                                try {
                                    if (qk_2 == null) break block46;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray8 = new Object[10];
                                objectArray8[9] = Float.valueOf(f);
                                objectArray8[8] = Float.valueOf(f);
                                objectArray8[7] = ((qv_)((Object)callSite)).b;
                                objectArray8[6] = ((Entity)debugValueSource).getZ();
                                objectArray8[5] = l18;
                                objectArray8[4] = ((Entity)debugValueSource).getY() + (double)(((Entity)debugValueSource).getBbHeight() / 2.0f);
                                objectArray8[3] = ((Entity)debugValueSource).getX();
                                objectArray8[2] = qh_.e.z;
                                objectArray8[1] = qh_.e.y;
                                objectArray8[0] = qh_.e.x;
                                qk_2.p(objectArray8);
                            }
                        }
                        Object[] objectArray9 = new Object[5];
                        objectArray9[4] = (double)callSite2;
                        objectArray9[3] = callSite;
                        objectArray9[2] = debugValueSource;
                        objectArray9[1] = l;
                        objectArray9[0] = gT2;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)4281197700093700228L, (long)l19);
                        ++this.ad;
                    }
                    Object[] objectArray10 = new Object[2];
                    objectArray10[1] = debugValueSource;
                    objectArray10[0] = l12;
                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)4098705833133944570L, (long)l19) == false) continue;
                    Object[] objectArray11 = new Object[1];
                    objectArray11[0] = l14;
                    d = new Vec3((double)((BlockEntity)debugValueSource).getBlockPos().getX() + 0.5, (double)((BlockEntity)debugValueSource).getBlockPos().getY() + 0.5, (double)((BlockEntity)debugValueSource).getBlockPos().getZ() + 0.5).distanceTo(t2.b(objectArray11));
                    try {
                        if (d > (double)this.y.a(new Object[0]).intValue()) {
                        }
                        break block47;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
                Object[] objectArray12 = new Object[2];
                objectArray12[1] = d;
                objectArray12[0] = l17;
                callSite2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)4293153149136444603L, (long)l19);
                Object[] objectArray13 = new Object[2];
                objectArray13[1] = l13;
                objectArray13[0] = debugValueSource;
                callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray13, (long)4069260694094603026L, (long)l19);
                if (this.A.a().booleanValue()) {
                    f = ((qv_)((Object)callSite)).d * (float)callSite2;
                    Object[] objectArray14 = new Object[10];
                    objectArray14[9] = Float.valueOf(f);
                    objectArray14[8] = Float.valueOf(f);
                    objectArray14[7] = ((qv_)((Object)callSite)).b;
                    objectArray14[6] = (double)((BlockEntity)debugValueSource).getBlockPos().getZ() + 0.5;
                    objectArray14[5] = l18;
                    objectArray14[4] = (double)((BlockEntity)debugValueSource).getBlockPos().getY() + 0.5;
                    objectArray14[3] = (double)((BlockEntity)debugValueSource).getBlockPos().getX() + 0.5;
                    objectArray14[2] = qh_.e.z;
                    objectArray14[1] = qh_.e.y;
                    objectArray14[0] = qh_.e.x;
                    gT2.d.p(objectArray14);
                    try {
                        if (qk_2 == null) break block48;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray15 = new Object[10];
                    objectArray15[9] = Float.valueOf(f);
                    objectArray15[8] = Float.valueOf(f);
                    objectArray15[7] = ((qv_)((Object)callSite)).b;
                    objectArray15[6] = (double)((BlockEntity)debugValueSource).getBlockPos().getZ() + 0.5;
                    objectArray15[5] = l18;
                    objectArray15[4] = (double)((BlockEntity)debugValueSource).getBlockPos().getY() + 0.5;
                    objectArray15[3] = (double)((BlockEntity)debugValueSource).getBlockPos().getX() + 0.5;
                    objectArray15[2] = qh_.e.z;
                    objectArray15[1] = qh_.e.y;
                    objectArray15[0] = qh_.e.x;
                    qk_2.p(objectArray15);
                }
            }
            Object[] objectArray16 = new Object[5];
            objectArray16[4] = (double)callSite2;
            objectArray16[3] = callSite;
            objectArray16[2] = debugValueSource;
            objectArray16[1] = gT2;
            objectArray16[0] = l10;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray16, (long)4038661765776657293L, (long)l19);
            ++this.ad;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List c(Object[] objectArray) {
        ArrayList<BlockEntity> arrayList;
        block4: {
            long l = (Long)objectArray[0];
            long l10 = (l = bb ^ l) ^ 0x5A3475124F07L;
            ArrayList<BlockEntity> arrayList2 = new ArrayList<BlockEntity>();
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            Iterator iterator = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-412091116160475720L, (long)l).iterator();
            CallSite callSite = StringDecryptor.a("r", (long)-506058673043016863L, (long)l);
            block1: while (iterator.hasNext()) {
                LevelChunk levelChunk = (LevelChunk)iterator.next();
                do {
                    if (l >= 0L) {
                        arrayList = arrayList2;
                        if (callSite == false) break block4;
                        arrayList.addAll(levelChunk.getBlockEntities().values());
                    }
                    if (callSite != false) continue block1;
                } while (l < 0L);
            }
            arrayList = arrayList2;
        }
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private List d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = bb ^ l;
        ArrayList<LevelChunk> arrayList = new ArrayList<LevelChunk>();
        int n = n0.l.options.renderDistance().get();
        int n10 = -n;
        CallSite callSite = StringDecryptor.a("r", (long)4333854874410246264L, (long)l);
        while (n10 <= n) {
            CallSite callSite2;
            block11: {
                block12: {
                    int n11 = -n;
                    while (n11 <= n) {
                        CallSite callSite3;
                        block13: {
                            block14: {
                                block15: {
                                    LevelChunk levelChunk = n0.l.level.getChunkSource().getChunkNow((int)n0.l.player.getX() / 0 + n10, (int)n0.l.player.getZ() / 0 + n11);
                                    callSite2 = callSite;
                                    if (l < 0L) break block11;
                                    if (callSite2 != false) break block12;
                                    try {
                                        callSite3 = callSite;
                                        if (l < 0L) break block13;
                                        if (callSite3 != false) break block14;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (levelChunk == null) break block15;
                                    arrayList.add(levelChunk);
                                }
                                ++n11;
                            }
                            callSite3 = callSite;
                        }
                        if (callSite3 == false) continue;
                    }
                    if (l > 0L) {
                        ++n10;
                    }
                }
                callSite2 = callSite;
            }
            if (callSite2 == false) continue;
        }
        return arrayList;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private double a(Object[] objectArray) {
        double d;
        double d9;
        double d10;
        block5: {
            block6: {
                long l = (Long)objectArray[0];
                d10 = (Double)objectArray[1];
                l = bb ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)2609137149943117929L, (long)l);
                d9 = this.P.a(new Object[0]).floatValue();
                d = 0.0;
                if (callSite != false) break block5;
                if (d9 != d) break block6;
                return 1.0;
            }
            d9 = 1.0 - (double)this.P.a(new Object[0]).floatValue();
            d = this.y.a(new Object[0]).intValue();
        }
        double d11 = d9 * d;
        double d12 = Mth.clamp((d10 - d11) / ((double)this.y.a(new Object[0]).intValue() - d11), 0.0, 1.0);
        return 1.0 - d12;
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
    private qv_ b(Object[] objectArray) {
        boolean bl;
        block48: {
            CallSite callSite;
            Entity entity;
            block47: {
                entity = (Entity)objectArray[0];
                long l = (Long)objectArray[1];
                l = bb ^ l;
                CallSite callSite2 = StringDecryptor.a("r", (long)2153961740877567615L, (long)l);
                bl = entity instanceof ChestBoat;
                if (callSite2 != false) {
                    try {
                        if (bl) {
                            return this.X.a(new Object[0]);
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = entity instanceof ChestRaft;
                }
                callSite = callSite2;
                if (l >= 0L) {
                    if (callSite != false) {
                        try {
                            if (bl) {
                                return this.Y.a(new Object[0]);
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = entity instanceof MinecartChest;
                    }
                    callSite = callSite2;
                }
                if (l >= 0L) {
                    if (callSite != false) {
                        try {
                            if (bl) {
                                return this.Z.a(new Object[0]);
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = entity instanceof MinecartFurnace;
                    }
                    callSite = callSite2;
                }
                if (l >= 0L) {
                    if (callSite != false) {
                        try {
                            if (bl) {
                                return this.aa.a(new Object[0]);
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = entity instanceof AbstractMinecartContainer;
                    }
                    callSite = callSite2;
                }
                if (l <= 0L) break block47;
                if (callSite != false) {
                    try {
                        if (bl) {
                            return this.ab.a(new Object[0]);
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = entity instanceof AbstractChestedHorse;
                }
                if (l <= 0L) break block48;
                callSite = callSite2;
            }
            if (callSite != false) {
                try {
                    if (bl) return this.ac.a(new Object[0]);
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = entity instanceof Llama;
            }
        }
        if (!bl) return this.W.a(new Object[0]);
        return this.ac.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        bb = 128389777754492L;
        fb = new HashMap(13);
        x = new n0();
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

