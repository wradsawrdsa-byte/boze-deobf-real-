/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.TravelEvent;
import dev.boze.client.fV;
import dev.boze.client.gF;
import dev.boze.client.gf_;
import dev.boze.client.hb_;
import dev.boze.client.mixin.LivingEntityAccessor;
import dev.boze.client.nA;
import dev.boze.client.pA;
import dev.boze.client.r1;
import dev.boze.client.s_;
import dev.boze.client.uZ;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pB
extends pA {
    private int b = 0;
    private double c = 0.0;
    private double d = 0.0;
    private int e = 0;
    private double f = 0.0;
    private long g = 0L;
    private double h;
    private static final long i = 101376772955955L;
    private static final Map n = new HashMap(13);
    private static final long o;

    public pB(nA nA2, long l) {
        super(nA2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            long l10 = l;
            long l11 = l10 ^ 0x7482B8F779DAL;
            long l12 = l10 ^ 0x444DDE9571C5L;
            this.b = 4;
            CallSite callSite = StringDecryptor.a("r", (long)-5501999434920545858L, (long)l);
            pB pB2 = this;
            double d = 0.0;
            if (callSite == null) {
                try {
                    pB2.d = d;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    if (!r1.a(objectArray2)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                pB2 = this;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                d = s_.a(objectArray3);
            }
            pB2.c = d;
        }
    }

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x3EF1CED5EA3BL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.a;
        objectArray2[0] = l10;
        uZ.b(objectArray2);
    }

    /*
     * Exception decompiling
     */
    @Override
    public void c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [78[CATCHBLOCK]], but top level block is 4[TRYBLOCK]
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
    @Override
    public void d(Object[] objectArray) {
        long l;
        block16: {
            nA nA2;
            long l10;
            long l11;
            block15: {
                l = (Long)objectArray[0];
                gf_ gf_2 = (gf_)objectArray[1];
                long l12 = l;
                l11 = l12 ^ 0x27568F7BADE0L;
                long l13 = l12 ^ 0x372A6B0ABA70L;
                l10 = l12 ^ 0x5365D2C8818EL;
                CallSite callSite = StringDecryptor.a("r", (long)8323387219902984600L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l13;
                try {
                    if (s_.m(objectArray2)) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.c = 0.0;
                pB.l.player.setDeltaMovement(0.0, pB.l.player.getDeltaMovement().y, 0.0);
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = this.a;
                objectArray3[0] = l11;
                uZ.b(objectArray3);
                break block16;
            }
            try {
                nA2 = this.a;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (nA2.B.a().booleanValue()) {
                Object[] objectArray4 = new Object[4];
                objectArray4[3] = l10;
                objectArray4[2] = this.a.C.a(new Object[0]) + 5.0E-4;
                objectArray4[1] = 69;
                objectArray4[0] = this.a;
                uZ.a(objectArray4);
            } else {
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = this.a;
                objectArray5[0] = l11;
                uZ.b(objectArray5);
            }
        }
        double d = pB.l.player.getX() - pB.l.player.xo;
        double d9 = pB.l.player.getZ() - pB.l.player.zo;
        this.d = Math.sqrt(d * d + d9 * d9);
        if (StringDecryptor.a("r", (long)8131431681714651756L, (long)l) != false) return;
        StringDecryptor.a("r", "WSRQmc", (long)8193403834784088647L, (long)l);
    }

    @Override
    public void e(Object[] objectArray) {
        fV fV2 = (fV)objectArray[0];
    }

    @Override
    public void g(Object[] objectArray) {
        hb_ hb_2 = (hb_)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    @Override
    public void f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        TravelEvent travelEvent = (TravelEvent)objectArray[1];
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void h(Object[] objectArray) {
        gF gF2 = (gF)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l;
        long l11 = l10 ^ 0x150066001B71L;
        long l12 = l10 ^ 0x5E496990E293L;
        CallSite callSite = StringDecryptor.a("r", (long)-3277566398672580455L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3404772534598043647L, (long)l);
        if (callSite == null) {
            try {
                if (object == false) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            object = s_.m(objectArray3);
        }
        if (object == false) return;
        gF2.f = true;
        pB.l.player.setSprinting(true);
        ((LivingEntityAccessor)((Object)pB.l.player)).setJumpCooldown(0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = i ^ 0x6516A234ADF9L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -5692996016884711794L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                o = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

