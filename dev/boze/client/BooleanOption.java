/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.BoolArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.ChatUtility;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.lc_;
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
public class BooleanOption
extends Option {
    private boolean n;
    private final boolean o;
    private static final long r = 20376783806790L;
    private static final Map u;

    public BooleanOption(String string, boolean bl, String string2) {
        super(string, string2);
        this.n = bl;
        this.o = bl;
    }

    public BooleanOption(String string, boolean bl, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = bl;
        this.o = bl;
    }

    public BooleanOption(String string, boolean bl, long l, String string2, Option option) {
        long l10 = (l = r ^ l) ^ 0x4019860E36EBL;
        super(string, string2, option, l10);
        this.n = bl;
        this.o = bl;
    }

    public BooleanOption(String string, boolean bl, String string2, long l, BooleanSupplier booleanSupplier, Option option) {
        long l10 = (l = r ^ l) ^ 0x26ACC8B5B74BL;
        super(string, string2, l10, booleanSupplier, option);
        this.n = bl;
        this.o = bl;
    }

    public Boolean a() {
        return this.n;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Boolean b(Object[] objectArray) {
        boolean bl;
        block12: {
            long l = (Long)objectArray[0];
            long l10 = l = r ^ l;
            long l11 = l10 ^ 0x74E284C1114BL;
            long l12 = l10 ^ 0x1E32438C0591L;
            CallSite callSite = StringDecryptor.a("r", (long)-481564671386729559L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            bl = this.i(objectArray2);
            if (callSite == false) return bl;
            try {
                if (!bl) break block12;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l11;
            objectArray3[0] = true;
            boolean bl2 = sV.b(objectArray3);
            if (!bl2) {
                return this.n;
            }
        }
        bl = this.n = this.o;
        return bl;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean i(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = r ^ l;
        if (lc_.x == null) return false;
        if (this != StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)new Object[0], (long)2019388080370347151L, (long)l)) return false;
        return true;
    }

    @Override
    public Boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Boolean bl = (Boolean)objectArray[1];
        this.n = bl;
        if (this.h != null) {
            this.h.accept(this.n);
        }
        return this.n;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l10 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = BoolArgumentType.bool();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/BooleanOption.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)BooleanOption.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)BooleanOption.a(objectArray3)).executes(commandContext -> {
            String string;
            String string2;
            int n;
            long l;
            long l10 = l = r ^ 0x2BD86F3351CAL;
            long l11 = l10 ^ 0x3D36806900CBL;
            long l12 = l10 ^ 0x3A79E23A52D8L;
            boolean bl = Option.g();
            Object[] objectArray = new Object[2];
            objectArray[1] = commandContext.getArgument("value", Boolean.class);
            objectArray[0] = l11;
            this.a(objectArray);
            boolean bl2 = bl;
            try {
                n = lc_.x.H.a().booleanValue();
                if (bl2) return n;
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
                if (n == 0) return 1;
                string2 = this.a;
                string = this.a() != false ? "on" : "off";
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l12;
            objectArray2[1] = new Object[0];
            objectArray2[0] = string2 + " is now (highlight)" + string;
            ChatUtility.c(objectArray2);
            return 1;
        })));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)BooleanOption.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)BooleanOption.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/BooleanOption.g>"})).executes(commandContext -> {
            String string;
            String string2;
            int n;
            boolean bl;
            BooleanOption booleanOption;
            boolean bl2;
            long l;
            long l10;
            block10: {
                block11: {
                    long l11;
                    long l12 = l11 = r ^ 0x342B91F927AEL;
                    l10 = l12 ^ 0x22C57EA376AFL;
                    l = l12 ^ 0x258A1CF024BCL;
                    bl2 = Option.g();
                    try {
                        booleanOption = this;
                        bl = this.a();
                        if (bl2) break block10;
                        if (bl) break block11;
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
                Object[] objectArray = new Object[2];
                objectArray[1] = bl;
                objectArray[0] = l10;
                booleanOption.a(objectArray);
                n = lc_.x.H.a().booleanValue();
                if (bl2) return n;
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
                if (n == 0) return 1;
                string2 = this.a;
                string = this.a() != false ? "on" : "off";
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = string2 + " is now (highlight)" + string;
            ChatUtility.c(objectArray);
            return 1;
        })));
        return true;
    }

    // removed duplicate method

    @Override
    public Boolean c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        this.n = compoundTag.getBooleanOr("Value", this.n);
        return this.n;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    static {
        long l = r ^ 0x58A83630644EL;
        int[] cfr_ignored_0 = new int[4];
        u = new HashMap(13);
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

