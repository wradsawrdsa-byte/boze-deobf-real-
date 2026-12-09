/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Option;
import dev.boze.client.du_;
import dev.boze.client.p_;
import dev.boze.client.sQ;
import dev.boze.client.sR;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rA
extends Option {
    private String n;
    private final String o;
    private final du_ p;
    private static final long s = 117894724915940L;
    private static final Map A = new HashMap(13);

    public rA(String string, String string2, String string3) {
        super(string, string3);
        this.n = string2;
        this.o = string2;
        this.p = du_.WORLD;
    }

    public rA(String string, String string2, String string3, du_ du_2) {
        super(string, string3);
        this.n = string2;
        this.o = string2;
        this.p = du_2;
    }

    @Override
    public String b(Object[] objectArray) {
        return this.n;
    }

    @Override
    public String c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.n = this.o;
        return this.n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public String a(String string) {
        block16: {
            du_ du_2;
            block17: {
                boolean bl;
                long l;
                block15: {
                    block14: {
                        long l10 = s ^ 0x52BA215565FBL;
                        l = l10 ^ 0x743EF30F7772L;
                        boolean bl2 = Option.h();
                        du_2 = p_.a(new Object[0]);
                        p_.a(new Object[]{this.p});
                        bl = bl2;
                        try {
                            if (!bl) break block14;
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
                            if (!string.equals("vanilla")) break block15;
                        }
                        p_.c(new Object[0]);
                        this.n = string;
                    }
                    if (bl) break block17;
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = l;
                objectArray[2] = ".ttf";
                objectArray[1] = string;
                objectArray[0] = sQ.a;
                File file = sR.a(objectArray);
                try {
                    if (!bl) break block16;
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
                this.n = string;
                p_.b(new Object[]{this.n});
            }
            p_.a(new Object[]{du_2});
        }
        return this.n;
    }

    @Override
    public CompoundTag a(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.putString("Value", this.n);
        return compoundTag;
    }

    public String d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.getString("Value").ifPresent(this::a);
        return this.n;
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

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

