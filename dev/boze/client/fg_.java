/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fL;
import dev.boze.client.hS;
import dev.boze.client.k6;
import dev.boze.client.k8;
import dev.boze.client.k9;
import dev.boze.client.kG;
import dev.boze.client.kJ;
import dev.boze.client.kK;
import dev.boze.client.kM;
import dev.boze.client.kb_;
import dev.boze.client.kf_;
import dev.boze.client.lb_;
import dev.boze.client.nL;
import dev.boze.client.nM;
import dev.boze.client.p__;
import dev.boze.client.rY;
import dev.boze.client.tl_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class fg_
extends ek_ {
    private static final long f = 66070256104382L;
    private static final Map i = new HashMap(13);

    public fg_() {
        super("reset", "Reset", "Resets your Boze config", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(fg_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg_.c>"}).executes(commandContext -> {
            long l = f ^ 0x2731572243A5L;
            Iterator iterator = Boze.a((Object[])new Object[0]).a.iterator();
            int n = eU.a();
            while (iterator.hasNext()) {
                Module module = (Module)iterator.next();
                module.l(new Object[]{module.c});
                if (n != 0) continue;
            }
            return 1;
        }));
        literalArgumentBuilder.then(fg_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg_.c>"}).executes(commandContext -> {
            long l = f ^ 0x726BA4E714B4L;
            Iterator iterator = Boze.a((Object[])new Object[0]).a.iterator();
            int n = eU.e();
            while (true) {
                Module module;
                block16: {
                    block15: {
                        Module module2;
                        if (!iterator.hasNext()) {
                            return 1;
                        }
                        module = (Module)iterator.next();
                        try {
                            module2 = module;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw fg_.a((Exception)matchException);
                            }
                            catch (MatchException matchException2) {
                                try {
                                    throw fg_.a((Exception)matchException2);
                                }
                                catch (MatchException matchException3) {
                                    throw fg_.a((Exception)matchException3);
                                }
                            }
                        }
                        {
                            if (module2 != nL.x) break block15;
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = 344;
                        objectArray[0] = true;
                        module.i.b(objectArray);
                        continue;
                    }
                    try {
                        try {
                            if (module != nM.x) break block16;
                        }
                        catch (MatchException matchException) {
                            throw fg_.a((Exception)matchException);
                        }
                        Object[] objectArray = new Object[2];
                        objectArray[1] = 259;
                        objectArray[0] = true;
                        module.i.b(objectArray);
                        continue;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw fg_.a((Exception)matchException);
                        }
                        catch (MatchException matchException4) {
                            throw fg_.a((Exception)matchException4);
                        }
                    }
                }
                module.i.c(new Object[]{tl_.a(new Object[0])});
            }
        }));
        literalArgumentBuilder.then(fg_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg_.c>"}).executes(commandContext -> {
            long l = f ^ 0x677254703423L;
            Iterator iterator = Boze.a((Object[])new Object[0]).a.iterator();
            int n = eU.e();
            block0: while (iterator.hasNext()) {
                Module module = (Module)iterator.next();
                module.f = false;
                for (Option option : module.a(new Object[0])) {
                    option.c = false;
                    if (n != 0) continue block0;
                }
                if (n == 0) continue;
            }
            return 1;
        }));
        literalArgumentBuilder.then(fg_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg_.c>"}).executes(commandContext -> {
            long l = f ^ 0x7539B3907607L;
            Iterator iterator = Boze.a((Object[])new Object[0]).a.iterator();
            int n = eU.a();
            while (iterator.hasNext()) {
                Module module = (Module)iterator.next();
                module.o(new Object[]{true});
                if (n != 0) continue;
            }
            return 1;
        }));
        literalArgumentBuilder.then(fg_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg_.c>"}).executes(commandContext -> {
            block5: {
                long l = f ^ 0x8E5869818FFL;
                long l10 = l ^ 0x6BEA2A492AEAL;
                ModuleCategory[] moduleCategoryArray = nL.x.a(new Object[0]).iterator();
                int n = eU.e();
                while (moduleCategoryArray.hasNext()) {
                    Option option = (Option)moduleCategoryArray.next();
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    option.b(objectArray);
                    option.c(new Object[]{false});
                    if (n == 0) continue;
                }
                for (ModuleCategory moduleCategory : ModuleCategory.values()) {
                    try {
                        moduleCategory.extended = true;
                        moduleCategory.x = -1.0;
                        moduleCategory.y = -1.0;
                        moduleCategory.locked = true;
                        if (n == 0) {
                            continue;
                        }
                        break block5;
                    }
                    catch (MatchException matchException) {
                        throw fg_.a((Exception)matchException);
                    }
                }
                kb_.e = -1.0;
                kb_.f = -1.0;
                kb_.d = true;
                wo.j.init();
            }
            return 1;
        }));
        literalArgumentBuilder.then(fg_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg_.c>"}).executes(commandContext -> {
            kb_.e = -1.0;
            kb_.f = -1.0;
            kb_.d = true;
            wo.j.init();
            return 1;
        }));
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fL.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/fg_.c>";
        literalArgumentBuilder.then(fg_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg_.c>"}).then(fg_.a(objectArray2).executes(commandContext -> {
            long l = f ^ 0x450CE19A2C08L;
            long l10 = l ^ 0x8E0B870BEE7L;
            Object[] objectArray = new Object[2];
            objectArray[1] = "module";
            objectArray[0] = commandContext;
            Module module = fL.a(objectArray);
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = module;
            this.h(objectArray2);
            return 1;
        })));
        literalArgumentBuilder.then(fg_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg_.c>"}).executes(this::lambda$build$7));
        literalArgumentBuilder.then(fg_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg_.c>"}).executes(commandContext -> {
            block4: {
                long l;
                long l10 = l = f ^ 0x580273C10D4L;
                long l11 = l10 ^ 0x5ADEFCA0629BL;
                long l12 = l10 ^ 0x23652E8C7A8L;
                Iterator iterator = Boze.a((Object[])new Object[0]).a.iterator();
                int n = eU.a();
                while (iterator.hasNext()) {
                    Module module = (Module)iterator.next();
                    try {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = module;
                        objectArray[0] = l11;
                        this.i(objectArray);
                        if (n != 0) {
                            continue;
                        }
                        break block4;
                    }
                    catch (MatchException matchException) {
                        throw fg_.a((Exception)matchException);
                    }
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = new Object[0];
                objectArray[2] = "Reset all (highlight)visuals";
                objectArray[1] = "Reset";
                objectArray[0] = l12;
                ChatUtility.d(objectArray);
            }
            return 1;
        }));
        literalArgumentBuilder.then(fg_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg_.c>"}).executes(commandContext -> {
            block4: {
                long l;
                long l10 = l = f ^ 0x1C11B0B6CD39L;
                long l11 = l10 ^ 0x6CE15C630742L;
                long l12 = l10 ^ 0x1BA7C5621A45L;
                Iterator iterator = Boze.a((Object[])new Object[0]).a.iterator();
                int n = eU.e();
                while (iterator.hasNext()) {
                    Module module = (Module)iterator.next();
                    try {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = module;
                        objectArray[0] = l11;
                        this.j(objectArray);
                        if (n == 0) {
                            continue;
                        }
                        break block4;
                    }
                    catch (MatchException matchException) {
                        throw fg_.a((Exception)matchException);
                    }
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = new Object[0];
                objectArray[2] = "Reset all (highlight)main(default) settings";
                objectArray[1] = "Reset";
                objectArray[0] = l12;
                ChatUtility.d(objectArray);
            }
            return 1;
        }));
        literalArgumentBuilder.then(fg_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/fg_.c>"}).executes(commandContext -> {
            block4: {
                long l;
                long l10 = l = f ^ 0x207F42A3C095L;
                long l11 = l10 ^ 0xE70599C819CL;
                long l12 = l10 ^ 0x27C9377717E9L;
                Iterator iterator = Boze.a((Object[])new Object[0]).a.iterator();
                int n = eU.a();
                while (iterator.hasNext()) {
                    Module module = (Module)iterator.next();
                    try {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = module;
                        objectArray[0] = l11;
                        this.k(objectArray);
                        if (n != 0) {
                            continue;
                        }
                        break block4;
                    }
                    catch (MatchException matchException) {
                        throw fg_.a((Exception)matchException);
                    }
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = new Object[0];
                objectArray[2] = "Reset all (highlight)client(default) settings";
                objectArray[1] = "Reset";
                objectArray[0] = l12;
                ChatUtility.d(objectArray);
            }
            return 1;
        }));
        literalArgumentBuilder.executes(commandContext -> {
            block5: {
                long l = f ^ 0x4AB84B93B6E7L;
                long l10 = l ^ 0x75412792408L;
                ModuleCategory[] moduleCategoryArray = Boze.a((Object[])new Object[0]).a.iterator();
                int n = eU.a();
                while (moduleCategoryArray.hasNext()) {
                    Module module = (Module)moduleCategoryArray.next();
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l10;
                    objectArray[0] = module;
                    this.h(objectArray);
                    if (n != 0) continue;
                }
                for (ModuleCategory moduleCategory : ModuleCategory.values()) {
                    try {
                        moduleCategory.extended = true;
                        moduleCategory.x = -1.0;
                        moduleCategory.y = -1.0;
                        moduleCategory.locked = true;
                        if (n != 0) {
                            continue;
                        }
                        break block5;
                    }
                    catch (MatchException matchException) {
                        throw fg_.a((Exception)matchException);
                    }
                }
                wo.j.init();
            }
            return 1;
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g(Object[] objectArray) {
        long l;
        kf_ kf_2;
        long l10;
        block18: {
            l10 = (Long)objectArray[0];
            kf_2 = (kf_)objectArray[1];
            l = (l10 = f ^ l10) ^ 0x48E12244B34FL;
            CallSite callSite = StringDecryptor.a("r", (long)-5220550624925814978L, (long)l10);
            try {
                if (!(kf_2 instanceof kJ)) break block18;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = true;
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray2, (long)-5410124126157240689L, (long)l10);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = 0.0;
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray3, (long)-5419067158736085813L, (long)l10);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = 0.0;
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray4, (long)-5367131979394509608L, (long)l10);
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)new Object[]{2}, (long)-5433797034763141999L, (long)l10);
            return;
        }
        if (kf_2 instanceof kK) {
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l;
            objectArray5[0] = true;
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray5, (long)-5410124126157240689L, (long)l10);
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = 0.0;
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray6, (long)-5419067158736085813L, (long)l10);
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = 0.0;
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray7, (long)-5367131979394509608L, (long)l10);
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)new Object[]{1}, (long)-5433797034763141999L, (long)l10);
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)new Object[]{true}, (long)-5220608429386867907L, (long)l10);
            return;
        }
        if (kf_2 instanceof kM) {
            Object[] objectArray8 = new Object[2];
            objectArray8[1] = l;
            objectArray8[0] = true;
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray8, (long)-5410124126157240689L, (long)l10);
            Object[] objectArray9 = new Object[1];
            objectArray9[0] = 0.0;
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray9, (long)-5419067158736085813L, (long)l10);
            Object[] objectArray10 = new Object[1];
            objectArray10[0] = 0.0;
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray10, (long)-5367131979394509608L, (long)l10);
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)new Object[]{3}, (long)-5433797034763141999L, (long)l10);
            return;
        }
        if (kf_2 instanceof kG) {
            Object[] objectArray11 = new Object[2];
            objectArray11[1] = l;
            objectArray11[0] = true;
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray11, (long)-5410124126157240689L, (long)l10);
            Object[] objectArray12 = new Object[1];
            objectArray12[0] = 0.0;
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray12, (long)-5419067158736085813L, (long)l10);
            Object[] objectArray13 = new Object[1];
            objectArray13[0] = 0.0;
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray13, (long)-5367131979394509608L, (long)l10);
            StringDecryptor.a("\u00fd", (Object)kf_2, (Object)new Object[]{1}, (long)-5433797034763141999L, (long)l10);
            return;
        }
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = l;
        objectArray14[0] = false;
        StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray14, (long)-5410124126157240689L, (long)l10);
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5458788239216946976L, (long)l10) * 1.5 * hS.a;
        StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray15, (long)-5419067158736085813L, (long)l10);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = (double)StringDecryptor.a("r", (Object)new Object[0], (long)-5458788239216946976L, (long)l10) / 4.0 * hS.a;
        StringDecryptor.a("\u00fd", (Object)kf_2, (Object)objectArray16, (long)-5367131979394509608L, (long)l10);
        StringDecryptor.a("\u00fd", (Object)kf_2, (Object)new Object[]{1}, (long)-5433797034763141999L, (long)l10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void h(Object[] var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        long var11_7 = 0L;
        Object var13_8 = null;
        Object var14_10 = null;
        Object var14_9 = null;
        Object var15_11 = null;
        Object var16_12 = null;
        Object var17_13 = null;
        Object var18_14 = null;
        Object var19_15 = null;
        Object var2_2 = null;
        long var3_3 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block34: {
            var2_2 = (Module)var1_1[0];
            var3_3 = (Long)var1_1[1];
            v0 = var3_3 = fg_.f ^ var3_3;
            var5_4 = v0 ^ 72556004544709L;
            var7_5 = v0 ^ 129579987628726L;
            var9_6 = v0 ^ 58322677993524L;
            var11_7 = v0 ^ 20842857534276L;
            var13_8 = StringDecryptor.a("r", (long)-7570730787856998266L, (long)var3_3);
            try {
                var14_9 = StringDecryptor.a("\u00fd", (Object)var2_2, (Object)new Object[0], (long)-7739307678102352477L, (long)var3_3).iterator();
                while (var14_9.hasNext()) {
                    var15_11 = (Option)var14_9.next();
                    try {
                        v1 = new Object[1];
                        v1[0] = var11_7;
                        var15_11.b(v1);
                        v2 = new Object[1];
                        v2[0] = var7_5;
                        var17_13 = var15_11.a(v2).toString();
                        var18_14 = StringDecryptor.a("\u00fd", (Object)var2_2, (long)-7645888538811349116L, (long)var3_3);
                        var19_15 = var15_11.a;
                        System.out.println("Resetting setting " + var19_15 + " in " + (String)var18_14 + " to " + var17_13);
                        var15_11.c(new Object[]{false});
                    }
                    catch (Exception var16_12) {
                        System.out.println("Failed to reset setting " + var15_11.a + " in " + (String)StringDecryptor.a("\u00fd", (Object)var2_2, (long)-7645888538811349116L, (long)var3_3));
                    }
                }
                if (var2_2 != k9.x && var2_2 != k8.x && var2_2 != k6.x) {
                }
                // pseudo: GOTO lbl41
            }
            catch (Exception var14_10) {
                System.out.println("Failed to reset " + (String)StringDecryptor.a("\u00fd", (Object)var2_2, (long)-7645888538811349116L, (long)var3_3));
                return;
            }
            {
                block35: {
                    if (var2_2 != lb_.x) break block35;
lbl41:
                    // 2 sources

                    v3 = new Object[2];
                    v3[1] = var5_4;
                    v3[0] = true;
                    StringDecryptor.a("\u00fd", (Object)var2_2, (Object)v3, (long)-7538627920160054011L, (long)var3_3);
                    break block34;
                }
                v4 = new Object[2];
                v4[1] = var5_4;
                v4[0] = false;
                StringDecryptor.a("\u00fd", (Object)var2_2, (Object)v4, (long)-7538627920160054011L, (long)var3_3);
            }
        }
        System.out.println("Resetting " + (String)StringDecryptor.a("\u00fd", (Object)var2_2, (long)-7645888538811349116L, (long)var3_3) + " state set to " + (boolean)StringDecryptor.a("\u00fd", (Object)var2_2, (Object)new Object[0], (long)-7750509377068024339L, (long)var3_3));
        if (var2_2 == nL.x) {
            v5 = new Object[2];
            v5[1] = 344;
            v5[0] = true;
            var2_2.i.b(v5);
        } else if (var2_2 == nM.x) {
            v6 = new Object[2];
            v6[1] = 259;
            v6[0] = true;
            var2_2.i.b(v6);
        } else {
            var2_2.i.c(new Object[]{tl_.a(new Object[0])});
        }
        if (var2_2 instanceof kf_) {
            var14_9 = (kf_)var2_2;
            v7 = new Object[2];
            v7[1] = var14_9;
            v7[0] = var9_6;
            this.g(v7);
        }
        StringDecryptor.a("\u00fd", (Object)var2_2, (Object)new Object[]{false}, (long)-7581147509989645677L, (long)var3_3);
        StringDecryptor.a("\u00fd", (Object)var2_2, (Object)new Object[]{false}, (long)-7618922646360285127L, (long)var3_3);
        StringDecryptor.a("\u00fd", (Object)var2_2, (Object)new Object[]{true}, (long)-7520804427619981870L, (long)var3_3);
        StringDecryptor.a("\u00fd", (Object)var2_2, (Object)new Object[]{var2_2.c}, (long)-7534747804469054418L, (long)var3_3);
    }

    /*
     * Exception decompiling
     */
    private void i(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 3 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void j(Object[] var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v2 = new Object[0];
        Object var10_7 = null;
        Object var10_8 = null;
        Object var11_9 = null;
        Object var12_10 = null;
        Object var13_11 = null;
        Object var2_3 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        Object var9_6 = null;
        block19: {
            var3_2 = (Long)var1_1[0];
            var2_3 = (Module)var1_1[1];
            v0 = var3_2 = fg_.f ^ var3_2;
            var5_4 = v0 ^ 137309968123985L;
            var7_5 = v0 ^ 52675326626768L;
            var9_6 = StringDecryptor.a("r", (long)-3568151175916881902L, (long)var3_2);
            if (var2_3.h == p__.Visuals) return;
            if (var2_3.h == p__.Client) {
                return;
            }
            try {
                var10_7 = StringDecryptor.a("\u00fd", (Object)var2_3, (Object)new Object[0], (long)-3496808932264058389L, (long)var3_2);
                var11_9 = StringDecryptor.a("\u00fd", (Object)var2_3, (Object)new Object[0], (long)-3743536138137184969L, (long)var3_2).iterator();
lbl15:
                // 5 sources

                while (var11_9.hasNext()) {
                    var12_10 = (Option)var11_9.next();
                    if (var12_10 instanceof rY || var10_7.contains(var12_10)) continue;
                    // pseudo: GOTO lbl_1000
                }
                break block19;
            }
            catch (Exception var10_8) {
                System.out.println("Failed to reset main for " + (String)StringDecryptor.a("\u00fd", (Object)var2_3, (long)-3643299954684584176L, (long)var3_2));
                return;
            }
lbl_1000:
            // 1 sources

            {
                if (var12_10.g != null && var10_7.contains(var12_10.g) || var12_10.e != null && var10_7.contains(var12_10.e)) { /* pseudo: GOTO lbl15 */ }
            }
            try {
                v1 = new Object[1];
                v1[0] = var7_5;
                var12_10.b(v1);
                var12_10.c(new Object[]{false});
            }
            catch (Exception var13_11) {}
            // pseudo: GOTO lbl15
        }
        v2 = new Object[2];
        v2[1] = var5_4;
        v2[0] = false;
        StringDecryptor.a("\u00fd", (Object)var2_3, (Object)v2, (long)-3461767530790781551L, (long)var3_2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void k(Object[] var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v2 = new Object[0];
        Object[] v3 = new Object[0];
        Object var10_7 = null;
        Object var10_8 = null;
        Object var11_9 = null;
        Object var12_10 = null;
        Object var13_11 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        Object var9_6 = null;
        var2_2 = (Long)var1_1[0];
        var4_3 = (Module)var1_1[1];
        v0 = var2_2 = fg_.f ^ var2_2;
        var5_4 = v0 ^ 37512247853859L;
        var7_5 = v0 ^ 124346178420898L;
        var9_6 = StringDecryptor.a("r", (long)4974577181070881632L, (long)var2_2);
        StringDecryptor.a("\u00fd", (Object)var4_3, (Object)new Object[]{var4_3.c}, (long)4938567705753184200L, (long)var2_2);
        StringDecryptor.a("\u00fd", (Object)var4_3, (Object)new Object[]{true}, (long)4919865774913582644L, (long)var2_2);
        StringDecryptor.a("\u00fd", (Object)var4_3, (Object)new Object[]{false}, (long)5017649741984560095L, (long)var2_2);
        var4_3.o = false;
        try {
            if (var4_3.h != p__.Client) return;
            var10_7 = StringDecryptor.a("\u00fd", (Object)var4_3, (Object)new Object[0], (long)4902880894405470873L, (long)var2_2);
            var11_9 = StringDecryptor.a("\u00fd", (Object)var4_3, (Object)new Object[0], (long)5151580624407256645L, (long)var2_2).iterator();
lbl17:
            // 5 sources

            while (var11_9.hasNext()) {
                var12_10 = (Option)var11_9.next();
                if (var12_10 instanceof rY || var10_7.contains(var12_10)) continue;
                // pseudo: GOTO lbl_1000
            }
            // pseudo: GOTO lbl_1000
        }
        catch (Exception var10_8) {
            System.out.println("Failed to reset client for " + (String)StringDecryptor.a("\u00fd", (Object)var4_3, (long)5044659409989309538L, (long)var2_2));
            return;
        }
lbl_1000:
        // 1 sources

        {
            if (var12_10.g != null && var10_7.contains(var12_10.g) || var12_10.e != null && var10_7.contains(var12_10.e)) { /* pseudo: GOTO lbl17 */ }
        }
        try {
            v1 = new Object[1];
            v1[0] = var7_5;
            var12_10.b(v1);
            var12_10.c(new Object[]{false});
        }
        catch (Exception var13_11) {}
        // pseudo: GOTO lbl17
lbl_1000:
        // 1 sources

        {
            if (var4_3 != k9.x && var4_3 != k8.x && var4_3 != k6.x && var4_3 != lb_.x) {
                v2 = new Object[2];
                v2[1] = var5_4;
                v2[0] = false;
                StringDecryptor.a("\u00fd", (Object)var4_3, (Object)v2, (long)4937926762132764387L, (long)var2_2);
                return;
            }
            v3 = new Object[2];
            v3[1] = var5_4;
            v3[0] = true;
            StringDecryptor.a("\u00fd", (Object)var4_3, (Object)v3, (long)4937926762132764387L, (long)var2_2);
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$7(CommandContext var1_1) {
        var2_2 = fg_.f ^ 69021504481850L;
        var4_3 = var2_2 ^ 126624421591253L;
        var7_4 = Boze.a((Object[])new Object[0]).a.iterator();
        var6_5 = eU.e();
        while (true) {
            if (!var7_4.hasNext()) {
                return 1;
            }
            var8_6 = (Module)var7_4.next();
            try {
                v0 = var8_6;
            }
            catch (MatchException v1) {
                try {
                    throw fg_.a((Exception)v1);
                }
                catch (MatchException v2) {
                    throw fg_.a((Exception)v2);
                }
            }
            {
                if (v0 == nM.x) { /* pseudo: GOTO lbl43 */ }
            }
            try {
                v3 = var8_6.g;
                v4 = ModuleCategory.Hud;
            }
            catch (MatchException v5) {
                try {
                    throw fg_.a((Exception)v5);
                }
                catch (MatchException v6) {
                    throw fg_.a((Exception)v6);
                }
            }
            {
                if (v3 == v4) { /* pseudo: GOTO lbl43 */ }
            }
            try {
                if (var8_6.g != ModuleCategory.Graph) continue;
lbl43:
                // 3 sources

                v7 = new Object[2];
                v7[1] = var4_3;
                v7[0] = var8_6;
                this.h(v7);
            }
            catch (MatchException v8) {
                throw fg_.a((Exception)v8);
            }
        }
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

