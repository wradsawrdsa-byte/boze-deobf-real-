/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Option;
import dev.boze.client.qp_;
import dev.boze.client.rA;
import dev.boze.client.sQ;
import dev.boze.client.sR;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rB
extends rA {
    private String q;
    private final String r;
    private static final long t = 61963870218191L;
    private static final Map D = new HashMap(13);

    public rB(String string, String string2, String string3) {
        super(string, string2, string3);
        this.q = string2;
        this.r = string2;
    }

    @Override
    public String b(Object[] objectArray) {
        return this.q;
    }

    @Override
    public String c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x5CFAEAB96D38L;
        this.q = this.r;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = this.q;
        qp_.a(objectArray2);
        return this.q;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String a(String string) {
        block16: {
            long l;
            block17: {
                boolean bl;
                long l10;
                block15: {
                    block14: {
                        long l11;
                        long l12 = l11 = t ^ 0x1D8B61F50D0L;
                        l = l12 ^ 0x245C1DAF89DL;
                        l10 = l12 ^ 0x743EF30F7772L;
                        bl = Option.g();
                        try {
                            if (bl) break block14;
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
                            if (!"vanilla".equals(string)) break block15;
                        }
                        this.q = string;
                    }
                    if (!bl) break block17;
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = l10;
                objectArray[2] = ".ttf";
                objectArray[1] = string;
                objectArray[0] = sQ.a;
                File file = sR.a(objectArray);
                try {
                    if (bl) break block16;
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
                    if (file == null || !file.exists()) break block17;
                }
                this.q = string;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = this.q;
            qp_.a(objectArray);
        }
        return this.q;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putString("Value", this.q);
        return compoundTag;
    }

    @Override
    public String d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.getString("Value").ifPresent(this::a);
        return this.q;
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

    private static String c(byte[] byArray) {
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

