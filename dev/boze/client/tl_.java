/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonObject;
import dev.boze.api.utility.input.Bind;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.j5;
import dev.boze.client.j8;
import dev.boze.client.j9;
import dev.boze.client.th_;
import dev.boze.client.tj_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tl_
implements j8,
j9,
j5,
MinecraftAccess {
    private boolean a;
    private int b;
    private static String c;
    private static final long d;
    private static final Map g;

    public tl_(boolean bl, int n) {
        Object[] objectArray = new Object[2];
        objectArray[1] = n;
        objectArray[0] = bl;
        this.b(objectArray);
    }

    public static tl_ a(Object[] objectArray) {
        return new tl_(true, -1);
    }

    public static tl_ b(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        return new tl_(true, n);
    }

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    public tl_ c(Object[] objectArray) {
        tl_ tl_2 = (tl_)objectArray[0];
        this.a = tl_2.a;
        this.b = tl_2.b;
        return this;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean d(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l10 = l = d ^ l;
        long l11 = l10 ^ 0x4A75E04AA04L;
        long l12 = l10 ^ 0x6CDF3A5B0B7AL;
        CallSite callSite = StringDecryptor.a("r", (long)5291298436120067502L, (long)l);
        if (tl_.l.gui.screen() != null) {
            return false;
        }
        int n = this.a;
        if (callSite != null) {
            block8: {
                try {
                    if (n == 0) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l11;
                objectArray2[0] = this.b;
                bl = th_.a(objectArray2);
                return bl;
            }
            n = this.b;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l12;
        objectArray3[0] = n;
        bl = th_.b(objectArray3);
        return bl;
    }

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public String toString() {
        String string;
        block11: {
            long l;
            block10: {
                int n;
                long l10 = d ^ 0x3BA126D4FB4CL;
                l = l10 ^ 0x24945BA39D60L;
                String string2 = tl_.b();
                try {
                    n = this.b;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (n != -1) break block10;
                return "None";
            }
            try {
                try {
                    if (this.a) {
                    }
                    break block11;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = this.b;
                objectArray[0] = l;
                string = tj_.a(objectArray);
                return string;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        string = tj_.b(new Object[]{this.b});
        return string;
    }

    @Override
    public CompoundTag e(Object[] objectArray) {
        boolean bl;
        String string;
        CompoundTag compoundTag;
        CompoundTag compoundTag2;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                CallSite callSite = StringDecryptor.a("r", (long)4483997798055430906L, (long)l);
                compoundTag2 = new CompoundTag();
                compoundTag2.putInt("key", this.b);
                CallSite callSite2 = callSite;
                compoundTag = compoundTag2;
                string = "mouse";
                bl = this.a;
                if (callSite2 == null) break block2;
                if (bl) break block3;
                bl = true;
                break block2;
            }
            bl = false;
        }
        compoundTag.putBoolean(string, bl);
        return compoundTag2;
    }

    @Override
    public tl_ a(CompoundTag compoundTag) {
        tl_ tl_2;
        boolean bl;
        block10: {
            block8: {
                boolean bl2;
                String string;
                CompoundTag compoundTag2;
                block9: {
                    block7: {
                        long l = d ^ 0x6BD0803695B2L;
                        this.b = compoundTag.getIntOr("key", this.b);
                        String string2 = tl_.b();
                        try {
                            tl_ tl_3 = this;
                            compoundTag2 = compoundTag;
                            string = "mouse";
                            if (this.a) break block7;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        bl2 = true;
                        break block9;
                    }
                    bl2 = false;
                }
                try {
                    if (compoundTag2.getBooleanOr(string, bl2)) break block8;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block10;
            }
            bl = false;
        }
        try {
            tl_3.a = bl;
            tl_2 = this;
            if (!Module.u()) {
                tl_.b("PZfuic");
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return tl_2;
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

    public static void b(String string) {
        c = string;
    }

    public static String b() {
        return c;
    }

    static {
        d = 42111612107844L;
        long l = d ^ 0x48F81E214A5L;
        g = new HashMap(13);
        tl_.b("wHkbac");
    }

    private static String a(byte[] byArray) {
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

