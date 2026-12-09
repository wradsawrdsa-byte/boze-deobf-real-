/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.b8;
import dev.boze.client.ci_;
import dev.boze.client.gt_;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.r2;
import dev.boze.client.rq_;
import dev.boze.client.sH;
import dev.boze.client.tP;
import dev.boze.client.tr_;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mV
extends Module {
    public static final mV x;
    private final rq_ y;
    private final ModeOption z;
    private final BooleanOption A;
    private final IntOption B;
    private final BooleanOption C;
    private final BooleanOption D;
    private final BooleanOption E;
    private BlockPos F;
    private boolean G;
    private boolean H;
    private final HashMap I;
    private static final long J;
    private static final Map M;

    public mV() {
        long l;
        long l10 = l = J ^ 0x58788CE5182BL;
        long l11 = l10 ^ 0x493D928F160DL;
        long l12 = l10 ^ 0xB78B0BCCD1DL;
        long l13 = l10 ^ 0x204A6842CC10L;
        int n = (int)(l13 >>> 32);
        int n10 = (int)(l13 << 32 >>> 48);
        int n11 = (int)(l13 << 48 >>> 48);
        super("SmartMiner", "Automatically mines and mends tools", ModuleCategory.Misc, l12);
        this.y = new rq_("Blocks", "Blocks to mine");
        this.z = new ModeOption("WhenDone", ci_.Logout, "What to do when inventory is full");
        this.A = new BooleanOption("Repair", true, "Automatically mend tools");
        this.B = new IntOption(n, (short)n10, "Durability", 30, (char)n11, 1, 90, 1, "Durability at which to start repairing tools", this.A);
        this.C = new BooleanOption("Coal", true, l11, "Mine coal ore to mend tools", (Option)this.A);
        this.D = new BooleanOption("Redstone", true, l11, "Mine redstone ore to mend tools", (Option)this.A);
        this.E = new BooleanOption("NetherQuartz", true, l11, "Mine quartz ore to mend tools", (Option)this.A);
        this.F = null;
        this.I = new HashMap();
        this.y.q = false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        long l12;
        block7: {
            l12 = (Long)objectArray[0];
            long l13 = l12;
            l11 = l13 ^ 0x3D997572FDFCL;
            l10 = l13 ^ 0x1218FEAFB13FL;
            long l14 = l13 ^ 0x372C5198B56EL;
            l = l13 ^ 0x35B0A8D23130L;
            CallSite callSite = StringDecryptor.a("r", (long)-511214563244721464L, (long)l12);
            Object object = sH.a();
            if (callSite == null) return;
            try {
                if (object) break block7;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = new Object[0];
            objectArray2[2] = "Baritone is required for SmartMiner.";
            objectArray2[1] = StringDecryptor.a("\u00fd", (Object)this, (long)-514214624431101251L, (long)l12);
            objectArray2[0] = l14;
            ChatUtility.g(objectArray2);
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l11;
            objectArray3[0] = false;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l12);
            return;
        }
        if (mV.l.player == null) {
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l11;
            objectArray4[0] = false;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-407551864203720644L, (long)l12);
            return;
        }
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l;
        this.G = sH.g(objectArray5);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l10;
        objectArray6[0] = true;
        sH.h(objectArray6);
        this.F = mV.l.player.blockPosition();
        this.H = false;
    }

    @Override
    public void l() {
        long l;
        long l10;
        block2: {
            long l11;
            long l12 = l11 = J ^ 0x50464B92157AL;
            l10 = l12 ^ 0x5D4B1C4D65DCL;
            l = l12 ^ 0x5711B5A74F69L;
            String string = b8.b();
            try {
                if (sH.a()) break block2;
            }
            catch (MatchException matchException) {
                throw mV.a((Exception)matchException);
            }
            return;
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        sH.c(objectArray);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = this.G;
        sH.h(objectArray2);
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    private void a(gt_ var1_1) {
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = J ^ l) ^ 0x15B978FEFCBCL;
        int n = (int)(l10 >>> 32);
        int n10 = (int)(l10 << 32 >>> 48);
        int n11 = (int)(l10 << 48 >>> 48);
        Predicate<ItemStack> predicate = itemStack -> {
            boolean bl;
            long l = J ^ 0xE727E1FEA0FL;
            long l10 = l ^ 0x28D290E46D90L;
            String string = b8.b();
            try {
                bl = itemStack.is(ItemTags.PICKAXES);
            }
            catch (MatchException matchException) {
                try {
                    throw mV.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw mV.a((Exception)matchException2);
                }
            }
            {
                if (!bl) return false;
            }
            try {
                try {
                    if (this.A.a() == false) return true;
                }
                catch (MatchException matchException) {
                    throw mV.a((Exception)matchException);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw mV.a((Exception)matchException);
                }
                catch (MatchException matchException3) {
                    try {
                        throw mV.a((Exception)matchException3);
                    }
                    catch (MatchException matchException4) {
                        throw mV.a((Exception)matchException4);
                    }
                }
            }
            {
                Object[] objectArray = new Object[3];
                objectArray[2] = Enchantments.MENDING;
                objectArray[1] = itemStack;
                objectArray[0] = l10;
                if (!tP.b(objectArray)) return false;
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = Enchantments.SILK_TOUCH;
            objectArray[1] = itemStack;
            objectArray[0] = l10;
            try {
                if (tP.b(objectArray)) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw mV.a((Exception)matchException);
            }
        };
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = (int)((char)n11);
        objectArray2[2] = n10;
        objectArray2[1] = n;
        objectArray2[0] = predicate;
        int n12 = tr_.c(objectArray2);
        CallSite callSite = StringDecryptor.a("r", (long)2251473603356286225L, (long)l);
        int n13 = n12;
        if (callSite == null) return n13 != 0;
        try {
            if (n13 == -1) return 0 != 0;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        int n14 = n12;
        if (n14 == mV.l.player.getInventory().getSelectedSlot()) return true;
        r2.a = n12;
        mV.l.player.getInventory().setSelectedSlot(n12);
        ((ClientPlayerInteractionManagerAccessor)((Object)mV.l.gameMode)).callEnsureHasSentCarriedItem();
        return true;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = J ^ l;
        long l11 = l10 ^ 0xC95DF66F4FFL;
        long l12 = l10 ^ 0x5C697B5C5B1EL;
        ArrayList<Block> arrayList = new ArrayList<Block>();
        CallSite callSite = StringDecryptor.a("r", (long)4067745775442164316L, (long)l);
        int n = this.C.a().booleanValue();
        if (callSite != null) {
            block19: {
                try {
                    if (n == 0) break block19;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                arrayList.add(Blocks.COAL_ORE);
            }
            n = this.D.a().booleanValue();
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 != null) {
                block20: {
                    try {
                        if (n == 0) break block20;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    arrayList.add(Blocks.REDSTONE_ORE);
                }
                n = this.E.a().booleanValue() ? 1 : 0;
            }
            callSite2 = callSite;
        }
        if (callSite2 != null) {
            block21: {
                try {
                    if (n == 0) break block21;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                arrayList.add(Blocks.NETHER_QUARTZ_ORE);
            }
            n = arrayList.size();
        }
        Block[] blockArray = new Block[n];
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        sH.c(objectArray2);
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = arrayList.toArray(blockArray);
        objectArray3[0] = l11;
        sH.g(objectArray3);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private boolean c(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                long l10 = (l = J ^ l) ^ 0x1043F16276BBL;
                CallSite callSite = StringDecryptor.a("r", (long)-161094439903707156L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                bl = sH.d(objectArray2);
                if (callSite == null) break block2;
                if (bl) break block3;
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    private boolean d(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                long l10 = (l = J ^ l) ^ 0x624F1D414D91L;
                int n = (int)(l10 >>> 48);
                int n10 = (int)(l10 << 16 >>> 48);
                int n11 = (int)(l10 << 32 >>> 32);
                CallSite callSite = StringDecryptor.a("r", (long)4975781834389587746L, (long)l);
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = n11;
                objectArray2[1] = (int)((short)n10);
                objectArray2[0] = (int)((char)n);
                bl = sH.e(objectArray2);
                if (callSite == null) break block2;
                if (bl) break block3;
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] var1_1) {
        Object[] v0 = new Object[0];
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_5 = null;
        Object var7_4 = null;
        Object var8_6 = null;
        Object var9_7 = null;
        Object var9_8 = null;
        block23: {
            var2_2 = (Long)var1_1[0];
            var4_3 = (var2_2 = mV.J ^ var2_2) ^ 108901290836200L;
            var7_4 = new StringBuilder();
            var6_5 = StringDecryptor.a("r", (long)-5116451898112083247L, (long)var2_2);
            block15: for (Block var9_7 : this.y.a(new Object[0])) {
                do {
                    if (var2_2 >= 0L) {
                        v0 = new Object[2];
                        v0[1] = var9_7;
                        v0[0] = var4_3;
                        v1 = var7_4.append((String)StringDecryptor.a("\u00fd", (Object)this, (Object)v0, (long)-5132432343435294481L, (long)var2_2));
                        if (var6_5 == null) break block23;
                    }
                    if (var6_5 != null) continue block15;
                } while (var2_2 <= 0L);
            }
            v1 = var7_4;
        }
        var8_6 = v1.toString();
        var9_8 = 0;
        do {
            block26: {
                block24: {
                    block25: {
                        if (var9_8 > false) return true;
                        var10_9 = mV.l.player.getInventory().getItem(var9_8);
                        v2 = var10_9.isEmpty();
                        v3 = var6_5;
                        if (var2_2 < 0L) { /* pseudo: GOTO lbl31 */ }
                        if (v3 == null) return v2;
                        try {
                            v3 = var6_5;
lbl31:
                            // 2 sources

                            if (var2_2 < 0L) break block24;
                            if (v3 == null) break block25;
                        }
                        catch (MatchException v4) {
                            throw v4;
                        }
                        catch (MatchException v5) {
                            throw v5;
                        }
                        if (v2) {
                            return false;
                        }
                        v7 = var10_9.getCount();
                    }
                    v3 = var6_5;
                }
                if (var2_2 > 0L) {
                    if (v3 != null) {
                        try {
                            if (v7 >= var10_9.getMaxStackSize()) break block26;
                        }
                        catch (MatchException v8) {
                            throw v8;
                        }
                        catch (MatchException v9) {
                            throw v9;
                        }
                        v7 = (int)var8_6.contains(var10_9.getItem().builtInRegistryHolder().unwrapKey().get().identifier().getPath());
                    }
                    v3 = var6_5;
                }
                if (v3 == null) return (boolean)v7;
                if (v7 != 0) {
                    return (boolean)0;
                }
            }
            ++var9_8;
        } while (var6_5 != null);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        J = 40438977402106L;
        M = new HashMap(13);
        x = new mV();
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

