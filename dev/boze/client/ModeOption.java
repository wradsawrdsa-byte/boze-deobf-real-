/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.ChatUtility;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.lc_;
import dev.boze.client.rh_;
import dev.boze.client.sV;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ModeOption
extends Option {
    public Enum n;
    private final Enum o;
    private static final long q = 42386548574487L;
    private static final Map t;

    public ModeOption(String string, Enum enum_, String string2) {
        super(string, string2);
        this.n = enum_;
        this.o = enum_;
    }

    public ModeOption(String string, Enum enum_, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = enum_;
        this.o = enum_;
    }

    public ModeOption(String string, Enum enum_, String string2, long l, Option option) {
        long l10 = (l = q ^ l) ^ 0x4E93ED95085L;
        super(string, string2, option, l10);
        this.n = enum_;
        this.o = enum_;
    }

    public ModeOption(long l, String string, Enum enum_, String string2, BooleanSupplier booleanSupplier, Option option) {
        long l10 = (l = q ^ l) ^ 0x42C6753BEE43L;
        super(string, string2, l10, booleanSupplier, option);
        this.n = enum_;
        this.o = enum_;
    }

    public Enum a() {
        return this.n;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Enum b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = q ^ l;
        long l11 = l10 ^ 0x8F680C9C6CEL;
        long l12 = l10 ^ 0x155B92B7ACDEL;
        CallSite callSite = StringDecryptor.a("r", (long)-7226020387356630720L, (long)l);
        ModeOption modeOption = this;
        if (callSite != false) {
            block6: {
                try {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    if (!modeOption.i(objectArray2)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = this.o;
                return this.a(objectArray3);
            }
            modeOption = this;
        }
        modeOption.n = this.o;
        return modeOption.n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public Enum a(Object[] objectArray) {
        Enum enum_;
        block10: {
            enum_ = (Enum)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = l = q ^ l;
            long l11 = l10 ^ 0x3B21F155A307L;
            long l12 = l10 ^ 0x734698EE2D6BL;
            if (enum_ == null) {
                return this.n;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            if (!this.i(objectArray2)) break block10;
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = true;
            objectArray3[1] = enum_;
            objectArray3[0] = l12;
            if (sV.a(objectArray3)) break block10;
            return this.n;
        }
        this.n = enum_;
        if (this.h == null) return this.n;
        this.h.accept(this.n);
        return this.n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = q ^ l;
        if (lc_.x == null) return false;
        if (this != StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)new Object[0], (long)-7713168261679136379L, (long)l)) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(String string) {
        Enum enum_;
        long l;
        long l10 = l = q ^ 0x3E9CFA813A02L;
        long l11 = l10 ^ 0x2D6E2E404462L;
        long l12 = l10 ^ 0x77FDB518C097L;
        Object[] objectArray = new Object[2];
        objectArray[1] = string;
        objectArray[0] = l11;
        Enum enum_2 = this.c(objectArray);
        boolean bl = Option.h();
        try {
            enum_ = enum_2;
            if (!bl) return;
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
            if (enum_ == null) return;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l12;
        objectArray2[0] = enum_2;
        enum_ = this.a(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public Enum c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        l = q ^ l;
        Enum[] enumArray = (Enum[])this.n.getClass().getEnumConstants();
        CallSite callSite = StringDecryptor.a("r", (long)8683396967312047452L, (long)l);
        int n = enumArray.length;
        int n10 = 0;
        while (n10 < n) {
            block6: {
                block7: {
                    Enum enum_ = enumArray[n10];
                    if (callSite != false) break block6;
                    if (!enum_.name().equalsIgnoreCase(string)) break block7;
                    return enum_;
                }
                ++n10;
            }
            if (callSite == false) continue;
        }
        return null;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l10 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = new rh_(this);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ModeOption.g>";
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = new rh_(this);
        objectArray4[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ModeOption.g>";
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = new rh_(this);
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/ModeOption.g>";
        literalArgumentBuilder.then(((LiteralArgumentBuilder)((ArgumentBuilder)ModeOption.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)ModeOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ModeOption.g>"})).then(((ArgumentBuilder)ModeOption.a(objectArray3)).then(((ArgumentBuilder)ModeOption.a(objectArray4)).executes(commandContext -> {
            long l;
            block7: {
                Enum enum_;
                Enum enum_2;
                long l10;
                block8: {
                    long l11;
                    long l12 = l11 = q ^ 0x4833CC25119L;
                    l10 = l12 ^ 0x4DE2735BAB8CL;
                    l = l12 ^ 0x19AE84187CCCL;
                    enum_2 = commandContext.getArgument("mode1", Enum.class);
                    boolean bl = Option.g();
                    Enum enum_3 = commandContext.getArgument("mode2", Enum.class);
                    try {
                        enum_ = this.n;
                        if (bl) break block7;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException2) {
                            try {
                                throw new RuntimeException(matchException2);
                            }
                            catch (MatchException matchException3) {
                                throw new RuntimeException(matchException3);
                            }
                        }
                    }
                    {
                        if (enum_ != enum_2) break block8;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l10;
                    objectArray[0] = enum_3;
                    this.a(objectArray);
                    break block7;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = enum_2;
                enum_ = this.a(objectArray);
            }
            Object[] objectArray = new Object[4];
            objectArray[3] = new Object[0];
            objectArray[2] = "Switched " + this.a + " to (highlight)" + this.n.name().toLowerCase(Locale.ROOT);
            objectArray[1] = "Set";
            objectArray[0] = l;
            ChatUtility.d(objectArray);
            return 1;
        }))))).then(((ArgumentBuilder)ModeOption.a(objectArray5)).executes(commandContext -> {
            long l = q ^ 0x56C49235B57CL;
            long l10 = l ^ 0x1FA5DDAC4FE9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = commandContext.getArgument("value", Enum.class);
            this.a(objectArray);
            return 1;
        })));
        return true;
    }

    // removed duplicate method

    public Enum d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        ((Long)objectArray[1]).longValue();
        compoundTag.getString("Value").ifPresent(this::a);
        return this.n;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    static {
        long l = q ^ 0x17B883CA1AB3L;
        t = new HashMap(13);
        ModeOption.b((String[])new String[5]);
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

