/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rW
extends Option
implements MinecraftAccess {
    private List n;
    private static final long o = 31971398062958L;
    private static final Map r = new HashMap(13);

    public rW(String string, String string2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = new ArrayList();
    }

    public rW(String string, long l, String string2, Option option) {
        long l10 = (l = o ^ l) ^ 0x67D9179F68B9L;
        super(string, string2, option, l10);
        this.n = new ArrayList();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = o ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-7723237760308653812L, (long)l);
        boolean bl = this.n.size();
        if (callSite == false) {
            try {
                if (bl >= 65535 != 0) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = this.n.contains(string);
        }
        if (callSite != false) return bl;
        try {
            if (bl) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        this.n.add(string);
        return true;
    }

    public boolean i(Object[] objectArray) {
        String string = (String)objectArray[0];
        return this.n.remove(string);
    }

    @Override
    public List a(Object[] objectArray) {
        return this.n;
    }

    @Override
    public List b(Object[] objectArray) {
        this.n.clear();
        return this.n;
    }

    @Override
    public List c(Object[] objectArray) {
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
        objectArray3[1] = StringArgumentType.greedyString();
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rW.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rW.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rW.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rW.g>"})).then(((ArgumentBuilder)rW.a(objectArray3)).executes(this::lambda$build$0))));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = StringArgumentType.greedyString();
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rW.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rW.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rW.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rW.g>"})).then(((ArgumentBuilder)rW.a(objectArray5)).executes(this::lambda$build$1))));
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rW.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rW.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rW.g>"})).executes(commandContext -> {
            long l;
            long l10 = l = o ^ 0xC8B985EE613L;
            long l11 = l10 ^ 0x12B1A8711729L;
            long l12 = l10 ^ 0xF58680B59CCL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = new Object[0];
            objectArray[0] = "Strings: " + this.a(new Object[0]).size();
            ChatUtility.c(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = this.a(new Object[0]).stream().map(string -> "\"" + string + "\"").toList();
            ChatUtility.l(objectArray2);
            return 1;
        })));
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rW.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rW.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rW.g>"})).executes(commandContext -> {
            long l = o ^ 0xBA62C5C121AL;
            long l10 = l ^ 0x159C1C73E320L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all strings...";
            ChatUtility.c(objectArray);
            this.b(new Object[0]);
            return 1;
        })));
        return true;
    }

    @Override
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List d(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        long l = (Long)objectArray[1];
        l = o ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)72298418635195613L, (long)l);
        try {
            if (!compoundTag.getList("Strings").isPresent()) return this.n;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        ListTag listTag = compoundTag.getList("Strings").get();
        this.n.clear();
        Iterator iterator = listTag.iterator();
        while (iterator.hasNext()) {
            int n;
            Tag tag = (Tag)iterator.next();
            try {
                n = this.n.size();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (n >= 65535) {
                return this.n;
            }
            if (!(tag instanceof StringTag)) continue;
            tag.asString().ifPresent(this.n::add);
        }
        return this.n;
    }

    // removed duplicate method

    // removed duplicate method

    @Override
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$1(CommandContext var1_1) {
        block7: {
            v0 = var2_2 = rW.o ^ 72649208052221L;
            var4_3 = v0 ^ 46470002195796L;
            var6_4 = v0 ^ 101330191567047L;
            var9_5 = StringArgumentType.getString(var1_1, "string");
            var8_6 = Option.g();
            try {
                if (var8_6) break block7;
            }
            catch (MatchException v1) {
                try {
                    throw new RuntimeException(v1);
                }
                catch (MatchException v2) {
                    throw new RuntimeException(v2);
                }
            }
            {
                if (!this.i(new Object[]{var9_5})) { /* pseudo: GOTO lbl32 */ }
            }
            v3 = new Object[3];
            v3[2] = var6_4;
            v3[1] = new Object[0];
            v3[0] = "Removed \"" + var9_5 + "\"";
            ChatUtility.c(v3);
        }
        try {
            if (var8_6 == false) return 1;
lbl32:
            // 2 sources

            v4 = new Object[3];
            v4[2] = new Object[0];
            v4[1] = var4_3;
            v4[0] = "String not found!";
            ChatUtility.h(v4);
            return 1;
        }
        catch (MatchException v5) {
            throw new RuntimeException(v5);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block7: {
            v0 = var2_2 = rW.o ^ 38372738865237L;
            var4_3 = v0 ^ 82150053125372L;
            var6_4 = v0 ^ 66917357840751L;
            var8_5 = v0 ^ 38142011017829L;
            var11_6 = StringArgumentType.getString(var1_1, "string");
            var10_7 = Option.g();
            try {
                if (var10_7) break block7;
            }
            catch (MatchException v1) {
                try {
                    throw new RuntimeException(v1);
                }
                catch (MatchException v2) {
                    throw new RuntimeException(v2);
                }
            }
            {
                v3 = new Object[2];
                v3[1] = var8_5;
                v3[0] = var11_6;
                if (!this.h(v3)) { /* pseudo: GOTO lbl37 */ }
            }
            v4 = new Object[3];
            v4[2] = var6_4;
            v4[1] = new Object[0];
            v4[0] = "Added \"" + var11_6 + "\"";
            ChatUtility.c(v4);
        }
        try {
            if (var10_7 == false) return 1;
lbl37:
            // 2 sources

            v5 = new Object[3];
            v5[2] = new Object[0];
            v5[1] = var4_3;
            v5[0] = "String already exists!";
            ChatUtility.h(v5);
            return 1;
        }
        catch (MatchException v6) {
            throw new RuntimeException(v6);
        }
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

