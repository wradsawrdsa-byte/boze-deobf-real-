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
import dev.boze.client.dB;
import dev.boze.client.rl_;
import dev.boze.client.ue_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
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
public class rO
extends Option
implements MinecraftAccess {
    private final dB n;
    private List o = new ArrayList();
    private List p = new ArrayList();
    private static final long q = 17652193360980L;
    private static final Map t = new HashMap(13);

    public rO(String string, String string2, dB dB2) {
        super(string, string2);
        this.n = dB2;
    }

    public rO(String string, String string2, dB dB2, BooleanSupplier booleanSupplier) {
        super(string, string2, booleanSupplier);
        this.n = dB2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        String string = (String)objectArray[1];
        long l10 = (l = q ^ l) ^ 0x275079F67B39L;
        CallSite callSite = StringDecryptor.a("r", (long)-8810216650979131290L, (long)l);
        boolean bl = this.p.size();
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
            bl = this.p.contains(string);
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
        rO rO2 = this;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = string;
        objectArray2[0] = l10;
        if (rO2.a(objectArray2) == null) return false;
        this.p.add(string);
        return true;
    }

    public boolean i(Object[] objectArray) {
        String string = (String)objectArray[0];
        return this.p.remove(string);
    }

    // removed duplicate method

    @Override
    public List a(Object[] objectArray) {
        return new ArrayList(this.p);
    }

    // removed duplicate method

    @Override
    public List b(Object[] objectArray) {
        return this.o;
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
        objectArray3[1] = rl_.a(new Object[]{this.n});
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rO.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rO.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rO.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rO.g>"})).then(((ArgumentBuilder)rO.a(objectArray3)).executes(commandContext -> {
            long l;
            long l10 = l = q ^ 0x30384B5B8848L;
            long l11 = l10 ^ 0x55770DFA63DBL;
            long l12 = l10 ^ 0x231C68119648L;
            long l13 = l10 ^ 0x6EE1F3E40B12L;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "packet";
                objectArray[0] = commandContext;
                String string = rl_.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l12;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Added " + string;
                ChatUtility.c(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = string;
                objectArray3[0] = l13;
                this.h(objectArray3);
                this.h(new Object[0]);
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l11;
                objectArray[0] = "Packet not found!";
                ChatUtility.h(objectArray);
                return 0;
            }
        }))));
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = rl_.a(new Object[]{this.n});
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rO.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rO.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rO.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rO.g>"})).then(((ArgumentBuilder)rO.a(objectArray5)).executes(commandContext -> {
            long l;
            long l10 = l = q ^ 0x4B9373B67EBDL;
            long l11 = l10 ^ 0x2EDC3517952EL;
            long l12 = l10 ^ 0x58B750FC60BDL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "packet";
                objectArray[0] = commandContext;
                String string = rl_.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l12;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Removed " + string;
                ChatUtility.c(objectArray2);
                this.i(new Object[]{string});
                this.h(new Object[0]);
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l11;
                objectArray[0] = "Packet not found!";
                ChatUtility.h(objectArray);
                return 0;
            }
        }))));
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rO.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rO.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rO.g>"})).executes(commandContext -> {
            long l;
            long l10 = l = q ^ 0x261B4D08F260L;
            long l11 = l10 ^ 0x353F6E42EC60L;
            long l12 = l10 ^ 0x28D6AE38A285L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = new Object[0];
            objectArray[0] = "Packets: " + this.b(new Object[0]).size();
            ChatUtility.c(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = this.a(new Object[0]);
            ChatUtility.l(objectArray2);
            return 1;
        })));
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rO.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rO.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rO.g>"})).executes(commandContext -> {
            long l = q ^ 0x79FCE00BAB4EL;
            long l10 = l ^ 0x6AD8C341B54EL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all packets...";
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
        block16: {
            CompoundTag compoundTag = (CompoundTag)objectArray[0];
            long l = (Long)objectArray[1];
            l = q ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)21830391090824592L, (long)l);
            try {
                if (!compoundTag.getList("Packets").isPresent()) break block16;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            ListTag listTag = compoundTag.getList("Packets").get();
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
                if (!(tag instanceof StringTag)) continue;
                tag.asString().ifPresent(this.p::add);
            }
            this.h(new Object[0]);
        }
        return this.p;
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

