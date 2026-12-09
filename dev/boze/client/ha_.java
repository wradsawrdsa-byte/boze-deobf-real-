/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.f4;
import dev.boze.client.g__;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.kd_;
import dev.boze.client.r1;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.function.Supplier;
import net.minecraft.client.gui.screens.Screen;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class ha_
implements MinecraftAccess {
    private final Supplier a;
    private final Supplier b;
    private hc_ c;
    private static final long d = 101434031890478L;

    public ha_(Supplier supplier, Supplier supplier2) {
        this.a = supplier;
        this.b = supplier2;
    }

    public void a(Object[] objectArray) {
        hc_ hc_2 = (hc_)objectArray[0];
        this.c = hc_2;
    }

    public void b(Object[] objectArray) {
        this.c = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        hc_ hc_2;
        long l;
        long l10;
        hb_ hb_2;
        block11: {
            long l11 = (Long)objectArray[0];
            hb_2 = (hb_)objectArray[1];
            long l12 = l11 = d ^ l11;
            l10 = l12 ^ 0x203D55ABA393L;
            l = l12 ^ 0x7957BE5006BBL;
            CallSite callSite = StringDecryptor.a("r", (long)1253285180839218559L, (long)l11);
            if (this.b.get() == g__.Mouse) return;
            try {
                if (hb_2.a(new Object[0])) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            hc_2 = this.c;
            if (callSite != null) break block11;
            if (hc_2 == null) {
                return;
            }
            hc_2 = kd_.x.O;
        }
        hc_ hc_3 = hc_2 == null ? new hc_(ha_.l.player) : kd_.x.O;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = this.c;
        objectArray2[0] = hc_3;
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l10;
        hb_2.a(new Object[]{this.a(objectArray2).b(objectArray3)});
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        f4 f42;
        block23: {
            hc_ hc_2;
            CallSite callSite;
            block22: {
                f42 = (f4)objectArray[0];
                long l12 = (Long)objectArray[1];
                long l13 = l12 = d ^ l12;
                long l14 = l13 ^ 0x473A476FD39AL;
                l11 = l13 ^ 0x3AA37AC6A8D9L;
                l10 = l13 ^ 0x4A32DF201A45L;
                l = l13 ^ 0x63C9913D0DF1L;
                callSite = StringDecryptor.a("r", (long)1886597737223538229L, (long)l12);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l14;
                boolean bl = r1.a(objectArray2);
                if (callSite == null) {
                    try {
                        if (!bl) return;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = f42.a(new Object[0]);
                }
                if (bl) return;
                try {
                    hc_2 = this.c;
                    if (callSite != null) break block22;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (hc_2 == null) {
                    return;
                }
                hc_2 = this.b.get();
            }
            if (hc_2 == g__.Normal) {
                return;
            }
            Screen screen = ha_.l.gui.screen();
            if (callSite == null) {
                try {
                    if (screen == null) break block23;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                screen = ha_.l.gui.screen();
            }
            if (!(screen instanceof wo)) {
                return;
            }
        }
        hc_ hc_3 = new hc_(ha_.l.player);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l;
        objectArray3[1] = this.c;
        objectArray3[0] = hc_3;
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l11;
        hc_ hc_4 = this.a(objectArray3).b(objectArray4);
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = hc_4.h(new Object[]{hc_3});
        objectArray5[0] = l10;
        Pair[] pairArray = hc_.a(objectArray5);
        Pair pair = pairArray[0];
        f42.d += ((Double)pair.getFirst()).doubleValue();
        f42.e += ((Double)pair.getSecond()).doubleValue();
        f42.b(new Object[]{true});
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method
}

