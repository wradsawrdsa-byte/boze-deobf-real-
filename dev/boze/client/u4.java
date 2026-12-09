/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.mixin.ClientChunkManagerAccessor;
import dev.boze.client.mixin.ClientChunkMapAccessor;
import java.lang.invoke.CallSite;
import java.util.Iterator;
import net.minecraft.world.level.chunk.ChunkAccess;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class u4
implements Iterator,
MinecraftAccess {
    private final ClientChunkMapAccessor a;
    private final boolean b;
    private int c;
    private ChunkAccess d;
    private static final long e = 136452582494760L;

    public u4(boolean bl, long l) {
        long l10 = (l = e ^ l) ^ 0x7E004AD602ADL;
        this.a = (ClientChunkMapAccessor)((Object)((ClientChunkManagerAccessor)((Object)u4.l.level.getChunkSource())).getChunks());
        this.c = 0;
        this.b = bl;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ChunkAccess a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = e ^ l) ^ 0x29E62D6CE4ADL;
        ChunkAccess chunkAccess = this.d;
        CallSite callSite = StringDecryptor.a("r", (long)-6736591080216946833L, (long)l);
        this.d = null;
        while (this.c < this.a.getChunks().length()) {
            this.d = (ChunkAccess)this.a.getChunks().get(this.c++);
            u4 u42 = this;
            if (callSite != null) {
                if (u42.d == null) continue;
                u42 = this;
            }
            boolean bl = u42.b;
            if (callSite != null) {
                try {
                    if (!bl) break;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = this.d;
                bl = this.a(objectArray2);
            }
            if (!bl) continue;
        }
        return chunkAccess;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @Override
    public boolean hasNext() {
        boolean bl;
        long l = e ^ 0x6EDFBE054A27L;
        try {
            bl = this.d != null;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    public ChunkAccess b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = e ^ l) ^ 0x4E5C4AE2DD0AL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        return this.a(objectArray2);
    }

    // removed duplicate method

    public Object next() {
        long l = e ^ 0x7A7ADC9F3166L;
        long l10 = l ^ 0x4A40C5711A61L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        return this.b(objectArray);
    }
}

