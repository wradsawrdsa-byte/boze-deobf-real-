/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dx_;
import dev.boze.client.gT;
import dev.boze.client.n4;
import dev.boze.client.u6;
import it.unimi.dsi.fastutil.ints.IntIterator;
import it.unimi.dsi.fastutil.ints.IntSet;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.core.Direction;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.phys.AABB;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pR {
    public final int a;
    public final int b;
    public volatile IntSet c;
    public volatile int d;
    public volatile boolean e;
    public int f;
    public boolean g;
    public final n4 h;
    private static final long i = 26771566486448L;
    private static final Map l = new HashMap(13);

    public pR(n4 n42, int n, int n10) {
        n4 n43 = n42;
        Objects.requireNonNull(n43);
        this.h = n43;
        this.f = 1;
        this.a = n;
        this.b = n10;
        this.g = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        Object var20_13 = null;
        Object var22_15 = null;
        long l = (Long)objectArray[0];
        gT gT2 = (gT)objectArray[1];
        long l10 = l = i ^ l;
        long l11 = l10 ^ 0x137FC9F52B7BL;
        long l12 = l10 ^ 0x4CE555D5D7B5L;
        long l13 = l10 ^ 0x3E972441AE66L;
        long l14 = l10 ^ 0x5A998634333AL;
        long l15 = l10 ^ 0x268618899B69L;
        long l16 = l10 ^ 0x476C8586294L;
        CallSite callSite = StringDecryptor.a("r", (long)9034574927444932346L, (long)l);
        if (this.c == null) {
            return;
        }
        IntIterator intIterator = this.c.iterator();
        while (intIterator.hasNext()) {
            int n = intIterator.nextInt();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = n;
            objectArray2[0] = l14;
            reference var20_13 = StringDecryptor.a("r", (Object)objectArray2, (long)9057049417350811817L, (long)l);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n;
            objectArray3[0] = l15;
            CallSite callSite2 = StringDecryptor.a("r", (Object)objectArray3, (long)9003663786475126893L, (long)l);
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l16;
            objectArray4[0] = n;
            reference var22_15 = StringDecryptor.a("r", (Object)objectArray4, (long)9108148060523125765L, (long)l);
            int n10 = 0;
            for (Direction direction : Direction.values()) {
                if (direction.getAxis() == Direction.Axis.Y) continue;
                Object[] objectArray5 = new Object[5];
                objectArray5[4] = (int)(var22_15 + direction.getStepZ());
                objectArray5[3] = (int)callSite2;
                objectArray5[2] = (int)(var20_13 + direction.getStepX());
                objectArray5[1] = this;
                objectArray5[0] = l12;
                try {
                    if (StringDecryptor.a("\u00fd", (Object)this.h, (Object)objectArray5, (long)8657697891627070302L, (long)l) == false) continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = l13;
                objectArray6[0] = direction;
                n10 |= u6.a(objectArray6);
            }
            AABB aABB = new AABB((double)(var20_13 += this.a * 16), (double)callSite2, (double)(var22_15 += this.b * 16), (double)(var20_13 + true), (double)callSite2 + n4.x.z.a(new Object[0]), (double)(var22_15 + true));
            Object[] objectArray7 = new Object[6];
            objectArray7[5] = n10;
            objectArray7[4] = dx_.Full;
            objectArray7[3] = n4.x.y.a(new Object[0]);
            objectArray7[2] = aABB;
            objectArray7[1] = l11;
            objectArray7[0] = gT2;
            n4.x.A.i(objectArray7);
        }
        return;
    }

    // removed duplicate method
}

