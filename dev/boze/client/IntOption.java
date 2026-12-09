/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.Module;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class IntOption
extends Option {
    private int n;
    private final int o;
    public final int p;
    public final int q;
    public final int r;
    public final boolean s;
    private static final long u = 39758903330578L;
    private static final Map B;

    public IntOption(String string, int n, int n10, int n11, int n12, String string2) {
        super(string, string2);
        this.n = n;
        this.o = n;
        this.p = n10;
        this.q = n11;
        this.r = n12;
        this.s = false;
    }

    public IntOption(String string, int n, int n10, int n11, int n12, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = n;
        this.o = n;
        this.p = n10;
        this.q = n11;
        this.r = n12;
        this.s = false;
    }

    public IntOption(int n, short s, String string, int n10, char c, int n11, int n12, int n13, String string2, Option option) {
        long l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)c << 48 >>> 48) ^ u;
        long l10 = l ^ 0x1FCF3D794AA2L;
        super(string, string2, option, l10);
        this.n = n10;
        this.o = n10;
        this.p = n11;
        this.q = n12;
        this.r = n13;
        this.s = false;
    }

    public IntOption(String string, int n, int n10, int n11, int n12, String string2, BooleanSupplier booleanSupplier, Option option, long l) {
        long l10 = (l = u ^ l) ^ 0x3BEAC2894A09L;
        super(string, string2, l10, booleanSupplier, option);
        this.n = n;
        this.o = n;
        this.p = n10;
        this.q = n11;
        this.r = n12;
        this.s = false;
    }

    @Override
    public Integer a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public Integer b(Object[] objectArray) {
        this.n = this.o;
        return this.n;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Integer c(Object[] objectArray) {
        Integer n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        l = u ^ l;
        this.n = n;
        CallSite callSite = StringDecryptor.a("r", (long)-6985795037543160331L, (long)l);
        IntOption intOption = this;
        if (callSite != false) {
            block6: {
                try {
                    if (intOption.h == null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.h.accept(this.n);
            }
            intOption = this;
        }
        return intOption.n;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l10 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = IntegerArgumentType.integer();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/IntOption.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)IntOption.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)IntOption.a(objectArray3)).executes(commandContext -> {
            long l = u ^ 0x32C1391A0316L;
            long l10 = l ^ 0x34A5D97298FFL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = commandContext.getArgument("value", Integer.class);
            this.c(objectArray);
            return 1;
        })));
        return true;
    }

    // removed duplicate method

    public Integer d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        this.n = compoundTag.getIntOr("Value", this.n);
        return this.n;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    static {
        long l = u ^ 0x12C273C6D386L;
        B = new HashMap(13);
        IntOption.b((Module[])new Module[2]);
    }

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

