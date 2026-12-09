/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.b8;
import dev.boze.client.cc_;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gr_;
import dev.boze.client.r1;
import dev.boze.client.vN;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.common.ServerboundKeepAlivePacket;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mO
extends Module {
    public static final mO x;
    private final ModeOption y;
    private final IntOption z;
    private final ConcurrentHashMap A;
    private final ConcurrentLinkedQueue B;
    private final ConcurrentLinkedQueue C;
    private final AtomicBoolean D;
    private final AtomicBoolean E;
    private static final long F;
    private static final Map I;

    public mO() {
        long l = F ^ 0x6B95CC023F50L;
        long l10 = l ^ 0x37080F6C9CD9L;
        super("PingSpoof", "Spoof your server ping (latency)", ModuleCategory.Misc, l10);
        this.y = new ModeOption("Mode", cc_.Ping, "Mode for PingSpoof\n - Ping: Only delay KeepAlive C2S packets\n - Full: Continuously delay all S2C and C2S packets by Delay ms\n");
        this.z = new IntOption("Delay", 200, 1, 2000, 1, "Delay in ms");
        this.A = new ConcurrentHashMap();
        this.B = new ConcurrentLinkedQueue();
        this.C = new ConcurrentLinkedQueue();
        this.D = new AtomicBoolean(false);
        this.E = new AtomicBoolean(false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CallSite callSite = StringDecryptor.a("r", (long)-4902002927470577193L, (long)l);
        mO mO2 = this;
        if (callSite == null) return mO2.B.size() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mO.b>" + this.C.size() + "\u2193";
        try {
            if (mO2.y.a() != cc_.Full) return "";
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        mO2 = this;
        return mO2.B.size() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mO.b>" + this.C.size() + "\u2193";
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = F ^ l) ^ 0x767B62FC5613L;
        CallSite callSite = StringDecryptor.a("r", (long)-7117140217256943851L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        int n = r1.a(objectArray2);
        if (callSite != null) {
            try {
                if (n == 0) return 0 != 0;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n = mO.l.gui.screen() instanceof LevelLoadingScreen;
        }
        if (callSite != null) {
            try {
                if (n != 0) return 0 != 0;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n = mO.l.player.isAlive();
        }
        if (callSite != null) {
            try {
                if (n == 0) return 0 != 0;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n = mO.l.player.tickCount;
        }
        if (callSite == null) return n != 0;
        try {
            if (n <= 20) return 0 != 0;
            return 1 != 0;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
    }

    @Override
    public void l() {
        long l = F ^ 0x5FDBB4A563C5L;
        long l10 = l ^ 0x79C02D7AA2DAL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.a(objectArray);
        this.A.clear();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @EventHandler
    public void a(RotationEvent rotationEvent) {
        long l11 = F ^ 0x7D3E1541F903L;
        try {
            if (this.y.a() != cc_.Ping) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        this.A.forEach((l, l10) -> {
            block4: {
                long l11 = F ^ 0x70881ACB3ED3L;
                String string = b8.b();
                try {
                    try {
                        if (System.currentTimeMillis() - l10 < (long)this.z.a(new Object[0]).intValue()) break block4;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    mO.l.player.connection.send(new ServerboundKeepAlivePacket((long)l));
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                this.A.remove(l);
            }
        });
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @EventHandler
    public void a(gr_ gr_2) {
        vN vN2;
        boolean bl;
        long l;
        long l10;
        block16: {
            long l11;
            long l12 = l11 = F ^ 0x5C6F282579BEL;
            l10 = l12 ^ 0x7A74B1FAB8A1L;
            long l13 = l12 ^ 0x2B78B97ED7E3L;
            l = l12 ^ 0x76594A57E3B5L;
            String string = b8.b();
            try {
                if (this.y.a() != cc_.Full) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l13;
                if (r1.a(objectArray)) break block16;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return;
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            bl = this.a(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (!bl) {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.a(objectArray);
            return;
        }
        long l14 = System.currentTimeMillis();
        long l15 = this.z.a(new Object[0]).intValue();
        while ((vN2 = (vN)this.B.peek()) != null) {
            try {
                if (l14 - vN2.bq() < l15) {
                    break;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            this.B.poll();
            this.D.set(true);
            try {
                mO.l.player.connection.send(vN2.bp());
            }
            finally {
                this.D.set(false);
            }
        }
        while ((vN2 = (vN)this.C.peek()) != null) {
            if (l14 - vN2.bq() < l15) break;
            this.C.poll();
            Packet packet = vN2.bp();
            packet.handle(mO.l.player.connection);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fW var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        Object var8_7 = null;
        Object var9_6 = null;
        block27: {
            var2_2 = mO.F ^ 18502417525780L;
            var4_3 = var2_2 ^ 64757578380831L;
            var6_4 = b8.b();
            try {
                v0 = this.D.get();
            }
            catch (MatchException v1) {
                try {
                    throw new RuntimeException(v1);
                }
                catch (MatchException v2) {
                    try {
                        throw new RuntimeException(v2);
                    }
                    catch (MatchException v3) {
                        throw new RuntimeException(v3);
                    }
                }
            }
            {
                if (v0 != false) return;
                v4 = this.E.get();
            }
            if (v4) {
                return;
            }
            var7_5 = (cc_)this.y.a();
            try {
                if (var7_5 != cc_.Ping) break block27;
            }
            catch (MatchException v5) {
                throw new RuntimeException(v5);
            }
            var9_6 = var1_1.c;
            try {
                v6 = var9_6;
            }
            catch (MatchException v7) {
                try {
                    throw new RuntimeException(v7);
                }
                catch (MatchException v8) {
                    throw new RuntimeException(v8);
                }
            }
            {
                if (v6 instanceof ServerboundKeepAlivePacket == false) return;
            }
            var8_7 = (ServerboundKeepAlivePacket)var9_6;
            try {
                v9 = this.A;
                v10 = var8_7.getId();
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
                if (v9.containsKey(v10) != false) return;
            }
            this.A.put(var8_7.getId(), System.currentTimeMillis());
            var1_1.a(new Object[0]);
            return;
        }
        try {
            if (var7_5 != cc_.Full) return;
        }
        catch (MatchException v13) {
            try {
                throw new RuntimeException(v13);
            }
            catch (MatchException v14) {
                throw new RuntimeException(v14);
            }
        }
        {
            v15 = new Object[1];
            v15[0] = var4_3;
            // pseudo: if (this.a((Object[])v15)) goto lbl65
        }
lbl64:
        // 1 sources

        return;
lbl65:
        // 1 sources

        var1_1.a(new Object[0]);
        this.B.add(new vN(var1_1.c, System.currentTimeMillis()));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(fV fV2) {
        block13: {
            long l;
            block12: {
                block11: {
                    mO mO2;
                    long l10 = F ^ 0x79FEADF314CFL;
                    l = l10 ^ 0x53C8CF818EC4L;
                    String string = b8.b();
                    try {
                        mO2 = this;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            throw new RuntimeException(matchException2);
                        }
                    }
                    if (!mO2.E.get()) break block11;
                    return;
                }
                try {
                    try {
                        if (this.y.a() == cc_.Full) break block12;
                        return;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                if (this.a(objectArray)) break block13;
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        fV2.a(new Object[0]);
        this.C.add(new vN(fV2.c, System.currentTimeMillis()));
    }

    static {
        F = 47667993731653L;
        I = new HashMap(13);
        x = new mO();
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

