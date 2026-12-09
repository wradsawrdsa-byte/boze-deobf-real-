/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.aT;
import dev.boze.client.oE;
import java.lang.invoke.CallSite;
import java.util.Objects;
import java.util.function.Function;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.Vec3;

public class oG {
    public final BlockPos a;
    public final Direction b;
    public final Vec3 c;
    public final aT d;
    public final Function e;
    private static final long f = 3148281002321L;

    public oG(BlockPos blockPos2, Direction direction, int n, aT aT2, int n10, int n11) {
        long l = ((long)n << 32 | (long)n10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ f;
        long l10 = l ^ 0x4B11B988486AL;
        this(blockPos2, l10, direction, aT2, blockPos -> true);
    }

    public oG(BlockPos blockPos, long l, Direction direction, aT aT2, Function function) {
        l = f ^ l;
        this.a = blockPos;
        this.b = direction;
        this.c = new Vec3((double)blockPos.getX() + 0.5 + (double)direction.step().x * 0.5, (double)blockPos.getY() + 0.5 + (double)direction.step().y * 0.5, (double)blockPos.getZ() + 0.5 + (double)direction.step().z * 0.5);
        this.d = aT2;
        CallSite callSite = StringDecryptor.a("r", (long)-5762678060516873376L, (long)l);
        this.e = function;
        if (StringDecryptor.a("r", (long)-5640754358950467024L, (long)l) != false) {
            StringDecryptor.a("r", (Object)new String[2], (long)-5723024751366997194L, (long)l);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean equals(Object object) {
        Object object2;
        block15: {
            block16: {
                Object object3;
                String[] stringArray;
                block13: {
                    block14: {
                        long l = f ^ 0x51BAE84558E1L;
                        stringArray = oE.b();
                        try {
                            object3 = this;
                            if (stringArray == null) break block13;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException2) {
                                throw new RuntimeException(matchException2);
                            }
                        }
                        {
                            if (object3 != object) break block14;
                            return true;
                        }
                    }
                    object3 = object;
                }
                try {
                    if (object3 == null) return false;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw new RuntimeException(matchException3);
                        }
                        catch (MatchException matchException4) {
                            throw new RuntimeException(matchException4);
                        }
                    }
                }
                {
                    object2 = this.getClass();
                    if (stringArray == null) break block15;
                    if (object2 == object.getClass()) break block16;
                    return false;
                }
            }
            object2 = object;
        }
        oG oG2 = (oG)object2;
        return Objects.equals(this.a, oG2.a);
    }

    public int hashCode() {
        return Objects.hash(this.a);
    }
}

