/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.by_;
import dev.boze.client.o0;
import dev.boze.client.o9;
import dev.boze.client.tn_;
import dev.boze.client.vq_;
import dev.boze.client.vx_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundBlockChangedAckPacket;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ServerboundUseItemPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.CollisionContext;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class oZ
implements MinecraftAccess {
    private final o0 a;
    private final o9 b = new o9();
    private final tn_ c = new tn_();
    private final AtomicInteger d = new AtomicInteger(-1);
    private final AtomicReference e = new AtomicReference();
    private by_ f = by_.Idle;
    private int g;
    private int h;
    private int i;
    private int j;
    private Vec3 k;
    private int m;
    private boolean n;
    private int o = -1;
    private double p;
    private int q;
    private static final long r = 84891614718270L;
    private static final Map u = new HashMap(13);

    public oZ(o0 o02) {
        this.a = o02;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = r ^ l) ^ 0x2F65A24719B6L;
        CallSite callSite = StringDecryptor.a("r", (long)6388313414927700360L, (long)l);
        if (callSite != null) {
            block6: {
                try {
                    if (oZ.l.player == null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = oZ.l.player.onGround();
                objectArray2[0] = oZ.l.player.position();
                StringDecryptor.a("\u00fd", (Object)this.b, (Object)objectArray2, (long)6426428633977542555L, (long)l);
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l10;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)6581307969318484799L, (long)l);
            this.o = -1;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block20: {
            long l = (Long)objectArray[0];
            long l10 = (l = r ^ l) ^ 0x7B46FEB6ECAEL;
            CallSite callSite = StringDecryptor.a("r", (long)7507425145215901952L, (long)l);
            oZ oZ2 = this;
            if (callSite != null) {
                block18: {
                    try {
                        if (oZ2.f == by_.Idle) break block18;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    StringDecryptor.a("\u00fd", (Object)this.a, (Object)"jump: dropped while %s", (Object)new Object[]{this.f}, (long)7754807348383114348L, (long)l);
                }
                this.f = by_.Idle;
                oZ2 = this;
            }
            if (callSite != null) {
                block19: {
                    try {
                        if (oZ2.n) break block19;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    oZ oZ3 = this;
                    if (!oZ3.c.a(new Object[0])) break block20;
                }
                oZ2 = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            oZ2.c.c(objectArray2);
        }
        this.n = false;
    }

    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = r ^ l) ^ 0x7A9A72CC7019L;
        CallSite callSite = StringDecryptor.a("r", (long)3533228713630742567L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)3673482939546964624L, (long)l);
        this.f = by_.Armed;
        this.g = oZ.l.player.tickCount;
        this.d.set(-1);
        CallSite callSite2 = callSite;
        this.e.set(null);
        this.o = -1;
        if (StringDecryptor.a("r", (long)3746276022008080501L, (long)l) != false) {
            StringDecryptor.a("r", "e0Kdn", (long)3487043183668739657L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        Packet packet;
        long l;
        long l10;
        block9: {
            l10 = (Long)objectArray[0];
            Packet packet2 = (Packet)objectArray[1];
            long l11 = l10 = r ^ l10;
            long l12 = l11 ^ 0x5BE740B8E668L;
            l = l11 ^ 0x74FD607B40ABL;
            CallSite callSite = StringDecryptor.a("r", (long)237783269151967843L, (long)l10);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = packet2;
            objectArray2[0] = l12;
            StringDecryptor.a("\u00fd", (Object)this.b, (Object)objectArray2, (long)41987672348258239L, (long)l10);
            CallSite callSite2 = callSite;
            if (this.f != by_.Armed) return;
            try {
                packet = packet2;
                if (callSite2 == null) break block9;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!(packet instanceof ServerboundUseItemPacket)) return;
            packet = packet2;
        }
        ServerboundUseItemPacket serverboundUseItemPacket = (ServerboundUseItemPacket)packet;
        if (l10 <= 0L) return;
        if (StringDecryptor.a("\u00fd", (Object)serverboundUseItemPacket, (long)80432153839562191L, (long)l10) != InteractionHand.MAIN_HAND) return;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l;
        objectArray3[0] = serverboundUseItemPacket;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)1272187413848256L, (long)l10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] objectArray) {
        Packet packet;
        Packet packet2 = (Packet)objectArray[0];
        long l = (Long)objectArray[1];
        l = r ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-328488053347356065L, (long)l);
        if (packet2 instanceof ClientboundBlockChangedAckPacket) {
            ClientboundBlockChangedAckPacket clientboundBlockChangedAckPacket = (ClientboundBlockChangedAckPacket)packet2;
            this.d.accumulateAndGet((int)StringDecryptor.a("\u00fd", (Object)clientboundBlockChangedAckPacket, (long)-386170906618511106L, (long)l), Math::max);
            if (l > 0L) {
                return;
            }
        }
        try {
            packet = packet2;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!(packet instanceof ClientboundExplodePacket)) return;
        ClientboundExplodePacket clientboundExplodePacket = (ClientboundExplodePacket)packet2;
        if (l < 0L) return;
        if (!((Optional)((Object)StringDecryptor.a("\u00fd", (Object)clientboundExplodePacket, (long)-382092882387918416L, (long)l))).isPresent()) return;
        this.e.set((Vec3)((Optional)((Object)StringDecryptor.a("\u00fd", (Object)clientboundExplodePacket, (long)-382092882387918416L, (long)l))).get());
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
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object[] v2 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object[] v9 = new Object[0];
        Object var11_11 = null;
        Object var12_7 = null;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        Object var16_12 = null;
        Object var17_13 = null;
        Object var18_14 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block10: {
            var4_2 = (ServerboundUseItemPacket)var1_1[0];
            var2_3 = (Long)var1_1[1];
            v0 = var2_3 = oZ.r ^ var2_3;
            var5_4 = v0 ^ 39433310917101L;
            var7_5 = v0 ^ 57718868545530L;
            var9_6 = v0 ^ 126843549556343L;
            var12_7 = oZ.l.player.position();
            var13_8 = new Vec3(var12_7.x, var12_7.y + (double)oZ.l.player.getEyeHeight(), var12_7.z);
            v1 = new Object[1];
            v1[0] = var5_4;
            var14_9 = StringDecryptor.a("\u00fd", (Object)this.b, (Object)v1, (long)7693718681086777668L, (long)var2_3);
            v2 = new Object[3];
            v2[2] = var14_9;
            v2[1] = var9_6;
            v2[0] = new vx_((double)StringDecryptor.a("\u00fd", (Object)var4_2, (long)7530939999047979057L, (long)var2_3), (double)StringDecryptor.a("\u00fd", (Object)var4_2, (long)7518628065446707860L, (long)var2_3));
            var15_10 = StringDecryptor.a("r", (Object)v2, (long)7620802103713730136L, (long)var2_3);
            var11_11 = StringDecryptor.a("r", (long)7699465789872858102L, (long)var2_3);
            var16_12 = 1;
            while (var16_12 <= 0) {
                block11: {
                    block12: {
                        block13: {
                            block14: {
                                var17_13 = var13_8.add((Vec3)var15_10);
                                var18_14 = oZ.l.level.clip(new ClipContext(var13_8, var17_13, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, CollisionContext.empty()));
                                v3 = var11_11;
                                if (var2_3 <= 0L) { /* pseudo: GOTO lbl31 */ }
                                if (v3 == null) break block10;
                                try {
                                    v3 = var11_11;
lbl31:
                                    // 2 sources

                                    if (var2_3 <= 0L) break block11;
                                    if (v3 == null) break block12;
                                }
                                catch (MatchException v4) {
                                    throw v4;
                                }
                                catch (MatchException v5) {
                                    throw v5;
                                }
                                if (var2_3 < 0L) break block13;
                                if (var18_14.getType() == HitResult.Type.MISS) break block14;
                                this.k = var18_14.getLocation().add(Vec3.atLowerCornerOf(var18_14.getDirection().getUnitVec3i()).scale(0.25));
                                this.j = var16_12;
                                this.h = (int)StringDecryptor.a("\u00fd", (Object)var4_2, (long)7728750145712924480L, (long)var2_3);
                                this.i = oZ.l.player.tickCount;
                                this.f = by_.AwaitAck;
                                v7 = new Object[]{};
                                v7[0] = this.h;
                                v8 = new Object[2];
                                v8[1] = var7_5;
                                v8[0] = var15_10;
                                v7[1] = StringDecryptor.a("r", (Object)v8, (long)7715155583687138936L, (long)var2_3);
                                v9 = new Object[2];
                                v9[1] = var7_5;
                                v9[0] = var14_9;
                                v7[2] = StringDecryptor.a("r", (Object)v9, (long)7715155583687138936L, (long)var2_3);
                                v7[3] = this.j;
                                v10 = new Object[2];
                                v10[1] = var7_5;
                                v10[0] = this.k;
                                v7[4] = StringDecryptor.a("r", (Object)v10, (long)7715155583687138936L, (long)var2_3);
                                v7[5] = var12_7.y - this.k.y;
                                StringDecryptor.a("\u00fd", (Object)this.a, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.f>", (Object)v7, (long)7595558271679719066L, (long)var2_3);
                                return;
                            }
                            var13_8 = var17_13;
                        }
                        ++var16_12;
                    }
                    v3 = var11_11;
                }
                if (v3 != null) continue;
            }
            StringDecryptor.a("\u00fd", (Object)this.a, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.f>", (Object)new Object[]{0}, (long)7595558271679719066L, (long)var2_3);
            this.f = by_.Idle;
            if (var2_3 >= 0L) {
                // empty if block
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void g(Object[] var1_1) {
        block31: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2 = oZ.r ^ var2_2;
            var4_3 = v0 ^ 47029342218775L;
            var6_4 = v0 ^ 53177989772693L;
            var8_5 = v0 ^ 94134231499946L;
            var10_6 = v0 ^ 6919536014656L;
            v1 = StringDecryptor.a("r", (long)3357128852792387513L, (long)var2_2);
            v2 = new Object[1];
            v2[0] = var10_6;
            StringDecryptor.a("\u00fd", (Object)this, (Object)v2, (long)3212182825798593715L, (long)var2_2);
            var12_7 = v1;
            try {
                if (!this.n) break block31;
            }
            catch (MatchException v3) {
                throw v3;
            }
            catch (MatchException v4) {
                throw v4;
            }
            v5 = new Object[1];
            v5[0] = var4_3;
            this.c.c(v5);
            this.n = false;
        }
        var13_8 = oZ.l.player.tickCount;
        switch (this.f.ordinal()) {
            case 0: {
                return;
            }
            case 1: {
                try {
                    if (var13_8 <= this.g) return;
                }
                catch (MatchException v6) {
                    throw v6;
                }
                catch (MatchException v7) {
                    throw v7;
                }
                StringDecryptor.a("\u00fd", (Object)this.a, (Object)"jump: the charge click never became a use packet", (Object)new Object[0], (long)3253795417845703381L, (long)var2_2);
                this.f = by_.Idle;
                return;
            }
            case 2: {
                try {
                    v8 = var13_8 - this.i;
                    v9 = 40;
                }
                catch (MatchException v10) {
                    throw v10;
                }
                catch (MatchException v11) {
                    throw v11;
                }
                if (v8 > v9) {
                }
                // pseudo: GOTO lbl61
                StringDecryptor.a("\u00fd", (Object)this.a, (Object)"jump: no ack for sequence %d in %d ticks, no jump", (Object)new Object[]{this.h, 40}, (long)3253795417845703381L, (long)var2_2);
                this.f = by_.Idle;
                return;
lbl61:
                // 1 sources

                if (this.d.get() < this.h) {
                    return;
                }
                v13 = new Object[2];
                v13[1] = var13_8;
                v13[0] = var8_5;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v13, (long)3376229623774918017L, (long)var2_2);
                if (this.f != by_.Scheduled) return;
                v14 = new Object[2];
                v14[1] = var13_8;
                v14[0] = var6_4;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)3346661381825016756L, (long)var2_2);
                return;
            }
            case 3: {
                v15 = new Object[2];
                v15[1] = var13_8;
                v15[0] = var6_4;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v15, (long)3346661381825016756L, (long)var2_2);
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        long l10 = (l = r ^ l) ^ 0x4B4A1DBC4A4DL;
        CallSite callSite = StringDecryptor.a("r", (long)-5603155717883348206L, (long)l);
        int n10 = oZ.l.player.onGround();
        if (callSite != null) {
            block8: {
                try {
                    if (n10 != 0) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                StringDecryptor.a("\u00fd", (Object)this.a, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.h>", (Object)new Object[]{this.m}, (long)-5652948984629150082L, (long)l);
                this.f = by_.Idle;
                return;
            }
            n10 = n;
        }
        if (n10 < this.m) {
            return;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        this.c.b(objectArray2);
        this.n = true;
        this.f = by_.Idle;
        StringDecryptor.a("\u00fd", (Object)this.a, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.h>", (Object)new Object[]{n}, (long)-5652948984629150082L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void i(Object[] objectArray) {
        block26: {
            double d;
            CallSite callSite;
            int n;
            int n10;
            block22: {
                Object object;
                Object[] objectArray2;
                o0 o02;
                CallSite callSite2;
                long l;
                block25: {
                    int n11;
                    int n12;
                    block24: {
                        block23: {
                            oZ oZ2;
                            l = (Long)objectArray[0];
                            n12 = (Integer)objectArray[1];
                            long l10 = (l = r ^ l) ^ 0x1A89D5149FA2L;
                            int n13 = n12 - this.i;
                            n10 = n12 + this.j - 1;
                            int n14 = this.i + this.j - 1;
                            n = -1;
                            Object[] objectArray3 = new Object[5];
                            objectArray3[4] = n14;
                            objectArray3[3] = n10;
                            objectArray3[2] = -1;
                            objectArray3[1] = n12;
                            objectArray3[0] = l10;
                            CallSite callSite3 = callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)12256016421714118L, (long)l);
                            int n15 = n12;
                            callSite2 = StringDecryptor.a("r", (long)217002155666803245L, (long)l);
                            block12: while (n15 <= n12 + 0) {
                                oZ2 = this;
                                do {
                                    Object[] objectArray4 = new Object[5];
                                    objectArray4[4] = n14;
                                    objectArray4[3] = n10;
                                    objectArray4[2] = n15;
                                    objectArray4[1] = n12;
                                    objectArray4[0] = l10;
                                    CallSite callSite4 = StringDecryptor.a("\u00fd", (Object)oZ2, (Object)objectArray4, (long)12256016421714118L, (long)l);
                                    CallSite callSite5 = callSite2;
                                    if (l > 0L) {
                                        if (callSite5 != null) {
                                            try {
                                                double d9 = ((vq_)((Object)callSite4)).a - (((vq_)((Object)callSite)).a + 1.0E-4);
                                                d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
                                                if (l <= 0L || callSite2 == null) break block22;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            if (d > 0) {
                                                callSite = callSite4;
                                                n = n15;
                                            }
                                            ++n15;
                                        }
                                        callSite5 = callSite2;
                                    }
                                    if (callSite5 != null) continue block12;
                                    oZ2 = this;
                                } while (l < 0L);
                            }
                            o02 = oZ2.a;
                            objectArray2 = new Object[]{};
                            objectArray2[0] = n13;
                            objectArray2[1] = n10;
                            objectArray2[2] = n14;
                            objectArray2[3] = ((vq_)((Object)callSite3)).a;
                            objectArray2[4] = ((vq_)((Object)callSite3)).b;
                            n11 = n;
                            if (callSite2 == null) break block24;
                            try {
                                if (n11 >= 0) break block23;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.i>";
                            break block25;
                        }
                        n11 = n;
                    }
                    object = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.i>" + n11 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.i>" + (n - n12) + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.i>";
                }
                objectArray2[5] = object;
                objectArray2[0] = ((vq_)((Object)callSite)).a;
                objectArray2[0] = ((vq_)((Object)callSite)).b;
                StringDecryptor.a("\u00fd", (Object)o02, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.i>", (Object)objectArray2, (long)50618326322810689L, (long)l);
                if (callSite2 == null) break block26;
                d = n;
            }
            if (d < 0) {
                this.f = by_.Idle;
                return;
            }
            this.m = n;
            this.f = by_.Scheduled;
            this.o = n10;
            this.p = ((vq_)((Object)callSite)).b;
            this.q = n;
        }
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void j(Object[] objectArray) {
        int n;
        block23: {
            CallSite callSite;
            block24: {
                long l = (Long)objectArray[0];
                l = r ^ l;
                CallSite callSite2 = StringDecryptor.a("r", (long)8280045596997450695L, (long)l);
                oZ oZ2 = this;
                if (callSite2 != null) {
                    try {
                        if (oZ2.o < 0) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    oZ2 = this.e.getAndSet(null);
                }
                Vec3 vec3 = (Vec3)((Object)oZ2);
                n = oZ.l.player.tickCount;
                callSite = callSite2;
                if (l <= 0L) break block24;
                if (callSite != null) {
                    try {
                        if (vec3 == null) break block23;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    StringDecryptor.a("\u00fd", (Object)this.a, (Object)"<UNRESOLVED_ZKM_STRING:dev/boze/client/oZ.j>", (Object)new Object[]{n, this.o, this.q, vec3.y, this.p}, (long)8167707623878753963L, (long)l);
                    this.o = -1;
                }
                if (l <= 0L) break block23;
                callSite = callSite2;
            }
            if (callSite != null) return;
        }
        try {
            if (n <= this.o + 0) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        this.o = -1;
    }

    // removed duplicate method

    private static String a(byte[] byArray) {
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

