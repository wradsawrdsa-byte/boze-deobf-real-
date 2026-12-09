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
import dev.boze.client.rk_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class rH
extends Option
implements MinecraftAccess {
    private String n = "";
    private static final long o = 58365306094080L;
    private static final Map r = new HashMap(13);

    public rH(String string, String string2) {
        super(string, string2);
    }

    /*
     * Exception decompiling
     */
    public static Item a(Object[] var0) {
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

    public static String a(Item item) {
        long l = o ^ 0xD54C0094B4EL;
        return Component.translatable(item.getDescriptionId()).getString();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public Item b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = o ^ l) ^ 0x69BB168117L;
        CallSite callSite = StringDecryptor.a("r", (long)6958468599184448105L, (long)l);
        String string = this.n;
        if (callSite != false) {
            try {
                if (string == null) return null;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            string = this.n;
        }
        if (callSite != false) {
            try {
                if (string.isEmpty()) {
                    return null;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            string = this.n;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = string;
        return rH.a(objectArray2);
    }

    @Override
    public boolean g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        long l10 = l ^ 0x6EB618ECFFC3L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = rk_.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/rH.g>";
        literalArgumentBuilder.then(((ArgumentBuilder)rH.a(new Object[]{((String)this.a(objectArray2)).toLowerCase(Locale.ROOT)})).then(((ArgumentBuilder)rH.a(objectArray3)).executes(commandContext -> {
            long l;
            long l10 = l = o ^ 0x531F41A9AB69L;
            long l11 = l10 ^ 0x1348C4E8FEAEL;
            long l12 = l10 ^ 0x6523A1030B3DL;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "item";
                objectArray[0] = commandContext;
                Item item = rk_.b(objectArray);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l12;
                objectArray2[1] = new Object[0];
                objectArray2[0] = "Set item to " + rH.a(item);
                ChatUtility.c(objectArray2);
                this.n = rH.a(item);
                return 1;
            }
            catch (Exception exception) {
                Object[] objectArray = new Object[3];
                objectArray[2] = new Object[0];
                objectArray[1] = l11;
                objectArray[0] = "Item not found!";
                ChatUtility.h(objectArray);
                return 0;
            }
        })));
        return true;
    }

    // removed duplicate method

    @Override
    public String c(Object[] objectArray) {
        this.n = null;
        return null;
    }

    public String d(Object[] objectArray) {
        String string = (String)objectArray[0];
        this.n = string;
        return string;
    }
    // removed duplicate method

    public String e(Object[] objectArray) {
        CompoundTag compoundTag = (CompoundTag)objectArray[0];
        compoundTag.getString(this.a).ifPresent(string -> {
            this.n = string;
        });
        return this.n;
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

