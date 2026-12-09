/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.sS;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rP
extends Option {
    public boolean n = true;
    private static final long o = 133684799500780L;
    private static final Map r = new HashMap(13);

    public rP(String string, String string2) {
        super(string, string2);
    }

    public rP(String string, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
    }

    @Override
    public Boolean a(Object[] objectArray) {
        return false;
    }

    @Override
    public Boolean b(Object[] objectArray) {
        return false;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        l = o ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-5676235319882058524L, (long)l);
        boolean bl2 = sS.a;
        if (callSite == false) {
            block6: {
                try {
                    if (bl2) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                compoundTag.getBoolean("Value").ifPresent(bl -> {
                    this.n = bl;
                });
            }
            bl2 = false;
        }
        return bl2;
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

