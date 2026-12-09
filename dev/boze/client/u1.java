/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class u1
implements MinecraftAccess {
    private static final long a = 89679145316196L;

    /*
     * Exception decompiling
     */
    public static AABB a(Object[] var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [19[CATCHBLOCK], 18[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static AABB b(Object[] objectArray) {
        VoxelShape voxelShape;
        AABB aABB;
        BlockPos blockPos;
        block5: {
            VoxelShape voxelShape2;
            block6: {
                blockPos = (BlockPos)objectArray[0];
                long l = (Long)objectArray[1];
                l = a ^ l;
                voxelShape2 = u1.l.level.getBlockState(blockPos).getShape(u1.l.level, blockPos);
                aABB = new AABB(blockPos);
                CallSite callSite = StringDecryptor.a("r", (long)8356022376951793179L, (long)l);
                try {
                    voxelShape = voxelShape2;
                    if (callSite == null) break block5;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)8151626529865869095L, (long)l);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)8151626529865869095L, (long)l);
                    }
                }
                if (!voxelShape.isEmpty()) break block6;
                return aABB;
            }
            voxelShape = voxelShape2;
        }
        AABB aABB2 = voxelShape.bounds().move(blockPos.getX(), blockPos.getY(), blockPos.getZ());
        return new AABB(Math.max(aABB2.minX, aABB.minX), Math.max(aABB2.minY, aABB.minY), Math.max(aABB2.minZ, aABB.minZ), Math.min(aABB2.maxX, aABB.maxX), Math.min(aABB2.maxY, aABB.maxY), Math.min(aABB2.maxZ, aABB.maxZ));
    }

    /*
     * Exception decompiling
     */
    public static AABB c(Object[] var0) {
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

    public static AABB d(Object[] objectArray) {
        AABB aABB;
        block2: {
            BlockPos blockPos = (BlockPos)objectArray[0];
            long l = (Long)objectArray[1];
            l = a ^ l;
            VoxelShape voxelShape = u1.l.level.getBlockState(blockPos).getCollisionShape(u1.l.level, blockPos).move(blockPos.getX(), blockPos.getY(), blockPos.getZ());
            AABB aABB2 = new AABB(blockPos);
            CallSite callSite = StringDecryptor.a("r", (long)-4963634697203249424L, (long)l);
            for (AABB aABB3 : voxelShape.toAabbs()) {
                double d = Math.max(aABB3.minX, aABB2.minX);
                double d9 = Math.max(aABB3.minY, aABB2.minY);
                double d10 = Math.max(aABB3.minZ, aABB2.minZ);
                double d11 = Math.min(aABB3.maxX, aABB2.maxX);
                double d12 = Math.min(aABB3.maxY, aABB2.maxY);
                double d13 = Math.min(aABB3.maxZ, aABB2.maxZ);
                aABB = new AABB(d, d9, d10, d11, d12, d13);
                if (callSite != null) {
                    aABB2 = aABB;
                    continue;
                }
                break block2;
            }
            aABB = aABB2;
        }
        return aABB;
    }
    // removed duplicate method

    // removed duplicate method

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

