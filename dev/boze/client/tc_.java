/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.dH;
import dev.boze.client.dN;
import dev.boze.client.tB;
import dev.boze.client.tb_;
import dev.boze.client.tm_;
import dev.boze.client.tr_;
import dev.boze.client.uf_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class tc_
implements MinecraftAccess {
    private final Timer a = new Timer();
    private int b = -1000;
    private int c = 0;
    private static final long d = 128250003208395L;
    private static final Map g = new HashMap(13);

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block10: {
            long l = (Long)objectArray[0];
            l = d ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)3585527109065593957L, (long)l);
            if (tc_.l.player != null) {
                block9: {
                    tc_ tc_2;
                    try {
                        tc_2 = this;
                        if (callSite == null) break block9;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (tc_2.b <= tc_.l.player.tickCount) break block10;
                    tc_2 = this;
                }
                tc_2.b = -1000;
            }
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
    private boolean b(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        int n11 = (Integer)objectArray[2];
        int n12 = (Integer)objectArray[3];
        long l = ((long)n << 32 | (long)n10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ d;
        CallSite callSite = StringDecryptor.a("r", (long)-819347210553290490L, (long)l);
        int n13 = tc_.l.player.tickCount - this.b;
        if (callSite == null) return n13 != 0;
        if (n13 < this.c - n12) return 0 != 0;
        return 1 != 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = d ^ l) ^ 0x25E94F7A4A0BL;
        int n10 = (int)(l10 >>> 32);
        int n11 = (int)(l10 << 32 >>> 48);
        int n12 = (int)(l10 << 48 >>> 48);
        CallSite callSite = StringDecryptor.a("r", (long)-8763642859051293754L, (long)l);
        int n13 = n;
        if (callSite != null) {
            try {
                if (n13 <= 0) return 0 != 0;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = n;
            objectArray2[2] = (int)((char)n12);
            objectArray2[1] = n11;
            objectArray2[0] = n10;
            n13 = this.b(objectArray2) ? 1 : 0;
        }
        if (callSite == null) return n13 != 0;
        if (n13 == 0) return 0 != 0;
        return 1 != 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method
}

