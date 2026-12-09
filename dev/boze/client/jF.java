/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.internal.interfaces.IInventory;
import dev.boze.api.utility.interaction.SwapType;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.ke_;
import dev.boze.client.tB;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;

public class jF
implements IInventory,
MinecraftAccess {
    private static final Module a;
    private static final long b;
    private static final Map e;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public int find(Predicate predicate) {
        LocalPlayer localPlayer;
        long l = b ^ 0x22B983987E0AL;
        String[] stringArray = ModuleRegistry.b();
        try {
            localPlayer = jF.l.player;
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
            if (localPlayer == null) return -1;
        }
        try {
            if (jF.l.player.getInventory() == null) {
                return -1;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        int n = 0;
        while (n < jF.l.player.getInventory().getContainerSize()) {
            block16: {
                boolean bl;
                ItemStack itemStack = jF.l.player.getInventory().getItem(n);
                try {
                    try {
                        bl = predicate.test(itemStack);
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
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
                {
                    if (!bl) break block16;
                    return n;
                }
            }
            ++n;
        }
        return -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public int findInHotbar(Predicate predicate) {
        block21: {
            boolean bl;
            LocalPlayer localPlayer;
            long l = b ^ 0x1483D84E2375L;
            String[] stringArray = ModuleRegistry.b();
            try {
                localPlayer = jF.l.player;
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
                if (localPlayer == null) return -1;
            }
            try {
                if (jF.l.player.getInventory() == null) {
                    return -1;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                bl = predicate.test(jF.l.player.getMainHandItem());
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
                if (!bl) break block21;
                return jF.l.player.getInventory().getSelectedSlot();
            }
        }
        int n = 0;
        while (n <= 8) {
            block22: {
                boolean bl;
                ItemStack itemStack = jF.l.player.getInventory().getItem(n);
                try {
                    try {
                        bl = predicate.test(itemStack);
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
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
                {
                    if (!bl) break block22;
                    return n;
                }
            }
            ++n;
        }
        return -1;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean swapToSlot(int var1_1, SwapType var2_2) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 1[SWITCH]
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

    @Override
    public void swapBack() {
        long l = b ^ 0x1609C13F470BL;
        long l10 = l ^ 0x248ABA682257L;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = a;
        tB.i(objectArray);
    }

    static {
        b = 45055131143778L;
        e = new HashMap(13);
        a = new ke_();
    }
}

