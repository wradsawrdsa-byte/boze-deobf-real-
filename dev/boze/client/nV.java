/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.fV;
import dev.boze.client.gT;
import dev.boze.client.j_;
import dev.boze.client.qX;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.wv;
import dev.boze.client.wy;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nV
extends Module
implements j_ {
    public static final nV x;
    private final BooleanOption y;
    public final BooleanOption z;
    public final BooleanOption A;
    public final rt_ B;
    public final qX C;
    public final DoubleOption D;
    public final DoubleOption E;
    public final IntOption F;
    private final List G;
    private static final long H;
    private static final Map K;

    public nV() {
        long l = H ^ 0x5E404694EAE2L;
        long l10 = l ^ 0x7266DC87DC0L;
        super("PopChams", "Shows chams where players popped", ModuleCategory.Render, l10);
        this.y = new BooleanOption("Unique", false, "Only render one pop per player");
        this.z = new BooleanOption("Match", false, "Match player bodies");
        this.A = new BooleanOption("HideOuterLayer", false, "Hide outer skin layer for players");
        this.B = new rt_("Color", qx_.t, "Color for pop chams");
        this.C = new qX();
        this.D = new DoubleOption("Fade", 1.0, 0.1, 10.0, 0.1, "Fade popped players");
        this.E = new DoubleOption("Rise", 0.0, 0.0, 10.0, 0.1, "Rise popped players");
        this.F = new IntOption("Range", 250, 10, 500, 10, "Range for pop chams");
        this.G = new ArrayList();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @Override
    public void l() {
        List list = this.G;
        synchronized (list) {
            this.G.clear();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        long l10 = H ^ 0x3FB8894C22F3L;
        long l = l10 ^ 0x1A59F5349D46L;
        Object object = fV2.c;
        int n = di_.c();
        if (!(object instanceof ClientboundEntityEventPacket)) return;
        ClientboundEntityEventPacket clientboundEntityEventPacket = (ClientboundEntityEventPacket)object;
        if (nV.l.level == null) {
            return;
        }
        if (clientboundEntityEventPacket.getEventId() != 35) {
            return;
        }
        object = StringDecryptor.a("\u00fd", (Object)clientboundEntityEventPacket, (Object)nV.l.level, (long)8160583767549619527L, (long)l10);
        if (!(object instanceof Player)) return;
        Player player = (Player)object;
        if (player == nV.l.player) {
            return;
        }
        List list = this.G;
        synchronized (list) {
            if (this.y.a().booleanValue()) {
                Object object4 = object;
                this.G.removeIf(arg_0 -> nV.lambda$onReceivePacket$0((Entity)object4, arg_0));
            }
            this.G.add(new wy(this, l, player));
            return;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        wv wv2 = (wv)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = H ^ l) ^ 0x4295510D9F8AL;
        List list = this.G;
        synchronized (list) {
            CallSite callSite = StringDecryptor.a("r", (long)8271079644138450580L, (long)l);
            boolean bl = this.y.a();
            if (callSite != false) return;
            if (bl) {
                wv wv3 = wv2;
                this.G.removeIf(wy2 -> wy2.c.equals(wv3.getUUID()));
            }
            bl = this.G.add(new wy(this, l10, wv2));
            return;
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(gT gT2) {
        long l = H ^ 0x653E006D8F7EL;
        List list = this.G;
        synchronized (list) {
            block8: {
                List list2;
                block9: {
                    int n = di_.b();
                    list2 = this.G;
                    if (n != 0) break block8;
                    if (!list2.isEmpty()) break block9;
                    return;
                }
                list2 = list;
            }
            // /* pseudo: MonitorExit[v0] (shouldn't be in output) */
            list = this.G;
            synchronized (list) {
                gT gT3 = gT2;
                this.G.removeIf(wy2 -> {
                    long l = H ^ 0x4D01BC16AF9L;
                    long l10 = l ^ 0x65863EBE7003L;
                    Object[] objectArray = new Object[3];
                    objectArray[2] = Float.valueOf(gT2.e);
                    objectArray[1] = gT2.d;
                    objectArray[0] = l10;
                    return (boolean)StringDecryptor.a("\u00fd", (Object)wy2, (Object)objectArray, (long)4051132191605230417L, (long)l);
                });
                return;
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Loose catch block
     */
    @Override
    public boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x4905FFD882D5L;
        List list = this.G;
        synchronized (list) {
            Object object;
            block21: {
                block18: {
                    CallSite callSite;
                    block20: {
                        block19: {
                            block17: {
                                callSite = StringDecryptor.a("r", (long)999302865601168965L, (long)l);
                                object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)1008126749063521376L, (long)l);
                                if (callSite == false) break block17;
                                {
                                    if (true) { // pseudo catch (MatchException matchException)
                                        throw matchException;
                                    }
                                }
                                if (object == false) break block18;
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l10;
                                object = this.C.a(objectArray2);
                            }
                            if (callSite == false) break block19;
                            {
                                if (true) { // pseudo catch (MatchException matchException)
                                    throw matchException;
                                }
                            }
                            if (object == false) break block18;
                            object = this.G.isEmpty();
                        }
                        if (callSite == false) break block20;
                        {
                            if (true) { // pseudo catch (MatchException matchException)
                                throw matchException;
                            }
                        }
                        if (object != false) break block18;
                        object = this.B.a((Object[])new Object[0]).b instanceof qs_;
                    }
                    if (callSite == false) break block21;
                    if (object == false) break block18;
                    object = true;
                    break block21;
                }
                object = false;
            }
            return (boolean)object;
        }
    }

    private static /* synthetic */ boolean lambda$onReceivePacket$0(Entity entity, wy wy2) {
        return wy2.c.equals(entity.getUUID());
    }

    static {
        H = 51271069816558L;
        K = new HashMap(13);
        x = new nV();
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

