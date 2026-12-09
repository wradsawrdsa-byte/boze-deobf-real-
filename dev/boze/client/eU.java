/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.common.io.Files;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.ChatUtility;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ek_;
import dev.boze.client.od_;
import dev.boze.client.sK;
import dev.boze.client.sQ;
import dev.boze.client.sS;
import dev.boze.client.sV;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import net.minecraft.nbt.CompoundTag;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class eU
extends ek_ {
    private static final long g = 107905255040898L;
    private static final Map k;

    public eU() {
        super("load", "Load", "Load shared configs/presets", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = StringArgumentType.greedyString();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eU.c>";
        literalArgumentBuilder.then(eU.a(objectArray2).executes(commandContext -> {
            long l = g ^ 0x186945228A64L;
            long l10 = l ^ 0x72CCE14BB73FL;
            String string = commandContext.getArgument("codes", String.class);
            String[] stringArray = string.split("\\s+");
            int n = eU.e();
            for (String string2 : stringArray) {
                Object[] objectArray = new Object[2];
                objectArray[1] = string2;
                objectArray[0] = l10;
                eU.g(objectArray);
                if (n == 0) continue;
            }
            return 1;
        }));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void g(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        String string;
        block15: {
            block16: {
                long l12 = (Long)objectArray[0];
                string = (String)objectArray[1];
                long l13 = l12 = g ^ l12;
                l11 = l13 ^ 0x26754C76ED18L;
                long l14 = l13 ^ 0x2E8B83B64F37L;
                l10 = l13 ^ 0x378DD6768E68L;
                l = l13 ^ 0x213594296AE7L;
                CallSite callSite = StringDecryptor.a("r", (long)4133032581847846706L, (long)l12);
                try {
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l14;
                    objectArray2[0] = string;
                    if (eU.a(objectArray2)) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                String string2 = string;
                if (string2.length() == 10) break block16;
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = new Object[0];
                objectArray3[2] = "Code " + string + " is not 10 characters long.";
                objectArray3[1] = "Load";
                objectArray3[0] = l10;
                ChatUtility.i(objectArray3);
                return;
            }
            Object[] objectArray4 = new Object[]{};
            String string3 = "Unknown code type: " + string.substring(0, 2);
            String string4 = "Load";
            Object[] objectArray5 = new Object[4];
            objectArray5[3] = objectArray4;
            objectArray5[2] = string3;
            objectArray5[1] = string4;
            objectArray5[0] = l10;
            ChatUtility.i(objectArray5);
            return;
        }
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l;
        objectArray6[0] = string;
        CompoundTag compoundTag = sQ.c(objectArray6);
        if (compoundTag == null) {
            Object[] objectArray7 = new Object[4];
            objectArray7[3] = new Object[0];
            objectArray7[2] = "Invalid code " + string;
            objectArray7[1] = "Load";
            objectArray7[0] = l10;
            ChatUtility.i(objectArray7);
            return;
        }
        Object[] objectArray8 = new Object[3];
        objectArray8[2] = compoundTag;
        objectArray8[1] = l11;
        objectArray8[0] = string;
        eU.h(objectArray8);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        String string = (String)objectArray[0];
        long l = (Long)objectArray[1];
        l = g ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)1292031253574002567L, (long)l);
        String string2 = string;
        if (callSite != false) {
            if (string2 == null) return false;
            string2 = string;
        }
        if (callSite != false) {
            try {
                if (string2.length() != 10) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            string2 = string.substring(0, 2);
        }
        String string3 = string2;
        boolean bl = string3.equals("CF");
        if (callSite == false) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = string3.equals("PR");
        if (bl2) return true;
        boolean bl3 = string3.equals("PS");
        if (bl3) return true;
        return false;
    }

    /*
     * Exception decompiling
     */
    public static void h(Object[] var0) {
        Object v660418 = null;
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.IllegalStateException: Backjump on non jumping statement @DISABLED, blocks:[71, 104, 105, 106] lbl542 : ExpressionStatement: dev.boze.client.ChatUtility.i((java.lang.Object[])(v660418));
         * 
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner$1.call(Cleaner.java:44)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner$1.call(Cleaner.java:22)
         *     at org.benf.cfr.reader.util.graph.GraphVisitorDFS.process(GraphVisitorDFS.java:68)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.Cleaner.removeUnreachableCode(Cleaner.java:54)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:718)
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

    private static void i(Object[] objectArray) {
        String string = (String)objectArray[0];
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = g ^ l) ^ 0x593BCCA57984L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = false;
        objectArray2[2] = compoundTag;
        objectArray2[1] = l10;
        objectArray2[0] = string;
        eU.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        String string;
        String string2;
        ArrayList<Object> arrayList;
        String string3;
        long l;
        int n;
        long l10;
        String string4;
        block81: {
            block78: {
                long l11;
                boolean bl;
                block79: {
                    String string5;
                    long l12;
                    long l13;
                    long l14;
                    long l15;
                    CompoundTag compoundTag;
                    long l16;
                    block80: {
                        ArrayList<Object> arrayList2;
                        long l17;
                        block77: {
                            String string6;
                            long l18;
                            block76: {
                                string4 = (String)objectArray[0];
                                l16 = (Long)objectArray[1];
                                compoundTag = (CompoundTag)objectArray[2];
                                bl = (Boolean)objectArray[3];
                                long l19 = l16 = g ^ l16;
                                l18 = l19 ^ 0x75DC3F0EC046L;
                                long l20 = l19 ^ 0x123F16722C3EL;
                                l10 = l20 >>> 16;
                                n = (int)(l20 << 48 >>> 48);
                                l15 = l19 ^ 0x2CD3DEFC10FL;
                                l17 = l19 ^ 0x635CFCB55507L;
                                l14 = l19 ^ 0x2676FB86B6EL;
                                l = l19 ^ 0xE86A3A6EFFFL;
                                l11 = l19 ^ 0x3383C7B74185L;
                                l13 = l19 ^ 0x680F8A48B80EL;
                                l12 = l19 ^ 0xA9E82D4025FL;
                                CallSite callSite = StringDecryptor.a("r", (long)1098074283048319316L, (long)l16);
                                string3 = bl ? "Preview" : "Load";
                                string6 = compoundTag.getStringOr("ConfigName", "Error");
                                try {
                                    if (!string6.equals("Error")) break block76;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray2 = new Object[4];
                                objectArray2[3] = new Object[0];
                                objectArray2[2] = "Invalid preset " + string4;
                                objectArray2[1] = string3;
                                objectArray2[0] = l13;
                                ChatUtility.i(objectArray2);
                                return false;
                            }
                            Object[] objectArray3 = new Object[3];
                            objectArray3[2] = compoundTag;
                            objectArray3[1] = string6;
                            objectArray3[0] = l18;
                            if (!sV.d(objectArray3)) {
                                return false;
                            }
                            arrayList = new ArrayList<Object>();
                            string5 = Files.getFileExtension(string6);
                            try {
                                if (!string5.equals("All")) break block77;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            ArrayList<Object> arrayList3 = arrayList;
                            arrayList3.add("All modules");
                            if (compoundTag.getCompound("v2.modules").isPresent()) {
                                CompoundTag compoundTag2 = compoundTag.getCompound("v2.modules").get();
                                for (Module module : ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)1020201095046634318L, (long)l16))).a) {
                                    try {
                                        if (!compoundTag2.getCompound(module.c).isPresent()) continue;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    Object[] objectArray4 = new Object[3];
                                    objectArray4[2] = compoundTag2.getCompound(module.c).get();
                                    objectArray4[1] = module;
                                    objectArray4[0] = l15;
                                    eU.j(objectArray4);
                                }
                                break block79;
                            } else {
                                for (Module module : ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)1020201095046634318L, (long)l16))).a) {
                                    boolean bl2;
                                    try {
                                        bl2 = compoundTag.contains(module.c);
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (!bl2) continue;
                                    Optional<CompoundTag> optional = compoundTag.getCompound(module.c);
                                    if (!optional.isPresent()) continue;
                                    Object[] objectArray5 = new Object[3];
                                    objectArray5[2] = l12;
                                    objectArray5[1] = optional.get();
                                    objectArray5[0] = module;
                                    eU.k(objectArray5);
                                }
                            }
                            break block79;
                        }
                        Object[] objectArray6 = new Object[2];
                        objectArray6[1] = l17;
                        objectArray6[0] = string5;
                        ModuleCategory moduleCategory = eU.a(objectArray6);
                        if (moduleCategory == null) break block80;
                        try {
                            arrayList2 = arrayList;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        arrayList2.add(moduleCategory.name() + " modules");
                        if (compoundTag.getCompound("v2.modules").isPresent()) {
                            CompoundTag compoundTag3 = compoundTag.getCompound("v2.modules").get();
                            for (Module module : ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)1020201095046634318L, (long)l16))).a) {
                                if (module.g != moduleCategory) continue;
                                try {
                                    if (!compoundTag3.getCompound(module.c).isPresent()) continue;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                Object[] objectArray7 = new Object[3];
                                objectArray7[2] = compoundTag3.getCompound(module.c).get();
                                objectArray7[1] = module;
                                objectArray7[0] = l15;
                                eU.j(objectArray7);
                            }
                            break block79;
                        } else {
                            for (Module module : ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)1020201095046634318L, (long)l16))).a) {
                                String string7;
                                CompoundTag compoundTag4;
                                if (module.g != moduleCategory) continue;
                                try {
                                    compoundTag4 = compoundTag;
                                    string7 = module.c;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (!compoundTag4.contains(string7)) continue;
                                Optional<CompoundTag> optional = compoundTag.getCompound(module.c);
                                if (!optional.isPresent()) continue;
                                Object[] objectArray8 = new Object[3];
                                objectArray8[2] = l12;
                                objectArray8[1] = optional.get();
                                objectArray8[0] = module;
                                eU.k(objectArray8);
                            }
                        }
                        break block79;
                    }
                    Object[] objectArray9 = new Object[2];
                    objectArray9[1] = string5;
                    objectArray9[0] = l14;
                    CallSite callSite = StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("r", (Object)new Object[0], (long)1020201095046634318L, (long)l16), (Object)objectArray9, (long)1037966957518772109L, (long)l16);
                    if (callSite == null) {
                        Object[] objectArray10 = new Object[4];
                        objectArray10[3] = new Object[0];
                        objectArray10[2] = "Could not find module " + string5;
                        objectArray10[1] = string3;
                        objectArray10[0] = l13;
                        ChatUtility.i(objectArray10);
                        return false;
                    }
                    if (compoundTag.getCompound("v2.data").isPresent()) {
                        CompoundTag compoundTag5 = compoundTag.getCompound("v2.data").get();
                        Object[] objectArray11 = new Object[3];
                        objectArray11[2] = compoundTag5;
                        objectArray11[1] = callSite;
                        objectArray11[0] = l15;
                        eU.j(objectArray11);
                        arrayList.add(((Module)((Object)callSite)).c);
                    } else {
                        Object[] objectArray12 = new Object[3];
                        objectArray12[2] = l12;
                        objectArray12[1] = compoundTag;
                        objectArray12[0] = callSite;
                        eU.k(objectArray12);
                        arrayList.add(((Module)((Object)callSite)).c);
                    }
                }
                if (arrayList.isEmpty()) {
                    Object[] objectArray13 = new Object[4];
                    objectArray13[3] = new Object[0];
                    objectArray13[2] = "Couldn't load any modules from preset " + string4;
                    objectArray13[1] = string3;
                    objectArray13[0] = l11;
                    ChatUtility.g(objectArray13);
                    return false;
                }
                try {
                    string2 = string3;
                    if (!bl) break block78;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                string = "Previewing preset ";
                break block81;
            }
            string = "Loaded preset ";
        }
        Object[] objectArray14 = new Object[]{};
        String string8 = string + string4 + " for:";
        String string9 = string2;
        Object[] objectArray15 = new Object[4];
        objectArray15[3] = objectArray14;
        objectArray15[2] = string8;
        objectArray15[1] = string9;
        objectArray15[0] = l;
        ChatUtility.d(objectArray15);
        ChatUtility.a(l10, string3, arrayList, (short)n);
        return true;
    }

    private static void j(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Module module = (Module)objectArray[1];
        CompoundTag compoundTag = (CompoundTag)objectArray[2];
        long l10 = l = g ^ l;
        long l11 = l10 ^ 0x25C3AA9BDA3L;
        long l12 = l10 ^ 0x536D5C3DE708L;
        long l13 = l10 ^ 0x27960DD5DECEL;
        try {
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l13;
            objectArray2[1] = compoundTag;
            objectArray2[0] = module;
            sS.a(objectArray2);
        }
        catch (Exception exception) {
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l11;
            objectArray3[0] = exception;
            sK.a(objectArray3);
            Object[] objectArray4 = new Object[4];
            objectArray4[3] = new Object[]{module.c};
            objectArray4[2] = "Skipped module (highlight)%s(default), its data could not be loaded";
            objectArray4[1] = "Load";
            objectArray4[0] = l12;
            ChatUtility.g(objectArray4);
        }
    }

    private static void k(Object[] objectArray) {
        Module module = (Module)objectArray[0];
        CompoundTag compoundTag = (CompoundTag)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l = g ^ l;
        long l11 = l10 ^ 0xA0F85927EF3L;
        long l12 = l10 ^ 0x5B3EE3062458L;
        try {
            StringDecryptor.a("\u00fd", (Object)module, (Object)compoundTag, (long)7716205005486478048L, (long)l);
        }
        catch (Exception exception) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l11;
            objectArray2[0] = exception;
            sK.a(objectArray2);
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = new Object[]{module.c};
            objectArray3[2] = "Skipped module (highlight)%s(default), its data could not be loaded";
            objectArray3[1] = "Load";
            objectArray3[0] = l12;
            ChatUtility.g(objectArray3);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    private static /* synthetic */ void lambda$loadCode$1(String string, CompoundTag compoundTag) {
        long l = g ^ 0x4BD29A3A19DCL;
        long l10 = l ^ 0x45ED08AD0CE7L;
        Object[] objectArray = new Object[3];
        objectArray[2] = l10;
        objectArray[1] = compoundTag;
        objectArray[0] = string;
        eU.i(objectArray);
    }

    private static /* synthetic */ void lambda$loadCode$0(String string, CompoundTag compoundTag) {
        long l = g ^ 0x1832592CA574L;
        long l10 = l ^ 0x160DCBBBB04FL;
        Object[] objectArray = new Object[3];
        objectArray[2] = l10;
        objectArray[1] = compoundTag;
        objectArray[0] = string;
        eU.i(objectArray);
    }

    static {
        long l = g ^ 0x70388794469DL;
        k = new HashMap(13);
        eU.a((int)102);
    }

    private static String a(byte[] byArray) {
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

