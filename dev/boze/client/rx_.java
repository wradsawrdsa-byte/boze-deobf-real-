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
import dev.boze.client.re_;
import dev.boze.client.rf_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.entity.EntityType;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rx_
extends Option
implements MinecraftAccess {
    private List n = new ArrayList();
    private List o = new ArrayList();
    private Predicate p = null;
    private static final long q = 98964555636596L;
    private static final Map t = new HashMap(13);

    public rx_(String string, String string2) {
        super(string, string2);
    }

    @Override
    public rx_ a(Object[] objectArray) {
        Predicate predicate = (Predicate)objectArray[0];
        this.p = predicate;
        return this;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(EntityType entityType) {
        Predicate predicate;
        boolean bl;
        block10: {
            long l = q ^ 0x1C1E412260BCL;
            bl = Option.h();
            try {
                if (entityType == null) return false;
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
                predicate = this.p;
                if (!bl) break block10;
                if (predicate == null) return true;
            }
            predicate = this.p;
        }
        try {
            boolean bl2 = predicate.test(entityType);
            if (!bl) return bl2;
            if (!bl2) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean h(Object[] objectArray) {
        String string;
        block14: {
            EntityType entityType;
            block13: {
                long l;
                String string2;
                block12: {
                    long l10 = (Long)objectArray[0];
                    string2 = (String)objectArray[1];
                    l = (l10 = q ^ l10) ^ 0x441D60E02300L;
                    CallSite callSite = StringDecryptor.a("r", (long)7425116643853688307L, (long)l10);
                    int n = this.o.size();
                    if (callSite == false) return n != 0;
                    if (n < 65535) break block12;
                    return 0 != 0;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = string2;
                objectArray2[0] = l;
                entityType = rx_.a(objectArray2);
                if (this.a(entityType)) break block13;
                return false;
            }
            string = BuiltInRegistries.ENTITY_TYPE.getKey(entityType).getPath().toUpperCase(Locale.ENGLISH);
            boolean bl = this.o.contains(string);
            if (!bl) break block14;
            return false;
        }
        this.o.add(string);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean i(Object[] objectArray) {
        boolean bl;
        EntityType entityType = (EntityType)objectArray[0];
        long l = (Long)objectArray[1];
        l = q ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)7426012337208450550L, (long)l);
        if (entityType == null) return false;
        try {
            bl = this.n.contains(entityType);
            if (callSite == false) return bl;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return false;
        return true;
    }

    public boolean j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = (l = q ^ l) ^ 0x41E8545EE149L;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l10;
        EntityType entityType = rx_.a(objectArray2);
        String string2 = entityType != null ? BuiltInRegistries.ENTITY_TYPE.getKey(entityType).getPath().toUpperCase(Locale.ENGLISH) : string.toUpperCase(Locale.ENGLISH);
        String string3 = string2;
        return this.o.remove(string3);
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    @Override
    public List b(Object[] objectArray) {
        return this.n;
    }

    @Override
    public List c(Object[] objectArray) {
        this.n.clear();
        this.o.clear();
        return this.o;
    }

    public List d(Object[] objectArray) {
        return this.o;
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l10 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = re_.a(new Object[]{this});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rx_.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rx_.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rx_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rx_.g>"})).then(((ArgumentBuilder)rx_.a(objectArray3)).executes(commandContext -> {
            String string;
            long l;
            block17: {
                boolean bl;
                EntityType entityType;
                long l10;
                long l11;
                block16: {
                    boolean bl2;
                    block15: {
                        long l12;
                        long l13 = l12 = q ^ 0x753AF5CD7699L;
                        l11 = l13 ^ 0x5B0D88951576L;
                        l10 = l13 ^ 0x5A79B0F57E2AL;
                        l = l13 ^ 0x2C12D51E8BB9L;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = "entity";
                        objectArray[0] = commandContext;
                        entityType = re_.b(objectArray);
                        boolean bl3 = Option.h();
                        try {
                            if (!bl3) return 0;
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
                            if (entityType != null) break block15;
                        }
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = new Object[0];
                        objectArray2[1] = l10;
                        objectArray2[0] = "Entity not found!";
                        ChatUtility.h(objectArray2);
                        return 0;
                    }
                    try {
                        bl2 = this.a(entityType);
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
                        if (bl2) break block16;
                    }
                    Object[] objectArray = new Object[3];
                    objectArray[2] = new Object[0];
                    objectArray[1] = l10;
                    objectArray[0] = "Entity not supported here!";
                    ChatUtility.h(objectArray);
                    return 0;
                }
                string = BuiltInRegistries.ENTITY_TYPE.getKey(entityType).getPath();
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = string;
                    objectArray[0] = l11;
                    bl = this.h(objectArray);
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException4) {
                        throw new RuntimeException(matchException4);
                    }
                }
                {
                    if (bl) break block17;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l10;
                objectArray[0] = "Already added!";
                ChatUtility.h(objectArray);
                return 0;
            }
            this.h(new Object[0]);
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Added " + string;
            ChatUtility.c(objectArray);
            return 1;
        }))));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = rf_.a(new Object[]{this});
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rx_.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rx_.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rx_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rx_.g>"})).then(((ArgumentBuilder)rx_.a(objectArray5)).executes(commandContext -> {
            block5: {
                EntityType entityType;
                long l;
                long l10;
                block6: {
                    long l11;
                    long l12 = l11 = q ^ 0x739F0354C42EL;
                    long l13 = l12 ^ 0x5CDC466CCC9DL;
                    l10 = l12 ^ 0x2AB72387390EL;
                    l = l12 ^ 0x585D4AB26588L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = "entity";
                    objectArray[0] = commandContext;
                    entityType = rf_.b(objectArray);
                    boolean bl = Option.h();
                    try {
                        if (!bl) break block5;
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
                        if (entityType != null) break block6;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = new Object[0];
                    objectArray2[1] = l13;
                    objectArray2[0] = "Entity not found!";
                    ChatUtility.h(objectArray2);
                    return 0;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l10;
                objectArray[1] = new Object[0];
                objectArray[0] = "Removed " + BuiltInRegistries.ENTITY_TYPE.getKey(entityType).getPath();
                ChatUtility.c(objectArray);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = BuiltInRegistries.ENTITY_TYPE.getKey(entityType).getPath();
                objectArray3[0] = l;
                this.j(objectArray3);
                this.h(new Object[0]);
            }
            return 1;
        }))));
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rx_.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rx_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rx_.g>"})).executes(commandContext -> {
            long l;
            long l10 = l = q ^ 0x51FC5CAA2121L;
            long l11 = l10 ^ 0x8D47C79DC01L;
            long l12 = l10 ^ 0x153DBC0392E4L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = new Object[0];
            objectArray[0] = "Entities: " + this.b(new Object[0]).size();
            ChatUtility.c(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = this.a(new Object[0]);
            ChatUtility.l(objectArray2);
            return 1;
        })));
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rx_.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rx_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rx_.g>"})).executes(commandContext -> {
            long l = q ^ 0x3441C7731BADL;
            long l10 = l ^ 0x6D69E7A0E68DL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all entities...";
            ChatUtility.c(objectArray);
            this.c(new Object[0]);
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
    public List e(Object[] objectArray) {
        block19: {
            long l = (Long)objectArray[0];
            CompoundTag compoundTag = (CompoundTag)objectArray[1];
            l = q ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)3558927453086414014L, (long)l);
            try {
                if (!compoundTag.contains("Entities")) break block19;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            ListTag listTag = compoundTag.getListOrEmpty("Entities");
            this.o.clear();
            for (Tag tag : listTag) {
                int n;
                try {
                    n = this.o.size();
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
                this.o.add(tag.asString().get());
            }
            this.h(new Object[0]);
        }
        return this.o;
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

