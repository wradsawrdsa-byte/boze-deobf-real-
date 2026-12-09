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
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.dx_;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gT;
import dev.boze.client.j_;
import dev.boze.client.nY;
import dev.boze.client.pS;
import dev.boze.client.pT;
import dev.boze.client.qX;
import dev.boze.client.qk_;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.tB;
import dev.boze.client.tW;
import dev.boze.client.u0;
import dev.boze.client.wf_;
import dev.boze.client.wg;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.security.Key;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.BiConsumer;
import java.util.function.IntFunction;
import java.util.function.Predicate;
import java.util.function.ToDoubleFunction;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.block.AirBlock;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Half;
import net.minecraft.world.level.block.state.properties.SlabType;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.Shapes;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class n8
extends Module
implements j_ {
    public static final n8 x;
    private final qX y;
    private final BooleanOption z;
    private final rt_ A;
    private final BooleanOption B;
    private final IntOption C;
    private final rt_ D;
    private final rt_ E;
    private final BooleanOption F;
    public final rt_ G;
    public final FloatOption H;
    private final BooleanOption I;
    public final BooleanOption J;
    public final FloatOption K;
    public final FloatOption L;
    private final BooleanOption M;
    private final BooleanOption N;
    private final FloatOption O;
    private final rt_ P;
    private final rt_ Q;
    private int R;
    private final List S;
    private final CopyOnWriteArrayList T;
    private final ConcurrentHashMap U;
    private final List V;
    private int W;
    private static final long X;
    private static final Map ab;
    private static final long fb;

    public n8() {
        long l;
        long l10 = l = X ^ 0x402F3D7DAA8DL;
        long l11 = l10 ^ 0x45FA22A28238L;
        long l12 = l10 ^ 0x27FABB87DD50L;
        int n = (int)(l12 >>> 32);
        int n10 = (int)(l12 << 32 >>> 48);
        int n11 = (int)(l12 << 48 >>> 48);
        long l13 = l10 ^ 0x530928F011BL;
        long l14 = l10 ^ 0x4775B0BCDA0BL;
        long l15 = l10 ^ 0x6C476842DB06L;
        int n12 = (int)(l15 >>> 32);
        int n13 = (int)(l15 << 32 >>> 48);
        int n14 = (int)(l15 << 48 >>> 48);
        super("WorldESP", "Various miscellaneous world renders", ModuleCategory.Render, l14);
        this.y = new qX();
        this.z = new BooleanOption("OldSigns", false, "Highlights pre 1.9 signs");
        this.A = new rt_(l11, "Color", qx_.i, "Color for old signs", (Option)this.z);
        this.B = new BooleanOption("MobSpawns", false, "Shows where mobs can spawn");
        this.C = new IntOption(n12, (short)n13, "Range", 4, (char)n14, 3, 20, 1, "Range for mob spawn renders", this.B);
        this.D = new rt_(l11, "Current", qx_.l, "Color for blocks where mobs can currently spawn", (Option)this.B);
        this.E = new rt_(l11, "Later", qx_.m, "Color for blocks where mobs might spawn later", (Option)this.B);
        this.F = new BooleanOption("CrystalCircles", false, "Shows circles around crystal spawns");
        this.G = new rt_(l11, "Color", qx_.j, "Circle color", (Option)this.F);
        this.H = new FloatOption("Duration", 1.0f, 0.1f, 5.0f, n, 0.1f, "Circle rise animation duration", (short)n10, this.F, n11);
        this.I = new BooleanOption("OnlyOwn", false, l13, "Only show for self-placed crystals", (Option)this.F);
        this.J = new BooleanOption("Fade", true, l13, "Fade out circles over time", (Option)this.F);
        this.K = new FloatOption("Diameter", 1.0f, 0.1f, 1.5f, n, 0.1f, "Circle diameter", (short)n10, this.F, n11);
        this.L = new FloatOption("Height", 1.0f, 0.1f, 2.0f, n, 0.1f, "Circle rise height", (short)n10, this.F, n11);
        this.M = new BooleanOption("Shader", false, l13, "Apply line bloom to circles\nThickness in Shader module controls bloom strength\n", (Option)this.F);
        this.N = new BooleanOption("BedPaths", false, "Highlights beds and calculates fastest mining paths");
        this.O = new FloatOption("Radius", 20.0f, 10.0f, 100.0f, n, 5.0f, "Radius to search for beds", (short)n10, this.N, n11);
        this.P = new rt_(l11, "Bed", qx_.l, "Color for bed blocks", (Option)this.N);
        this.Q = new rt_(l11, "Path", qx_.n, "Color for fastest mining path", (Option)this.N);
        this.R = 0;
        this.S = new ArrayList();
        this.T = new CopyOnWriteArrayList();
        this.U = new ConcurrentHashMap();
        this.V = new ArrayList();
        this.W = 0;
        this.G.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        int n;
        block12: {
            long l = (Long)objectArray[0];
            CallSite callSite = StringDecryptor.a("r", (long)-5011056453220388370L, (long)l);
            n = this.N.a().booleanValue();
            if (callSite == false) return String.valueOf(n);
            try {
                if (n == 0) break block12;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl = this.V.isEmpty();
            if (!bl) {
                return this.V.size() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/n8.b>";
            }
        }
        n = this.R;
        return String.valueOf(n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gT var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object[] v25 = new Object[0];
        Object v26 = null;
        Object v27 = null;
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        Object var16_9 = null;
        Object var17_10 = null;
        Object var18_11 = null;
        Object var19_12 = null;
        Object var20_16 = null;
        Object var21_18 = null;
        Object var22_19 = null;
        Object var23_20 = null;
        Object var24_14 = null;
        Object var25_13 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        v0 = var2_2 = n8.X ^ 124005444982770L;
        var4_3 = v0 ^ 131789203324638L;
        var6_4 = v0 ^ 71187550509015L;
        var8_5 = v0 ^ 59128178469723L;
        var10_6 = v0 ^ 30758944465911L;
        var12_7 = v0 ^ 11819080472723L;
        var14_8 = v0 ^ 109259731275367L;
        var16_9 = di_.b();
        if (!this.z.a().booleanValue()) { /* pseudo: GOTO lbl26 */ }
        this.R = 0;
        v1 = new Object[1];
        v1[0] = var14_8;
        var17_10 = StringDecryptor.a("\u00fd", (Object)this, (Object)v1, (long)2430198022876354241L, (long)var2_2).iterator();
        while (true) {
            block61: {
                block64: {
                    if (var17_10.hasNext()) {
                        var18_11 = (BlockEntity)var17_10.next();
                        v2 = var18_11 instanceof SignBlockEntity;
                    }
lbl26:
                    // 3 sources

                    if (!this.B.a().booleanValue()) break block64;
                    try {
                        v4 = this.S.isEmpty();
                    }
                    catch (MatchException v5) {
                        throw v5;
                    }
                    catch (MatchException v6) {
                        throw v6;
                    }
                    if (v4) break block64;
                    for (Iterator<E> var18_11 : this.S) {
                        block65: {
                            block60: {
                                var19_12 = new AABB(var18_11.a.getX(), var18_11.a.getY(), var18_11.a.getZ(), var18_11.a.getX() + 1, var18_11.a.getY(), var18_11.a.getZ() + 1);
                                try {
                                    v7 = var1_1;
                                    v8 = var19_12;
                                    if (!var18_11.b) break block60;
                                }
                                catch (MatchException v9) {
                                    throw v9;
                                }
                                catch (MatchException v10) {
                                    throw v10;
                                }
                                v11 = this.D.a(new Object[0]);
                                break block65;
                            }
                            v11 = this.E.a(new Object[0]);
                        }
                        v12 = new Object[8];
                        v12[7] = 0;
                        v12[6] = Float.valueOf(1.0f);
                        v12[5] = Float.valueOf(1.0f);
                        v12[4] = var8_5;
                        v12[3] = dx_.Lines;
                        v12[2] = v11;
                        v12[1] = v8;
                        v12[0] = v7;
                        this.y.l(v12);
                    }
                }
                if (this.F.a().booleanValue()) {
                    block63: {
                        block62: {
                            try {
                                v13 = n8.l.player;
                            }
                            catch (MatchException v14) {
                                throw v14;
                            }
                            catch (MatchException v15) {
                                throw v15;
                            }
                            if (v13 == null) break block61;
                            try {
                                if (n8.l.player.tickCount % 20 != 0) break block62;
                            }
                            catch (MatchException v17) {
                                throw v17;
                            }
                            catch (MatchException v18) {
                                throw v18;
                            }
                            v19 = this;
                            if (v19.I.a().booleanValue()) {
                                // pseudo: this.U.forEach((BiConsumer<BlockPos, Long>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;Ljava/lang/Object;)V, lambda$onRender3D$0(net.minecraft.core.BlockPos java.lang.Long ), (Lnet/minecraft/core/BlockPos;Ljava/lang/Long;)V)((n8)this));
                            }
                        }
                        var17_10 = null;
                        try {
                            if (!this.M.a().booleanValue()) break block63;
                        }
                        catch (MatchException v21) {
                            throw v21;
                        }
                        catch (MatchException v22) {
                            throw v22;
                        }
                        v23 = new Object[2];
                        v23[1] = var12_7;
                        v23[0] = (int)nY.x.I.a(new Object[0]);
                        qX.e(v23);
                        v24 = new Object[1];
                        v24[0] = var10_6;
                        var17_10 = qX.a(v24);
                    }
                    var25_13 = var18_11 = var17_10;
                    var24_14 = var1_1;
                    // pseudo: this.T.removeIf((Predicate<pT>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$onRender3D$1(dev.boze.client.gT dev.boze.client.qk_ dev.boze.client.pT ), (Ldev/boze/client/pT;)Z)((gT)var24_14, var25_13));
                }
            }
            if (this.N.a().booleanValue()) {
                for (Iterator<E> var18_11 : this.V) {
                    for (BlockPos var22_19 : var18_11.a) {
                        var23_20 = new AABB(var22_19);
                        v25 = new Object[4];
                        v25[3] = this.P.a(new Object[0]);
                        v25[2] = var23_20;
                        v25[1] = var6_4;
                        v25[0] = var1_1;
                        this.y.g(v25);
                    }
                    try {
                        if (var18_11.c == null) continue;
                    }
                    catch (MatchException v26) {
                        throw v26;
                    }
                    catch (MatchException v27) {
                        throw v27;
                    }
                    for (BlockPos var20_16 : var18_11.c) {
                        var21_18 = new AABB(var20_16);
                        v28 = new Object[4];
                        v28[3] = this.Q.a(new Object[0]);
                        v28[2] = var21_18;
                        v28[1] = var6_4;
                        v28[0] = var1_1;
                        this.y.g(v28);
                    }
                }
            }
            return;
            if (!v2) continue;
            var19_12 = (SignBlockEntity)var18_11;
            try {
                v29 = new Object[2];
                v29[1] = var19_12;
                v29[0] = var4_3;
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)v29, (long)2586418922241119217L, (long)var2_2) == false) continue;
            }
            catch (MatchException v30) {
                throw v30;
            }
            catch (MatchException v31) {
                throw v31;
            }
            catch (MatchException v32) {
                throw v32;
            }
            ++this.R;
            v33 = new Object[4];
            v33[3] = this.A.a(new Object[0]);
            v33[2] = new AABB(var19_12.getBlockPos());
            v33[1] = var6_4;
            v33[0] = var1_1;
            this.y.g(v33);
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        boolean v9 = false;
        Object var10_7 = null;
        Object var11_8 = null;
        Object var11_9 = null;
        Object var12_10 = null;
        Object var12_11 = null;
        Object var12_12 = null;
        Object var13_13 = null;
        Object var13_14 = null;
        Object var13_15 = null;
        Object var13_16 = null;
        Object var14_17 = null;
        Object var14_18 = null;
        Object var15_19 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block46: {
            v0 = var2_2 = n8.X ^ 128848180876453L;
            var4_3 = v0 ^ 128740651507106L;
            var6_4 = v0 ^ 80619680184495L;
            var8_5 = di_.b();
            if (var1_1.a(new Object[0]) == RotationMode.Grim) {
                return;
            }
            if (!this.B.a().booleanValue()) break block46;
            this.S.clear();
            var9_6 = n8.l.player.blockPosition();
            block31: for (var10_7 = -this.C.a(new Object[0]).intValue(); var10_7 <= this.C.a(new Object[0]); ++var10_7) {
                var11_8 = -this.C.a(new Object[0]).intValue();
                while (true) {
                    if (var11_8 > this.C.a(new Object[0])) continue block31;
                    for (var12_10 = -this.C.a(new Object[0]).intValue(); var12_10 <= this.C.a(new Object[0]); ++var12_10) {
                        block47: {
                            block44: {
                                var13_13 = var9_6.offset(var10_7, var11_8, var12_10);
                                v1 = new Object[3];
                                v1[2] = n8.l.level.getBlockState(var13_13);
                                v1[1] = var6_4;
                                v1[0] = var13_13;
                                var14_17 /* !! */  = (int)StringDecryptor.a("r", (Object)v1, (long)-6858764234694792236L, (long)var2_2);
                                if (var14_17 /* !! */  <= 0) continue;
                                try {
                                    v2 = this.S;
                                    v3 = v4;
                                    v5 = v4;
                                    v6 = var13_13;
                                    if (var14_17 /* !! */  != 1) break block44;
                                }
                                catch (MatchException v7) {
                                    throw v7;
                                }
                                catch (MatchException v8) {
                                    throw v8;
                                }
                                v9 = true;
                                break block47;
                            }
                            v9 = false;
                        }
                        v3(v6, v9);
                        v2.add(v5);
                    }
                    ++var11_8;
                }
            }
        }
        if (!this.N.a().booleanValue()) { /* pseudo: GOTO lbl98 */ }
        try {
            ++this.W;
            v10 = this;
        }
        catch (MatchException v11) {
            throw v11;
        }
        catch (MatchException v12) {
            throw v12;
        }
        if (v10.W % 20 != 0) {
            return;
        }
        this.V.clear();
        var9_6 = n8.l.player.blockPosition();
        var10_7 = this.O.a(new Object[0]).intValue();
        var11_9 = new ArrayList<BlockPos>();
        var12_10 = -var10_7;
        while (true) {
            if (var12_10 > var10_7) break;
            for (var13_14 = -var10_7; var13_14 <= var10_7; ++var13_14) {
                for (var14_17 /* !! */  = -var10_7; var14_17 /* !! */  <= var10_7; ++var14_17 /* !! */ ) {
                    var15_19 = var9_6.offset(var12_10, var13_14, var14_17 /* !! */ );
                    if (!(n8.l.level.getBlockState((BlockPos)var15_19).getBlock() instanceof BedBlock)) continue;
                    var11_9.add((BlockPos)var15_19);
                }
            }
            ++var12_10;
        }
        v13 = new Object[4];
        // pseudo: v13[3] = (ToDoubleFunction<BlockPos>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)D, a(net.minecraft.core.BlockPos ), (Lnet/minecraft/core/BlockPos;)D)((n8)this);
        v13[2] = var4_3;
        v13[1] = var11_9;
        v13[0] = n8.l.level;
        var12_11 = u0.a(v13).iterator();
        while (true) {
            block49: {
                block45: {
                    block48: {
                        if (!var12_11.hasNext()) break block48;
                        var13_15 = (wf_)var12_11.next();
                        if (!var13_15.b6()) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    for (var12_12 = 0; var12_12 < this.V.size(); ++var12_12) {
                        var13_16 = (pS)this.V.get(var12_12);
                    }
lbl98:
                    // 2 sources

                    return;
                    try {
                        v15 = var13_15.b5();
                    }
                    catch (MatchException v16) {
                        throw v16;
                    }
                    catch (MatchException v17) {
                        throw v17;
                    }
                    if (v15.isEmpty()) lbl_1000:
                    // 2 sources

                    {
                        v18 = null;
                    } else {
                        v18 = ((wg)var13_15.b5().get(0)).b9();
                    }
                    var14_18 = v18;
                    try {
                        if (!var13_15.b7()) break block45;
                    }
                    catch (MatchException v19) {
                        throw v19;
                    }
                    catch (MatchException v20) {
                        throw v20;
                    }
                    v21 = null;
                    break block49;
                }
                v21 = var13_15.b4();
            }
            var15_19 = v21;
            // pseudo: this.V.add(new pS((BlockPos[])var13_15.b3().toArray((IntFunction<BlockPos[]>)LambdaMetafactory.metafactory(null, null, null, (I)Ljava/lang/Object;, lambda$onRotate$0(int ), (I)[Lnet/minecraft/core/BlockPos;)()), (List)var15_19, var14_18));
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fW fW2) {
        Object object;
        Object object2;
        block23: {
            long l = X ^ 0x48411E3199ECL;
            long l10 = l ^ 0x5ADADB70E277L;
            int n = di_.b();
            boolean bl = this.F.a();
            if (n == 0) {
                try {
                    if (!bl) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.I.a();
            }
            if (!bl) return;
            object2 = fW2.c;
            Packet packet = object2;
            if (n == 0) {
                try {
                    if (!(packet instanceof ServerboundUseItemOnPacket)) return;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                packet = object2;
            }
            ServerboundUseItemOnPacket serverboundUseItemOnPacket = (ServerboundUseItemOnPacket)packet;
            object2 = serverboundUseItemOnPacket.getHitResult();
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            object = tB.c(objectArray).getItem();
            if (n != 0) return;
            try {
                if (object == Items.END_CRYSTAL) break block23;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Item item = n8.l.player.getOffhandItem().getItem();
            if (item != Items.END_CRYSTAL) return;
        }
        object = this.U.put(((BlockHitResult)object2).getBlockPos(), System.currentTimeMillis());
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fV fV2) {
        block30: {
            long l = X ^ 0xE3BBA6FD215L;
            int n = di_.c();
            if (this.F.a().booleanValue()) {
                ClientboundAddEntityPacket clientboundAddEntityPacket;
                Object object = fV2.c;
                Packet packet = object;
                if (n != 0) {
                    try {
                        if (!(packet instanceof ClientboundAddEntityPacket)) break block30;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    packet = object;
                }
                ClientboundAddEntityPacket clientboundAddEntityPacket2 = clientboundAddEntityPacket = (ClientboundAddEntityPacket)packet;
                if (n != 0) {
                    try {
                        if (StringDecryptor.a("\u00fd", (Object)clientboundAddEntityPacket2, (long)7213136276792869693L, (long)l) != EntityTypes.END_CRYSTAL) break block30;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    clientboundAddEntityPacket2 = clientboundAddEntityPacket;
                }
                object = BlockPos.containing(clientboundAddEntityPacket2.getX(), clientboundAddEntityPacket.getY() - 1.0, clientboundAddEntityPacket.getZ());
                boolean bl = this.I.a();
                if (n != 0) {
                    block31: {
                        try {
                            if (!bl) break block31;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        boolean bl2 = this.U.containsKey(object);
                        if (!bl2) break block30;
                    }
                    this.T.add(new pT(this, new Vec3(clientboundAddEntityPacket.getX(), clientboundAddEntityPacket.getY(), clientboundAddEntityPacket.getZ())));
                    Boolean bl3 = this.I.a();
                    bl = bl3;
                }
                if (bl) {
                    this.U.remove(object);
                }
            }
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
            long l10 = (l = X ^ l) ^ 0x29E8A0DAF70AL;
            ArrayList<BlockEntity> arrayList2 = new ArrayList<BlockEntity>();
            CallSite callSite = StringDecryptor.a("r", (long)2245431393764709554L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            Iterator iterator = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)2167817498206108475L, (long)l).iterator();
            block1: while (iterator.hasNext()) {
                LevelChunk levelChunk = (LevelChunk)iterator.next();
                do {
                    if (l > 0L) {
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
        l = X ^ l;
        ArrayList<LevelChunk> arrayList = new ArrayList<LevelChunk>();
        CallSite callSite = StringDecryptor.a("r", (long)6614877638137939856L, (long)l);
        int n = n8.l.options.renderDistance().get();
        int n10 = -n;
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
                                    LevelChunk levelChunk = n8.l.level.getChunkSource().getChunkNow((int)n8.l.player.getX() / 0 + n10, (int)n8.l.player.getZ() / 0 + n11);
                                    callSite2 = callSite;
                                    if (l <= 0L) break block11;
                                    if (callSite2 != false) break block12;
                                    try {
                                        callSite3 = callSite;
                                        if (l <= 0L) break block13;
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
                    if (l >= 0L) {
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
    private static int a(Object[] objectArray) {
        CallSite callSite;
        int n;
        CallSite callSite2;
        long l;
        BlockPos blockPos;
        block43: {
            block44: {
                block41: {
                    BlockState blockState;
                    block42: {
                        BlockState blockState2;
                        blockPos = (BlockPos)objectArray[0];
                        l = (Long)objectArray[1];
                        BlockState blockState3 = (BlockState)objectArray[2];
                        long l10 = (l = X ^ l) ^ 0x2504BA74541EL;
                        callSite2 = StringDecryptor.a("r", (long)2887848278147167311L, (long)l);
                        int n10 = blockState3.getBlock() instanceof AirBlock;
                        if (callSite2 != false) return n10;
                        if (n10 == 0) {
                            return 0;
                        }
                        BlockPos blockPos2 = blockPos.below();
                        BlockState blockState4 = blockState2 = n8.l.level.getBlockState(blockPos2);
                        if (l > 0L) {
                            try {
                                if (blockState4.getBlock() == Blocks.BEDROCK) {
                                    return 0;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            blockState4 = blockState2;
                        }
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = l10;
                        objectArray2[0] = blockState4;
                        try {
                            if (StringDecryptor.a("r", (Object)objectArray2, (long)3088892008272856448L, (long)l) != false) break block41;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        blockState = blockState2;
                        if (l <= 0L) break block42;
                        if (blockState.getCollisionShape(n8.l.level, blockPos2) != Shapes.block()) {
                            return 0;
                        }
                        blockState = blockState2;
                    }
                    n = blockState.propagatesSkylightDown() ? 1 : 0;
                    callSite = callSite2;
                    if (l < 0L) break block43;
                    if (callSite == false) {
                        try {
                            if (n != 0) {
                                return 0;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                    }
                    break block44;
                }
                n = n8.l.level.getBrightness(LightLayer.BLOCK, blockPos);
            }
            callSite = callSite2;
        }
        if (l > 0L) {
            if (callSite == false) {
                try {
                    if (n > 0) {
                        return 0;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n = n8.l.level.getBrightness(LightLayer.SKY, blockPos);
            }
            callSite = callSite2;
        }
        if (callSite != false) return n;
        try {
            if (n <= 0) return 2;
            return 1;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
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
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = X ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-1818812717372150439L, (long)l);
        boolean bl = this.B.a();
        if (callSite != false) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = this.S.isEmpty();
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 != false) {
                try {
                    if (bl) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.D.a((Object[])new Object[0]).b instanceof qs_;
            }
            callSite2 = callSite;
        }
        if (callSite2 == false) return bl;
        try {
            if (!bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        bl = this.E.a((Object[])new Object[0]).b instanceof qs_;
        if (callSite == false) return bl;
        if (bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = X ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-1864603200815318461L, (long)l);
        boolean bl = this.B.a();
        if (callSite == false) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = this.S.isEmpty();
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 == false) {
                try {
                    if (bl) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.D.a((Object[])new Object[0]).b instanceof qs_;
            }
            callSite2 = callSite;
        }
        if (callSite2 != false) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        bl = this.E.a((Object[])new Object[0]).b instanceof qs_;
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = X ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-8965542696905482289L, (long)l);
        int n = this.z.a().booleanValue();
        if (callSite == false) {
            try {
                if (n == 0) return 0 != 0;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n = this.R;
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 == false) {
                try {
                    if (n <= 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n = this.A.a((Object[])new Object[0]).b instanceof qs_;
            }
            callSite2 = callSite;
        }
        if (callSite2 != false) return n != 0;
        if (n != 0) return 0 != 0;
        return 1 != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = X ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)1019351061201880510L, (long)l);
        int n = this.z.a().booleanValue();
        if (callSite != false) {
            try {
                if (n == 0) return 0 != 0;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n = this.R;
        }
        CallSite callSite2 = callSite;
        if (l > 0L) {
            if (callSite2 != false) {
                try {
                    if (n <= 0) return 0 != 0;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n = this.A.a((Object[])new Object[0]).b instanceof qs_;
            }
            callSite2 = callSite;
        }
        if (callSite2 == false) return n != 0;
        if (n == 0) return 0 != 0;
        return 1 != 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = X ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)1533194087086508314L, (long)l);
        boolean bl = this.N.a();
        if (callSite == false) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = this.V.isEmpty();
        }
        CallSite callSite2 = callSite;
        if (l > 0L) {
            if (callSite2 == false) {
                try {
                    if (bl) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.P.a((Object[])new Object[0]).b instanceof qs_;
            }
            callSite2 = callSite;
        }
        if (callSite2 != false) return bl;
        try {
            if (!bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        bl = this.Q.a((Object[])new Object[0]).b instanceof qs_;
        if (callSite != false) return bl;
        if (bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = X ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-3180694384974196857L, (long)l);
        boolean bl = this.N.a();
        if (callSite == false) {
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = this.V.isEmpty();
        }
        CallSite callSite2 = callSite;
        if (l > 0L) {
            if (callSite2 == false) {
                try {
                    if (bl) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.P.a((Object[])new Object[0]).b instanceof qs_;
            }
            callSite2 = callSite;
        }
        if (callSite2 != false) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        bl = this.Q.a((Object[])new Object[0]).b instanceof qs_;
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    }

    private double a(BlockPos blockPos) {
        long l;
        long l10 = l = X ^ 0x4C87D8148B26L;
        long l11 = l10 ^ 0x78A89DB091BBL;
        long l12 = l10 ^ 0x3C4A6B3E9B74L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l12;
        objectArray[0] = blockPos;
        CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)4419070582697858552L, (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = callSite;
        objectArray2[1] = l11;
        objectArray2[0] = blockPos;
        float f = tW.a(objectArray2);
        double d = f > 0.0f ? 1.0 / (double)f : Double.MAX_VALUE;
        return d;
    }

    // removed duplicate method

    private static /* synthetic */ BlockPos[] lambda$onRotate$0(int n) {
        return new BlockPos[n];
    }

    private static /* synthetic */ boolean lambda$onRender3D$1(gT gT2, qk_ qk_2, pT pT2) {
        long l = X ^ 0x224684FF7EE3L;
        long l10 = l ^ 0x15ED95E622F1L;
        int n = (int)(l10 >>> 48);
        int n10 = (int)(l10 << 16 >>> 48);
        int n11 = (int)(l10 << 32 >>> 32);
        Object[] objectArray = new Object[5];
        objectArray[4] = n11;
        objectArray[3] = (int)((short)n10);
        objectArray[2] = qk_2;
        objectArray[1] = gT2;
        objectArray[0] = (int)((short)n);
        return pT2.a(objectArray);
    }

    private /* synthetic */ void lambda$onRender3D$0(BlockPos blockPos, Long l) {
        long l10 = X ^ 0x6864BC50C0E2L;
        if (System.currentTimeMillis() - l > fb) {
            this.U.remove(blockPos);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        X = 123823361536330L;
        ab = new HashMap(13);
        long l = X ^ 0x27D71FB4AF34L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 4448496262811523425L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                fb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new n8();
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

