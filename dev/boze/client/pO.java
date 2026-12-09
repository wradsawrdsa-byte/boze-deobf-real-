/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.n3;
import dev.boze.client.qh_;
import dev.boze.client.t_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.joml.Vector3d;

public class pO {
    public final List a;
    private final List b;
    private final Vector3d c;
    public final Timer d;
    public BlockHitResult e;
    public Entity f;
    public int g;
    public final n3 h;
    private static final long i = 8500217759549L;
    private static final long j;

    public pO(n3 n32) {
        n3 n33 = n32;
        Objects.requireNonNull(n33);
        this.h = n33;
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = new Vector3d();
        this.d = new Timer();
        this.g = -1;
    }

    public void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            l = i ^ l;
            Iterator iterator = this.a.iterator();
            CallSite callSite = StringDecryptor.a("r", (long)-3908041361061276257L, (long)l);
            block2: while (iterator.hasNext()) {
                Vector3d vector3d = (Vector3d)iterator.next();
                this.h.Y.a(new Object[]{vector3d});
                do {
                    CallSite callSite2 = callSite;
                    if (l >= 0L) {
                        if (callSite2 != false) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 == false) continue block2;
                } while (l < 0L);
                break;
            }
            this.a.clear();
            this.b.clear();
            this.e = null;
            this.f = null;
            this.g = -1;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l10;
        long l11;
        long l12;
        block23: {
            Vector3d vector3d;
            long l13;
            block24: {
                block21: {
                    l12 = (Long)objectArray[0];
                    boolean bl = (Boolean)objectArray[1];
                    long l14 = l12 = i ^ l12;
                    long l15 = l14 ^ 0x393123EFCC7BL;
                    l11 = l14 ^ 0x75A036227B6CL;
                    l13 = l14 ^ 0x129BABE4D8D5L;
                    l10 = l14 ^ 0x7F02EA7D6556L;
                    l = l14 ^ 0x686BF0F4A898L;
                    CallSite callSite2 = StringDecryptor.a("r", (long)-7372510951492368909L, (long)l12);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-7205840882778071899L, (long)l12);
                    callSite = callSite2;
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l15;
                    vector3d = ((Vector3d)this.h.Y.a(objectArray3)).set(this.h.X.d);
                    if (callSite == false) {
                        try {
                            if (!bl) break block21;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = qh_.e.subtract(vector3d.x, vector3d.y, vector3d.z);
                        objectArray4[0] = this.c;
                        t_.a(objectArray4);
                    }
                    if (l12 <= 0L) break block23;
                    if (callSite == false) break block24;
                }
                this.c.set(0.0, 0.0, 0.0);
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = vector3d;
            objectArray5[0] = l13;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-7410143732425168756L, (long)l12);
        }
        long l16 = System.nanoTime();
        while (System.nanoTime() - l16 < j) {
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l;
            HitResult hitResult = this.h.X.a(objectArray6);
            CallSite callSite3 = callSite;
            if (l12 > 0L) {
                if (callSite3 == false) {
                    block22: {
                        try {
                            if (hitResult == null) break block22;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray7 = new Object[2];
                        objectArray7[1] = l11;
                        objectArray7[0] = hitResult;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-7350443038040486926L, (long)l12);
                        if (callSite == false) break;
                    }
                    Object[] objectArray8 = new Object[1];
                    objectArray8[0] = l10;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-7205840882778071899L, (long)l12);
                }
                callSite3 = callSite;
            }
            if (callSite3 == false) continue;
        }
    }

    private void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = i ^ l) ^ 0x4188D5E76E10L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        this.a.add(((Vector3d)this.h.Y.a(objectArray2)).set(this.h.X.d));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Vector3d vector3d = (Vector3d)objectArray[1];
        l = i ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-8770899390877410789L, (long)l);
        this.a.add(vector3d);
        CallSite callSite2 = callSite;
        boolean bl = this.h.L.a();
        if (callSite2 != false) return;
        try {
            if (!bl) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        bl = this.b.add(System.currentTimeMillis());
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] objectArray) {
        HitResult hitResult = (HitResult)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = i ^ l) ^ 0x4B2A09B8702AL;
        CallSite callSite = StringDecryptor.a("r", (long)2737878798854355362L, (long)l);
        HitResult.Type type = hitResult.getType();
        HitResult.Type type2 = HitResult.Type.BLOCK;
        if (callSite == false) {
            block8: {
                try {
                    if (type != type2) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.e = (BlockHitResult)hitResult;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = hitResult.getLocation();
                objectArray3[0] = (Vector3d)this.h.Y.a(objectArray2);
                this.a.add(t_.a(objectArray3));
                return;
            }
            type = hitResult.getType();
            type2 = HitResult.Type.ENTITY;
        }
        if (type != type2) return;
        this.f = ((EntityHitResult)hitResult).getEntity();
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = hitResult.getLocation();
        objectArray5[0] = (Vector3d)this.h.Y.a(objectArray4);
        this.a.add(t_.a(objectArray5).add(0.0, this.f.getBbHeight() / 2.0f, 0.0));
    }

    /*
     * Exception decompiling
     */
    public void f(Object[] var1_1) {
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
     * Enabled aggressive block sorting
     */
    static {
        long l = i ^ 0x1EB8E1081BDCL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 7922315010723759977L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                j = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

