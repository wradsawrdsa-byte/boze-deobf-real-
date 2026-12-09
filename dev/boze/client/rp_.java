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
import dev.boze.client.rb_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.block.entity.BlockEntityType;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rp_
extends Option
implements MinecraftAccess {
    private List n = new ArrayList();
    private List o = new ArrayList();
    public boolean p = true;
    private static final long q = 73677033241728L;
    private static final Map t = new HashMap(13);

    public rp_(String string, String string2) {
        super(string, string2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = q ^ l) ^ 0x6D381FF2D9A4L;
        CallSite callSite = StringDecryptor.a("r", (long)3978907707196830442L, (long)l);
        boolean bl = this.o.size();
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
            bl = this.o.contains(string.toUpperCase(Locale.ENGLISH));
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
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = string;
        if (rp_.a(objectArray2) == null) return false;
        this.o.add(string.toUpperCase(Locale.ENGLISH));
        return true;
    }

    public boolean i(Object[] objectArray) {
        String string = (String)objectArray[0];
        return this.o.remove(string.toUpperCase(Locale.ENGLISH));
    }

    // removed duplicate method

    public static BlockEntityType a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = q ^ l;
        Iterator iterator = BuiltInRegistries.BLOCK_ENTITY_TYPE.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)1159174646652938990L, (long)l);
        while (iterator.hasNext()) {
            BlockEntityType blockEntityType = (BlockEntityType)iterator.next();
            if (BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(blockEntityType).getPath().equalsIgnoreCase(string)) {
                return blockEntityType;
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
        Object var1_1 = null;
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = rb_.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rp_.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rp_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp_.g>"})).then(((ArgumentBuilder)rp_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp_.g>"})).then(((ArgumentBuilder)rp_.a(objectArray2)).executes(var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        }))));
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = rb_.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rp_.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rp_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp_.g>"})).then(((ArgumentBuilder)rp_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp_.g>"})).then(((ArgumentBuilder)rp_.a(objectArray3)).executes(var1_1 -> {
            /*
             * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
             * 
             * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
             *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
             *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
             *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
             *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1050)
             *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
             *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
             *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
             *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
             *     at org.benf.cfr.reader.Main.main(Main.java:54)
             */
            throw new IllegalStateException("Decompilation failed");
        }))));
        literalArgumentBuilder.then(((ArgumentBuilder)rp_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp_.g>"})).then(((ArgumentBuilder)rp_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp_.g>"})).executes(commandContext -> {
            long l = q ^ 0x5166322B7314L;
            long l10 = l ^ 0x114DACB36DC0L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Block Entities: " + this.a(new Object[0]).size();
            ChatUtility.c(objectArray);
            this.a(new Object[0]).forEach(blockEntityType -> {
                long l = q ^ 0x499856E09D91L;
                long l10 = l ^ 0x9B3C8788345L;
                Object[] objectArray = new Object[3];
                objectArray[2] = l10;
                objectArray[1] = new Object[0];
                objectArray[0] = " - (highlight)" + BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey((BlockEntityType<?>)blockEntityType).getPath();
                ChatUtility.c(objectArray);
            });
            return 1;
        })));
        literalArgumentBuilder.then(((ArgumentBuilder)rp_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rp_.g>"})).executes(commandContext -> {
            int n;
            long l = q ^ 0x69A08860A433L;
            long l10 = l ^ 0x298B16F8BAE7L;
            boolean bl = Option.g();
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all blocks...";
            ChatUtility.c(objectArray);
            boolean bl2 = bl;
            try {
                this.b(new Object[0]);
                n = this.p;
                if (bl2) return n;
            }
            catch (MatchException matchException) {
                try {
                    throw rp_.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw rp_.a((Exception)matchException2);
                }
            }
            {
                if (n == 0) return 1;
            }
            rp_.l.levelExtractor.allChanged();
            return 1;
        }));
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
        block19: {
            long l = (Long)objectArray[0];
            CompoundTag compoundTag = (CompoundTag)objectArray[1];
            l = q ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-2157978045675022091L, (long)l);
            try {
                if (!compoundTag.contains("Blocks")) break block19;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            ListTag listTag = compoundTag.getListOrEmpty("Blocks");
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

    private static /* synthetic */ void lambda$getBlockEntitiesAsString$0(List list, BlockEntityType blockEntityType) {
        list.add(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(blockEntityType).getPath());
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

