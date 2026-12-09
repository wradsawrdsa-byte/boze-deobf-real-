/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.mixin.ChunkAccessor;
import dev.boze.client.u4;
import dev.boze.client.va_;
import java.lang.invoke.CallSite;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.world.level.block.entity.BlockEntity;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class u3
implements Iterator {
    private final Iterator a;
    private Iterator b;
    private static final long c = 15551281653978L;

    public u3() {
        long l;
        long l10 = l = c ^ 0x2E17CD24676BL;
        long l11 = l10 ^ 0x5C4F53D5A939L;
        long l12 = l10 ^ 0x78A6EB2EB209L;
        this.a = new u4(false, l11);
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        this.a(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = c ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-3186992899557824984L, (long)l);
        do {
            if (!this.a.hasNext()) {
                return;
            }
            Map map = ((ChunkAccessor)this.a.next()).getBlockEntities();
            if (callSite != null) {
                try {
                    if (map.size() <= 0) continue;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.b = map.values().iterator();
            }
            if (callSite != null) return;
        } while (callSite != null);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public boolean hasNext() {
        boolean bl;
        long l;
        block12: {
            Iterator iterator;
            Module[] moduleArray;
            block10: {
                block11: {
                    long l10 = c ^ 0x685958E0B9A0L;
                    l = l10 ^ 0x3EE87EEA6CC2L;
                    moduleArray = va_.b();
                    try {
                        iterator = this.b;
                        if (moduleArray == null) break block10;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            throw new RuntimeException(matchException2);
                        }
                    }
                    if (iterator != null) break block11;
                    return false;
                }
                iterator = this.b;
            }
            try {
                bl = iterator.hasNext();
                if (moduleArray == null) return bl;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
            if (!bl) break block12;
            return true;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        this.a(objectArray);
        bl = this.b.hasNext();
        return bl;
    }

    // removed duplicate method

    public Object next() {
        return this.a(new Object[0]);
    }
}

