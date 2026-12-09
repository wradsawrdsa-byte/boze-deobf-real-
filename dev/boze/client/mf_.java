/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.b8;
import dev.boze.client.bE;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;

public class mf_
extends Module {
    public static final mf_ x;
    private final ModeOption y;
    private final ModeOption z;
    private final FloatOption A;
    private final FloatOption B;
    private final FloatOption C;
    private final ModeOption D;
    private final FloatOption E;
    private final FloatOption F;
    private final FloatOption G;
    private final IntOption H;
    private int I;
    private float J;
    private float K;
    private boolean L;
    private static final long M;
    private static final Map P;
    private static final long Q;

    public mf_() {
        long l;
        long l10 = l = M ^ 0x419D427956DCL;
        long l11 = l10 ^ 0x46B473B2D5F6L;
        long l12 = l10 ^ 0x2D9017C5C9A6L;
        super("AntiAim", "Spoof your rotations in various different ways", ModuleCategory.Misc, l12);
        this.y = new ModeOption("Mode", RotationMode.Grim, "Interaction mode");
        this.z = new ModeOption("Yaw", bE.Jitter, "Mode for spoofing your yaw");
        this.A = new FloatOption("Range", 180.0f, 0.0f, 180.0f, 0.1f, "Range for yaw jitter", () -> {
            bE bE2;
            Enum enum_;
            bE bE3;
            Enum enum_2;
            long l = M ^ 0x107D39C7A8BL;
            String string = b8.b();
            try {
                enum_2 = this.z.a();
                bE3 = bE.Jitter;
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
                if (enum_2 == bE3) return true;
            }
            try {
                try {
                    if (this.z.a() == bE.Random) return true;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                enum_ = this.z.a();
                bE2 = bE.FOVJitter;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (enum_ != bE2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, l11, this.z);
        this.B = new FloatOption("YawLock", 0.0f, -180.0f, 180.0f, 0.1f, "Yaw to look at", () -> {
            boolean bl;
            long l = M ^ 0x2B61D942BE9BL;
            try {
                bl = this.z.a() == bE.Lock;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, l11, this.z);
        this.C = new FloatOption("YawAdd", 0.0f, -180.0f, 180.0f, 0.1f, "Amount of yaw to add to your yaw", () -> {
            bE bE2;
            Enum enum_;
            bE bE3;
            Enum enum_2;
            long l = M ^ 0x5EB2ED2CD25CL;
            String string = b8.b();
            try {
                enum_2 = this.z.a();
                bE3 = bE.Offset;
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
                if (enum_2 == bE3) return true;
            }
            try {
                try {
                    if (this.z.a() == bE.Stare) return true;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                enum_ = this.z.a();
                bE2 = bE.Spin;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (enum_ != bE2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, l11, this.z);
        this.D = new ModeOption("Pitch", bE.Lock, "Mode for spoofing your pitch");
        this.E = new FloatOption("Range", 90.0f, 0.0f, 90.0f, 0.1f, "Range for pitch jitter", () -> {
            bE bE2;
            Enum enum_;
            bE bE3;
            Enum enum_2;
            long l = M ^ 0x31CAAAFAA66CL;
            String string = b8.b();
            try {
                enum_2 = this.D.a();
                bE3 = bE.Jitter;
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
                if (enum_2 == bE3) return true;
            }
            try {
                try {
                    if (this.D.a() == bE.Random) return true;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                enum_ = this.D.a();
                bE2 = bE.FOVJitter;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (enum_ != bE2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, l11, this.D);
        this.F = new FloatOption("PitchLock", 0.0f, -90.0f, 90.0f, 0.1f, "Pitch to look at", () -> {
            boolean bl;
            long l = M ^ 0x4B245FEA2196L;
            try {
                bl = this.D.a() == bE.Lock;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, l11, this.D);
        this.G = new FloatOption("PitchAdd", 0.0f, -90.0f, 90.0f, 0.1f, "Amount of pitch to add to your pitch", () -> {
            bE bE2;
            Enum enum_;
            bE bE3;
            Enum enum_2;
            long l = M ^ 0x6F4233EC22B3L;
            String string = b8.b();
            try {
                enum_2 = this.D.a();
                bE3 = bE.Offset;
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
                if (enum_2 == bE3) return true;
            }
            try {
                try {
                    if (this.D.a() == bE.Stare) return true;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                enum_ = this.D.a();
                bE2 = bE.Spin;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (enum_ != bE2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, l11, this.D);
        this.H = new IntOption("Interval", 0, 0, (int)Q, 1, "Interval for rotation updates");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            this.I = 0;
            CallSite callSite = StringDecryptor.a("r", (long)-511214563244721464L, (long)l);
            if (callSite != null) {
                try {
                    if (mf_.l.player == null) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.J = mf_.l.player.getYRot();
            }
            this.K = mf_.l.player.getXRot();
        }
    }

    @EventHandler(priority=-999)
    public void a(RotationEvent rotationEvent) {
        long l;
        block4: {
            long l10;
            long l11 = l10 = M ^ 0x6C6D8E47B210L;
            l = l11 ^ 0x2E193EF70847L;
            long l12 = l11 ^ 0x58BBE8E76D10L;
            String string = b8.b();
            try {
                try {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = true;
                    objectArray[1] = l12;
                    objectArray[0] = (RotationMode)this.y.a();
                    if (!rotationEvent.b(objectArray)) break block4;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = rotationEvent;
        this.b(objectArray);
    }

    /*
     * Exception decompiling
     */
    private void b(Object[] var1_1) {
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
        M = 30554515267254L;
        P = new HashMap(13);
        long l = M ^ 0x6AA9EF88EE3EL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 5151388866982326253L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                Q = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new mf_();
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

