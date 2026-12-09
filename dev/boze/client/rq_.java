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
import dev.boze.client.rc_;
import dev.boze.client.rd_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.BooleanSupplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.StringTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.level.block.Block;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rq_
extends Option
implements MinecraftAccess {
    private static final List n;
    private List o;
    private List p;
    public boolean q;
    private static final long r;
    private static final Map u;

    public rq_(String string, String string2) {
        super(string, string2);
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = true;
        n.add(this);
    }

    public rq_(String string, String string2, BooleanSupplier booleanSupplier, long l, Option option) {
        long l10 = (l = r ^ l) ^ 0x6193ED85C0D9L;
        super(string, string2, l10, booleanSupplier, option);
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = true;
        n.add(this);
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
        long l10 = (l = r ^ l) ^ 0x7C79C2468DB4L;
        CallSite callSite = StringDecryptor.a("r", (long)4058430195051332266L, (long)l);
        boolean bl = this.p.size();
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
            bl = this.p.contains(string.toUpperCase(Locale.ENGLISH));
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
        objectArray2[1] = string;
        objectArray2[0] = l10;
        if (rq_.a(objectArray2) == null) return false;
        this.p.add(string.toUpperCase(Locale.ENGLISH));
        return true;
    }

    public boolean i(Object[] objectArray) {
        String string = (String)objectArray[0];
        return this.p.remove(string.toUpperCase(Locale.ENGLISH));
    }

    public void a() {
        this.o.clear();
        this.p.forEach(string -> {
            long l = r ^ 0x12DD32E66C97L;
            Iterator iterator = BuiltInRegistries.BLOCK.iterator();
            boolean bl = Option.h();
            while (iterator.hasNext()) {
                block6: {
                    boolean bl2;
                    Block block = (Block)iterator.next();
                    try {
                        bl2 = block.getName().getString().equalsIgnoreCase((String)string);
                        if (!bl) break block6;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw rq_.a((Exception)matchException);
                        }
                        catch (MatchException matchException2) {
                            throw rq_.a((Exception)matchException2);
                        }
                    }
                    {
                        if (!bl2) break block6;
                    }
                    bl2 = this.o.add(block);
                }
                if (bl) continue;
            }
        });
    }

    // removed duplicate method

    /*
     * Exception decompiling
     */
    public static Block a(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [3[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }
    // removed duplicate method

    @Override
    public List b(Object[] objectArray) {
        this.o.clear();
        this.p.clear();
        return this.p;
    }

    @Override
    public List c(Object[] objectArray) {
        return this.p;
    }

    @Override
    public boolean g(Object[] objectArray) {
        Object var1_1 = null;
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l10 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = rc_.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rq_.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rq_.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rq_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rq_.g>"})).then(((ArgumentBuilder)rq_.a(objectArray3)).executes(var1_1 -> {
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
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = rd_.a(new Object[]{this});
        objectArray5[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rq_.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rq_.a(new Object[]{((String)this.a(objectArray4)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rq_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rq_.g>"})).then(((ArgumentBuilder)rq_.a(objectArray5)).executes(var1_1 -> {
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
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rq_.a(new Object[]{((String)this.a(objectArray6)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rq_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rq_.g>"})).executes(commandContext -> {
            long l;
            long l10 = l = r ^ 0x47D299B66EA5L;
            long l11 = l10 ^ 0x7C4A970BF4E1L;
            long l12 = l10 ^ 0x61A35771BA04L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = new Object[0];
            objectArray[0] = "Blocks: " + this.a(new Object[0]).size();
            ChatUtility.c(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = this.a(new Object[0]).stream().map(block -> {
                long l = r ^ 0x2487FE80D668L;
                return block.getName().getString();
            }).toList();
            ChatUtility.l(objectArray2);
            return 1;
        })));
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l10;
        literalArgumentBuilder.then(((ArgumentBuilder)rq_.a(new Object[]{((String)this.a(objectArray7)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rq_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/rq_.g>"})).executes(commandContext -> {
            int n;
            long l = r ^ 0x34D1DC102CD5L;
            long l10 = l ^ 0xF49D2ADB691L;
            boolean bl = Option.h();
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Clearing all blocks...";
            ChatUtility.c(objectArray);
            boolean bl2 = bl;
            try {
                this.b(new Object[0]);
                n = this.q;
                if (!bl2) return n;
            }
            catch (MatchException matchException) {
                try {
                    throw rq_.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw rq_.a((Exception)matchException2);
                }
            }
            {
                if (n == 0) return 1;
            }
            rq_.l.levelExtractor.allChanged();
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
        block19: {
            CompoundTag compoundTag = (CompoundTag)objectArray[0];
            long l = (Long)objectArray[1];
            l = r ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-9168551886044707553L, (long)l);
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

    @Override
    // removed duplicate method

    private static /* synthetic */ void lambda$getBlocksAsString$0(List list, Block block) {
        long l = r ^ 0x434C4E65C861L;
        list.add(block.getName().getString());
    }

    static {
        r = 62336438204432L;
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

