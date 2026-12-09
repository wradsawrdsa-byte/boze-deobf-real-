/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.sB;
import dev.boze.client.tX;
import dev.boze.client.u1;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class sv_
implements sB {
    public static final sv_ a;
    private double b = 4.5;
    private static final long c;

    private sv_() {
    }

    public void a(Object[] objectArray) {
        double d = (Double)objectArray[0];
        this.b = d;
    }

    @Override
    public BlockHitResult b(Object[] objectArray) {
        ArrayList arrayList = (ArrayList)objectArray[0];
        long l = (Long)objectArray[1];
        AABB aABB = this.a(new Object[0]);
        BlockHitResult blockHitResult = null;
        double d = Double.MAX_VALUE;
        Iterator iterator = arrayList.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-7196235142094287131L, (long)l);
        while (iterator.hasNext()) {
            BlockHitResult blockHitResult2 = (BlockHitResult)iterator.next();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = aABB;
            objectArray2[0] = blockHitResult2.getLocation();
            double d9 = tX.a(objectArray2);
            if (!(d9 < d)) continue;
            blockHitResult = blockHitResult2;
            d = d9;
        }
        return blockHitResult;
    }

    @Override
    public BlockHitResult c(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        Direction direction = (Direction)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l;
        long l11 = l10 ^ 0xB180A98CF8FL;
        long l12 = l10 ^ 0xBE5EA8699D4L;
        long l13 = l10 ^ 0x10DEE7ADF09EL;
        AABB aABB = this.a(new Object[0]);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = direction;
        objectArray2[1] = l11;
        objectArray2[0] = blockPos;
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l13;
        objectArray3[1] = u1.c(objectArray2);
        objectArray3[0] = aABB;
        Vec3 vec3 = tX.b(objectArray3);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = aABB;
        objectArray4[0] = vec3;
        double d = tX.a(objectArray4);
        if (d <= this.b) {
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l12;
            objectArray5[0] = blockPos;
            AABB aABB2 = u1.d(objectArray5);
            return new BlockHitResult(vec3, direction, blockPos, aABB2.intersects(aABB));
        }
        return null;
    }

    /*
     * Exception decompiling
     */
    @Override
    public boolean l(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [20[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean m(Object[] objectArray) {
        double d;
        block32: {
            AABB aABB = (AABB)objectArray[0];
            AABB aABB2 = (AABB)objectArray[1];
            long l = (Long)objectArray[2];
            l = c ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)4582074071677807954L, (long)l);
            double d9 = aABB2.maxX - 1.0E-6 - aABB.minX;
            d = d9 == 0.0 ? 0 : (d9 > 0.0 ? 1 : -1);
            if (callSite != false) {
                try {
                    if (d <= 0) break block32;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d10 = aABB2.minX + 1.0E-6 - aABB.maxX;
                d = d10 == 0.0 ? 0 : (d10 < 0.0 ? -1 : 1);
            }
            if (callSite != false) {
                try {
                    if (d >= 0) break block32;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d11 = aABB2.maxY - 1.0E-6 - aABB.minY;
                d = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
            }
            if (callSite != false) {
                try {
                    if (d <= 0) break block32;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d12 = aABB2.minY + 1.0E-6 - aABB.maxY;
                d = d12 == 0.0 ? 0 : (d12 < 0.0 ? -1 : 1);
            }
            if (callSite != false) {
                try {
                    if (d >= 0) break block32;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d13 = aABB2.maxZ - 1.0E-6 - aABB.minZ;
                d = d13 == 0.0 ? 0 : (d13 > 0.0 ? 1 : -1);
            }
            if (callSite != false) {
                try {
                    if (d <= 0) break block32;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d14 = aABB2.minZ + 1.0E-6 - aABB.maxZ;
                d = d14 == 0.0 ? 0 : (d14 < 0.0 ? -1 : 1);
            }
            if (callSite == false) return (boolean)d;
            if (d < 0) {
                d = 1.0;
                return (boolean)d;
            }
        }
        d = 0.0;
        return (boolean)d;
    }

    // removed duplicate method

    static {
        c = 109517959800884L;
        a = new sv_();
    }
}

