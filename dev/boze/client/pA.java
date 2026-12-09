/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.nA;
import java.lang.invoke.CallSite;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public abstract class pA
implements MinecraftAccess {
    public final nA a;
    private static final long m = 36812857682067L;

    public pA(nA nA2) {
        this.a = nA2;
    }

    public abstract void a(Object[] var1);

    public abstract void b(Object[] var1);

    public abstract void c(Object[] var1);

    public abstract void d(Object[] var1);

    public abstract void e(Object[] var1);

    public abstract void f(Object[] var1);

    public abstract void g(Object[] var1);

    public abstract void h(Object[] var1);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public double a(Object[] objectArray) {
        MobEffectInstance mobEffectInstance;
        double d;
        block8: {
            MobEffectInstance mobEffectInstance2;
            block7: {
                d = (Double)objectArray[0];
                long l = (Long)objectArray[1];
                l = m ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)8972496158161436318L, (long)l);
                LocalPlayer localPlayer = pA.l.player;
                Holder<MobEffect> holder = MobEffects.JUMP_BOOST;
                if (callSite == null) {
                    try {
                        if (!localPlayer.hasEffect(holder)) break block7;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    localPlayer = pA.l.player;
                    holder = MobEffects.JUMP_BOOST;
                }
                mobEffectInstance2 = localPlayer.getEffect(holder);
                break block8;
            }
            mobEffectInstance2 = mobEffectInstance = null;
        }
        if (mobEffectInstance != null) {
            d += (double)((float)(mobEffectInstance.getAmplifier() + 1) * 0.1f);
        }
        return d;
    }

    // removed duplicate method

    /*
     * Exception decompiling
     */
    public boolean b(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [19[CATCHBLOCK]], but top level block is 2[TRYBLOCK]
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
}

