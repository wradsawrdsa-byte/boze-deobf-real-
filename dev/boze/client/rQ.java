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
import dev.boze.client.rm_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rQ
extends Option
implements MinecraftAccess {
    private List n = new ArrayList();
    private List o = new ArrayList();
    private static final long p = 113669244503622L;
    private static final Map s = new HashMap(13);

    public rQ(String string, String string2) {
        super(string, string2);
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
        long l10 = (l = p ^ l) ^ 0x2A53FF68BBA4L;
        CallSite callSite = StringDecryptor.a("r", (long)852642937325433133L, (long)l);
        boolean bl = this.o.size();
        if (callSite != false) {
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
            bl = this.o.contains(string.toUpperCase(Locale.ENGLISH));
        }
        if (callSite == false) return bl;
        try {
            if (bl) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = string;
        if (rQ.a(objectArray2) == null) return false;
        this.o.add(string.toUpperCase(Locale.ENGLISH));
        return true;
    }

    public boolean i(Object[] objectArray) {
        String string = (String)objectArray[0];
        return this.o.remove(string.toUpperCase(Locale.ENGLISH));
    }

    // removed duplicate method

    public static ParticleType a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = p ^ l;
        Iterator iterator = BuiltInRegistries.PARTICLE_TYPE.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)8518416899881520335L, (long)l);
        while (iterator.hasNext()) {
            ParticleType particleType = (ParticleType)iterator.next();
            if (BuiltInRegistries.PARTICLE_TYPE.getKey(particleType).getPath().equalsIgnoreCase(string)) {
                return particleType;
            }
            if (callSite != false) continue;
        }
        return null;
    }

    // removed duplicate method

    @Override
    public List b(Object[] objectArray) {
        this.n.clear();
        this.o.clear();
        return this.o;
    }

    @Override
    public List c(Object[] objectArray) {
        return this.o;
    }

    @Override
    public boolean g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = rm_.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rQ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"})).then(((ArgumentBuilder)rQ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"})).then(((ArgumentBuilder)rQ.a(objectArray2)).executes(commandContext -> {
            long l;
            long l10 = l = p ^ 0x841BB1E5481L;
            long l11 = l10 ^ 0x1A62ABF98500L;
            long l12 = l10 ^ 0x6C09CE127093L;
            long l13 = l10 ^ 0x4472457C5BB0L;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "particle";
                objectArray[0] = commandContext;
                ParticleType particleType = rm_.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l12;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Added " + BuiltInRegistries.PARTICLE_TYPE.getKey(particleType).getPath();
                ChatUtility.c(objectArray2);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = BuiltInRegistries.PARTICLE_TYPE.getKey(particleType).getPath();
                objectArray3[0] = l13;
                this.h(objectArray3);
                this.h(new Object[0]);
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l11;
                objectArray[0] = "Particle not found!";
                ChatUtility.h(objectArray);
                return 0;
            }
        }))));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = rm_.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rQ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"})).then(((ArgumentBuilder)rQ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"})).then(((ArgumentBuilder)rQ.a(objectArray3)).executes(commandContext -> {
            long l;
            long l10 = l = p ^ 0x120828EDF0FCL;
            long l11 = l10 ^ 0x2B380A217DL;
            long l12 = l10 ^ 0x76405DE1D4EEL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "particle";
                objectArray[0] = commandContext;
                ParticleType particleType = rm_.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l12;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Removed " + BuiltInRegistries.PARTICLE_TYPE.getKey(particleType).getPath();
                ChatUtility.c(objectArray2);
                this.i(new Object[]{BuiltInRegistries.PARTICLE_TYPE.getKey(particleType).getPath()});
                this.h(new Object[0]);
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l11;
                objectArray[0] = "Particle not found!";
                ChatUtility.h(objectArray);
                return 0;
            }
        }))));
        literalArgumentBuilder.then(((ArgumentBuilder)rQ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"})).then(((ArgumentBuilder)rQ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"})).executes(commandContext -> {
            long l = p ^ 0x6E183C18B930L;
            long l10 = l ^ 0xA5049149D22L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Particles: " + this.a(new Object[0]).size();
            ChatUtility.c(objectArray);
            this.a(new Object[0]).forEach(particleType -> {
                long l = p ^ 0x1A9F1C229046L;
                long l10 = l ^ 0x7ED7692EB454L;
                Object[] objectArray = new Object[3];
                objectArray[2] = l10;
                objectArray[1] = new Object[0];
                objectArray[0] = " - (highlight)" + BuiltInRegistries.PARTICLE_TYPE.getKey((ParticleType<?>)particleType).getPath();
                ChatUtility.c(objectArray);
            });
            return 1;
        })));
        literalArgumentBuilder.then(((ArgumentBuilder)rQ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"})).then(((ArgumentBuilder)rQ.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rQ.g>"})).executes(commandContext -> {
            long l = p ^ 0x403FC35D16BDL;
            long l10 = l ^ 0x2477B65132AFL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all particles...";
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
        block16: {
            long l = (Long)objectArray[0];
            CompoundTag compoundTag = (CompoundTag)objectArray[1];
            l = p ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)7795912823307676141L, (long)l);
            try {
                if (!compoundTag.getList("Particles").isPresent()) break block16;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            ListTag listTag = compoundTag.getList("Particles").get();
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
                if (!(tag instanceof StringTag)) continue;
                tag.asString().ifPresent(this.o::add);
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

