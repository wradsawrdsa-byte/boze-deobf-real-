/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.gT;
import dev.boze.client.nY;
import dev.boze.client.qX;
import dev.boze.client.qk_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.uX;
import it.unimi.dsi.fastutil.doubles.DoubleArrayList;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nW
extends Module {
    public static final nW x;
    private final DoubleOption y;
    private final DoubleOption z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final rt_ C;
    private final uX D;
    private static final double E;
    private static final BlockPos.MutableBlockPos F;
    private static final long G;
    private static final Map J;
    private static final long K;

    private nW() {
        long l;
        long l10 = l = G ^ 0xAAFA3CE54DEL;
        long l11 = l10 ^ 0x5B91C6EF5935L;
        long l12 = l11 >>> 8;
        int n = (int)(l11 << 56 >>> 56);
        long l13 = l10 ^ 0x4CFB8B36A26L;
        super("ReachCircles", "Draws reach circles around entities", ModuleCategory.Render, l13);
        this.y = new DoubleOption("Reach", 3.0, 1.0, 10.0, 0.1, "Reach distance");
        this.z = new DoubleOption("Range", 10.0, 1.0, 100.0, 0.1, "Range to render reach circles");
        this.A = new BooleanOption("RayTrace", true, "Wraps the circle around solid blocks instead of clipping through them\n");
        this.B = new BooleanOption("Shader", false, "Apply line bloom effect\nThickness in Shader module controls bloom strength\n");
        this.C = new rt_("Color", qx_.j, "Color of the reach circles");
        this.D = new uX(l12, true, (byte)n);
        this.D.f.d(new Object[]{() -> true});
        this.C.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gT gT2) {
        qk_ qk_2;
        long l;
        long l10;
        long l11;
        block22: {
            boolean bl;
            long l12;
            long l13 = l12 = G ^ 0x65278F8FD6E0L;
            l11 = l13 ^ 0x3C34659B90B3L;
            l10 = l13 ^ 0x1EF9EE0B7B10L;
            long l14 = l13 ^ 0x72CC2B96C9BL;
            l = l13 ^ 0x60B87B8AC36EL;
            long l15 = l13 ^ 0x166A855BD7FFL;
            qk_2 = null;
            int n = di_.b();
            try {
                bl = this.B.a();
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
                if (!bl) break block22;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l15;
            objectArray[0] = (int)nY.x.I.a(new Object[0]);
            qX.e(objectArray);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l14;
            qk_2 = qX.a(objectArray2);
        }
        Iterator<Entity> iterator = nW.l.level.entitiesForRendering().iterator();
        while (true) {
            double d;
            double d9;
            double d10;
            block23: {
                nW nW2;
                double d11;
                double d12;
                if (!iterator.hasNext()) {
                    return;
                }
                Entity entity = iterator.next();
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = entity;
                    objectArray[0] = l;
                    if (!this.D.b(objectArray)) {
                        continue;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                double d13 = nW.l.player.position().distanceTo(entity.position());
                try {
                    d12 = d13;
                    d11 = this.z.a(new Object[0]);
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
                    if (d12 > d11) continue;
                }
                d10 = Mth.lerp((double)gT2.e, entity.xOld, entity.getX());
                d9 = Mth.lerp((double)gT2.e, entity.yOld, entity.getY());
                d = Mth.lerp((double)gT2.e, entity.zOld, entity.getZ());
                try {
                    nW2 = this;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException4) {
                        try {
                            throw new RuntimeException(matchException4);
                        }
                        catch (MatchException matchException5) {
                            throw new RuntimeException(matchException5);
                        }
                    }
                }
                {
                    if (!nW2.A.a().booleanValue()) break block23;
                }
                Object[] objectArray = new Object[6];
                objectArray[5] = d;
                objectArray[4] = d9;
                objectArray[3] = d10;
                objectArray[2] = qk_2;
                objectArray[1] = l10;
                objectArray[0] = gT2;
                this.b(objectArray);
                continue;
            }
            Object[] objectArray = new Object[6];
            objectArray[5] = l11;
            objectArray[4] = d;
            objectArray[3] = d9;
            objectArray[2] = d10;
            objectArray[1] = qk_2;
            objectArray[0] = gT2;
            this.a(objectArray);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        gT gT2 = (gT)objectArray[0];
        qk_ qk_2 = (qk_)objectArray[1];
        double d = (Double)objectArray[2];
        double d9 = (Double)objectArray[3];
        double d10 = (Double)objectArray[4];
        long l = (Long)objectArray[5];
        long l10 = l = G ^ l;
        long l11 = l10 ^ 0x62DE2226D218L;
        long l12 = l10 ^ 0x54ECC08D892DL;
        double d11 = this.y.a(new Object[0]);
        CallSite callSite = StringDecryptor.a("r", (long)4776867694661082646L, (long)l);
        double d12 = 0.0;
        while (d12 < 360.0) {
            double d13 = d + Math.cos(Math.toRadians(d12)) * d11;
            double d14 = d10 + Math.sin(Math.toRadians(d12)) * d11;
            double d15 = d + Math.cos(Math.toRadians(d12 + 1.0)) * d11;
            double d16 = d10 + Math.sin(Math.toRadians(d12 + 1.0)) * d11;
            Object[] objectArray2 = new Object[8];
            objectArray2[7] = l12;
            objectArray2[6] = this.C.a(new Object[0]);
            objectArray2[5] = d16;
            objectArray2[4] = d9;
            objectArray2[3] = d15;
            objectArray2[2] = d14;
            objectArray2[1] = d9;
            objectArray2[0] = d13;
            gT2.d.n(objectArray2);
            CallSite callSite2 = callSite;
            if (l > 0L) {
                if (callSite2 == false) {
                    block8: {
                        try {
                            if (qk_2 == null) break block8;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray3 = new Object[10];
                        objectArray3[9] = Float.valueOf(this.C.a((Object[])new Object[0]).c);
                        objectArray3[8] = Float.valueOf(this.C.a((Object[])new Object[0]).c);
                        objectArray3[7] = this.C.a((Object[])new Object[0]).b;
                        objectArray3[6] = d16;
                        objectArray3[5] = l11;
                        objectArray3[4] = d9;
                        objectArray3[3] = d15;
                        objectArray3[2] = d14;
                        objectArray3[1] = d9;
                        objectArray3[0] = d13;
                        qk_2.p(objectArray3);
                    }
                    d12 += 1.0;
                }
                callSite2 = callSite;
            }
            if (callSite2 == false) continue;
        }
    }

    /*
     * Exception decompiling
     */
    private void b(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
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

    private static void c(Object[] objectArray) {
        DoubleArrayList doubleArrayList = (DoubleArrayList)objectArray[0];
        double d = (Double)objectArray[1];
        double d9 = (Double)objectArray[2];
        double d10 = Math.atan2(d9, d);
        doubleArrayList.add(d10 - 1.0E-4);
        doubleArrayList.add(d10 + 1.0E-4);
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
        G = 133759404277556L;
        J = new HashMap(13);
        long l = G ^ 0x7377A6854787L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 3409461423704635053L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                K = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new nW();
                E = Math.toRadians(6.0);
                F = new BlockPos.MutableBlockPos();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

