/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.ArgumentBuilder;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.rH;
import dev.boze.client.ri_;
import dev.boze.client.rj_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.Item;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rG
extends Option
implements MinecraftAccess {
    private static final List n;
    private final List o = new ArrayList();
    private List p = new ArrayList();
    private Predicate q = null;
    private static final long r;
    private static final Map u;

    public rG(String string, String string2) {
        super(string, string2);
        n.add(this);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Item item) {
        Predicate predicate;
        boolean bl;
        block10: {
            long l = r ^ 0x1392CA375D8AL;
            bl = Option.h();
            try {
                if (item == null) return false;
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
                predicate = this.q;
                if (!bl) break block10;
                if (predicate == null) return true;
            }
            predicate = this.q;
        }
        try {
            boolean bl2 = predicate.test(item);
            if (!bl) return bl2;
            if (!bl2) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    public boolean h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Item item = (Item)objectArray[1];
        long l10 = (l = r ^ l) ^ 0xDFC3604D1B3L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = rH.a(item);
        return this.i(objectArray2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean i(Object[] objectArray) {
        String string;
        block14: {
            Item item;
            block13: {
                long l;
                String string3;
                block12: {
                    string3 = (String)objectArray[0];
                    long l10 = (Long)objectArray[1];
                    l = (l10 = r ^ l10) ^ 0x548A3A3288F6L;
                    CallSite callSite = StringDecryptor.a("r", (long)7597615114270626696L, (long)l10);
                    int n = this.p.size();
                    if (callSite == false) return n != 0;
                    if (n < 65535) break block12;
                    return 0 != 0;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l;
                objectArray2[0] = string3;
                item = rH.a(objectArray2);
                if (this.a(item)) break block13;
                return false;
            }
            string = rH.a(item);
            String string4 = string;
            boolean bl = this.p.stream().anyMatch(string2 -> string2.equalsIgnoreCase(string4));
            if (!bl) break block14;
            return false;
        }
        this.p.add(string);
        this.a();
        return true;
    }

    public boolean j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Item item = (Item)objectArray[1];
        long l10 = (l = r ^ l) ^ 0x106CD1B0C0C9L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = rH.a(item);
        return this.k(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean k(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = r ^ l;
        String string3 = string;
        boolean bl = this.p.removeIf(string2 -> string2.equalsIgnoreCase(string3));
        CallSite callSite = StringDecryptor.a("r", (long)3111586943419608819L, (long)l);
        boolean bl2 = bl;
        if (callSite == false) {
            block6: {
                try {
                    if (!bl2) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.a();
            }
            bl2 = bl;
        }
        return bl2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a() {
        long l = r ^ 0x555DE3C7054AL;
        long l10 = l ^ 0x67AC17BAC418L;
        boolean bl = Option.g();
        this.o.clear();
        boolean bl2 = bl;
        for (String string : this.p) {
            block9: {
                boolean bl3;
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = string;
                Item item = rH.a(objectArray);
                try {
                    if (item == null) break block9;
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
                    bl3 = this.o.contains(item);
                    if (bl2 || bl3) break block9;
                }
                bl3 = this.o.add(item);
            }
            if (!bl2) continue;
        }
    }

    // removed duplicate method

    @Override
    public List a(Object[] objectArray) {
        return this.o;
    }

    @Override
    public List b(Object[] objectArray) {
        return this.o.stream().map(rH::a).collect(Collectors.toList());
    }

    @Override
    public List c(Object[] objectArray) {
        this.o.clear();
        this.p.clear();
        return this.p;
    }

    public List d(Object[] objectArray) {
        return this.p;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l10 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ri_.a(new Object[]{this});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rG.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rG.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rG.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rG.g>"})).then(((ArgumentBuilder)rG.a(objectArray3)).executes(commandContext -> {
            Item item;
            long l;
            long l10;
            long l11;
            block16: {
                boolean bl;
                block15: {
                    long l12;
                    long l13 = l12 = r ^ 0x6BC843866361L;
                    l11 = l13 ^ 0x204860065096L;
                    l10 = l13 ^ 0x562305EDA505L;
                    l = l13 ^ 0x4FBBCDFB76L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "item";
                    objectArray[0] = commandContext;
                    item = ri_.b(objectArray);
                    boolean bl2 = Option.g();
                    try {
                        if (bl2) return 0;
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
                        if (item != null) break block15;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = new Object[0];
                    objectArray2[1] = l11;
                    objectArray2[0] = "Item not found!";
                    ChatUtility.h(objectArray2);
                    return 0;
                }
                try {
                    bl = this.a(item);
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
                    if (bl) break block16;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l11;
                objectArray[0] = rH.a(item) + " is not supported by this setting!";
                ChatUtility.h(objectArray);
                return 0;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = item;
            objectArray[0] = l;
            try {
                if (this.h(objectArray)) {
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l10;
                    objectArray3[1] = new Object[0];
                    objectArray3[0] = "Added " + rH.a(item);
                    ChatUtility.c(objectArray3);
                    return 1;
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException4) {
                    throw new RuntimeException(matchException4);
                }
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = new Object[0];
            objectArray4[1] = l11;
            objectArray4[0] = "Item already exists!";
            ChatUtility.h(objectArray4);
            return 1;
        }))));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = rj_.a(new Object[]{this});
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rG.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rG.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rG.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rG.g>"})).then(((ArgumentBuilder)rG.a(objectArray5)).executes(commandContext -> {
            Item item;
            long l;
            long l10;
            long l11;
            block10: {
                long l12;
                long l13 = l12 = r ^ 0x17D146C53CDFL;
                l11 = l13 ^ 0x5C5165450F28L;
                l10 = l13 ^ 0x26D20C31F5E9L;
                l = l13 ^ 0x2A3A00AEFABBL;
                Object[] objectArray = new Object[2];
                objectArray[1] = "item";
                objectArray[0] = commandContext;
                item = rj_.b(objectArray);
                boolean bl = Option.g();
                try {
                    if (bl) return 0;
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
                    if (item != null) break block10;
                }
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = new Object[0];
                objectArray2[1] = l11;
                objectArray2[0] = "Item not found!";
                ChatUtility.h(objectArray2);
                return 0;
            }
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = item;
                objectArray[0] = l10;
                if (this.j(objectArray)) {
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l;
                    objectArray3[1] = new Object[0];
                    objectArray3[0] = "Removed " + rH.a(item);
                    ChatUtility.c(objectArray3);
                    return 1;
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = new Object[0];
            objectArray[1] = l11;
            objectArray[0] = "Item not found!";
            ChatUtility.h(objectArray);
            return 1;
        }))));
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rG.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rG.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rG.g>"})).executes(commandContext -> {
            long l;
            long l10 = l = r ^ 0x1E932B6DB41AL;
            long l11 = l10 ^ 0x23786D06727EL;
            long l12 = l10 ^ 0x3E91AD7C3C9BL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = new Object[0];
            objectArray[0] = "Items: " + this.a(new Object[0]).size();
            ChatUtility.c(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = this.b(new Object[0]);
            ChatUtility.l(objectArray2);
            return 1;
        })));
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rG.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rG.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rG.g>"})).executes(commandContext -> {
            long l = r ^ 0x74788F2CAFEAL;
            long l10 = l ^ 0x4993C947698EL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all items...";
            ChatUtility.c(objectArray);
            this.c(new Object[0]);
            return 1;
        })));
        return true;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public List e(Object[] objectArray) {
        block19: {
            long l = (Long)objectArray[0];
            CompoundTag compoundTag = (CompoundTag)objectArray[1];
            l = r ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-1094473898527345390L, (long)l);
            try {
                if (!compoundTag.contains("Items")) break block19;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            ListTag listTag = compoundTag.getListOrEmpty("Items");
            this.p.clear();
            for (Tag tag : listTag) {
                int n;
                try {
                    n = this.p.size();
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (n >= 65535) {
                    break;
                }
                if (!(tag instanceof StringTag) || !tag.asString().isPresent()) continue;
                this.p.add(tag.asString().get());
            }
            this.a();
        }
        return this.p;
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    static {
        r = 69005588505648L;
        u = new HashMap(13);
        n = new ArrayList();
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

