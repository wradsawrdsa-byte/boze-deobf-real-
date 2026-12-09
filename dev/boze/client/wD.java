/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.we_;
import net.minecraft.core.BlockPos;

public class wD
extends BlockPos {
    public final boolean a;
    private static final long b = 132021469577877L;

    public wD(BlockPos blockPos) {
        this(blockPos, false);
    }

    public wD(BlockPos blockPos, boolean bl) {
        super(blockPos);
        this.a = bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean equals(Object object) {
        int n;
        int n10;
        block34: {
            wD wD2;
            String[] stringArray;
            block33: {
                block32: {
                    Object object2;
                    block30: {
                        block31: {
                            block28: {
                                block29: {
                                    long l = b ^ 0x39145FDDD3B7L;
                                    stringArray = we_.b();
                                    try {
                                        object2 = this;
                                        if (stringArray == null) break block28;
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
                                        if (object2 != object) break block29;
                                        return true;
                                    }
                                }
                                object2 = object;
                            }
                            try {
                                if (stringArray == null) break block30;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException3) {
                                    throw new RuntimeException(matchException3);
                                }
                            }
                            {
                                if (object2 instanceof wD) break block31;
                                return false;
                            }
                        }
                        object2 = object;
                    }
                    wD2 = (wD)object2;
                    try {
                        n10 = this.getX();
                        n = wD2.getX();
                        if (stringArray == null) break block32;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException4) {
                            throw new RuntimeException(matchException4);
                        }
                    }
                    {
                        if (n10 != n) return false;
                    }
                    n10 = this.getY();
                    n = wD2.getY();
                }
                try {
                    if (stringArray == null) break block33;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException5) {
                        throw new RuntimeException(matchException5);
                    }
                }
                {
                    if (n10 != n) return false;
                }
                n10 = this.getZ();
                n = wD2.getZ();
            }
            try {
                if (stringArray == null) break block34;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException6) {
                    try {
                        throw new RuntimeException(matchException6);
                    }
                    catch (MatchException matchException7) {
                        throw new RuntimeException(matchException7);
                    }
                }
            }
            {
                if (n10 != n) return false;
                n10 = this.a ? 1 : 0;
            }
            n = wD2.a ? 1 : 0;
        }
        if (n10 != n) return false;
        return true;
    }

    @Override
    public int hashCode() {
        int n;
        int n10;
        block2: {
            block3: {
                long l = b ^ 0x34F9191518AL;
                String[] stringArray = we_.b();
                try {
                    int n = super.hashCode() * 2;
                    n = this.a;
                    if (stringArray == null) break block2;
                    if (n == 0) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                n = 1;
                break block2;
            }
            n = 0;
        }
        return n10 + n;
    }
}

