/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonObject;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.builder.RequiredArgumentBuilder;
import dev.boze.client.StringDecryptor;
import dev.boze.client.g2;
import dev.boze.client.j8;
import dev.boze.client.ka_;
import dev.boze.client.rY;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class Option
implements j8,
ka_ {
    public final String a;
    public final String b;
    public boolean c = false;
    private boolean d;
    public rY e = null;
    private BooleanSupplier f = () -> true;
    public Option g;
    public Consumer h = null;
    private final ArrayList i = new ArrayList();
    private boolean j = false;
    private boolean k = false;
    private g2 l = null;
    private static final long v = 85046122845375L;
    private static final Map y;

    public Option(String string, String string2) {
        this.a = string;
        this.b = string2;
        this.g = null;
    }

    public Option(String string, String string2, BooleanSupplier booleanSupplier) {
        this.a = string;
        this.b = string2;
        this.f = booleanSupplier;
        this.g = null;
    }

    public Option(String string, String string2, Option option, long l) {
        this.a = string;
        this.b = string2;
        this.g = option;
        if (option != null) {
            option.a(new Object[]{this});
        }
    }

    public Option(String string, String string2, long l, BooleanSupplier booleanSupplier, Option option) {
        this.a = string;
        this.b = string2;
        this.f = booleanSupplier;
        this.g = option;
        if (option != null) {
            option.a(new Object[]{this});
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = v ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-3615612522874009585L, (long)l);
        boolean bl = this.i.isEmpty();
        if (callSite != false) return bl;
        try {
            if (!bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = this.j;
        if (bl2) return true;
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean b(Object[] objectArray) {
        block10: {
            long l = (Long)objectArray[0];
            l = v ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)3948410781780669206L, (long)l);
            Option option = this;
            if (!option.j) break block10;
            return true;
        }
        for (Option option : this.i) {
            boolean bl = option.e(new Object[0]);
            if (!bl) continue;
            return true;
        }
        return false;
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public boolean c(Object[] objectArray) {
        return this.d;
    }

    // removed duplicate method

    public void d(Object[] objectArray) {
        BooleanSupplier booleanSupplier = (BooleanSupplier)objectArray[0];
        this.f = booleanSupplier;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public boolean e(Object[] objectArray) {
        return this.f.getAsBoolean();
    }

    // removed duplicate method

    public boolean f(Object[] objectArray) {
        return this.k;
    }

    // removed duplicate method

    public abstract Object a(Object[] var1);

    public abstract Object b(Object[] var1);

    public abstract CompoundTag a(Object[] var1);

    public abstract Object c(Object[] var1);

    public boolean g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        return false;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    @Override
    public Object a(CompoundTag compoundTag) {
        long l = v ^ 0xB598C54D386L;
        long l10 = l ^ 0x1EF54D5C27F7L;
        this.d = compoundTag.getBooleanOr("Expanded", this.d);
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = compoundTag;
        return this.c(objectArray);
    }

    // removed duplicate method

    // removed duplicate method

    static {
        long l = v ^ 0x71104597CEE6L;
        y = new HashMap(13);
        Option.d((boolean)false);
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

