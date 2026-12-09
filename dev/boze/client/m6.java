/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.Timer;
import dev.boze.client.ct_;
import dev.boze.client.gF;
import dev.boze.client.r1;
import dev.boze.client.sH;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Mth;

public class m6
extends Module {
    public static final m6 x;
    public final BooleanOption y;
    public final ModeOption z;
    private Timer A;
    private Float B;
    private static final long C;
    private static final Map F;
    private static final long G;

    public m6() {
        long l = C ^ 0x19436C7DF1DEL;
        long l10 = l ^ 0x2FED1389BFBAL;
        super("AutoWalk", "Makes you walk automatically", ModuleCategory.Movement, l10);
        this.y = new BooleanOption("Backwards", false, "Walk backwards");
        this.z = new ModeOption("Mode", ct_.Key, "Mode");
        this.A = new Timer();
        this.B = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block11: {
            long l;
            long l10 = l = C ^ 0x35E8083F8E28L;
            long l11 = l10 ^ 0x28CC25FECD98L;
            long l12 = l10 ^ 0x5D4B1C4D65DCL;
            this.B = null;
            String string = ct_.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                if (!r1.a(objectArray)) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                try {
                    if (!sH.a()) break block11;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l12;
                sH.c(objectArray);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        try {
            if (this.y.a().booleanValue()) {
                m6.l.options.keyDown.setDown(false);
                return;
            }
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        m6.l.options.keyUp.setDown(false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PrePlayerTickEvent prePlayerTickEvent) {
        block20: {
            long l;
            long l10 = l = C ^ 0x7864FEB1942AL;
            long l11 = l10 ^ 0x10C7EAC37FDEL;
            long l12 = l10 ^ 0x21C7710C3E66L;
            String string = ct_.b();
            try {
                if (this.z.a() != ct_.Key) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw new RuntimeException(matchException2);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw new RuntimeException(matchException3);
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
                }
            }
            {
                boolean bl = sH.a();
                if (!bl) break block20;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            boolean bl = sH.c(objectArray);
            if (bl) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                sH.c(objectArray2);
            }
        }
        try {
            if (this.y.a().booleanValue()) {
                m6.l.options.keyDown.setDown(true);
                return;
            }
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException6) {
                throw new RuntimeException(matchException6);
            }
        }
        m6.l.options.keyUp.setDown(true);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=800)
    public void a(gF gF2) {
        block20: {
            long l;
            long l10 = l = C ^ 0x706A6E255B7DL;
            long l11 = l10 ^ 0x18C97A57B089L;
            long l12 = l10 ^ 0x29C9E198F131L;
            String string = ct_.b();
            try {
                if (this.z.a() != ct_.Input) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw new RuntimeException(matchException2);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw new RuntimeException(matchException3);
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
                }
            }
            {
                boolean bl = sH.a();
                if (!bl) break block20;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            boolean bl = sH.c(objectArray);
            if (bl) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                sH.c(objectArray2);
            }
        }
        try {
            if (this.y.a().booleanValue()) {
                gF2.b = false;
                gF2.c = true;
                return;
            }
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException6) {
                throw new RuntimeException(matchException6);
            }
        }
        gF2.b = true;
        gF2.c = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PostPlayerTickEvent postPlayerTickEvent) {
        block18: {
            int n;
            float f;
            long l;
            block21: {
                block20: {
                    block19: {
                        long l10;
                        long l11 = l10 = C ^ 0x2479A0C30F6EL;
                        l = l11 ^ 0x9B197B326B1L;
                        long l12 = l11 ^ 0x7DDA2F7EA522L;
                        String string = ct_.b();
                        try {
                            if (this.z.a() != ct_.Baritone) break block18;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException2) {
                                try {
                                    throw new RuntimeException(matchException2);
                                }
                                catch (MatchException matchException3) {
                                    throw new RuntimeException(matchException3);
                                }
                            }
                        }
                        {
                            boolean bl = sH.a();
                            if (!bl) break block18;
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l12;
                        try {
                            if (sH.c(objectArray)) break block18;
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
                            if (this.B != null) break block19;
                        }
                        this.B = Float.valueOf(m6.l.player.getYRot());
                    }
                    try {
                        f = this.B.floatValue();
                        if (!this.y.a().booleanValue()) break block20;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    n = (int)G;
                    break block21;
                }
                n = false;
            }
            float f5 = (float)Math.toRadians(Mth.wrapDegrees(f - (float)n));
            int n10 = (int)Math.floor(m6.l.player.position().x - (double)Mth.sin(f5) * 30.0);
            int n11 = (int)Math.floor(m6.l.player.position().z + (double)Mth.cos(f5) * 30.0);
            Object[] objectArray = new Object[3];
            objectArray[2] = n11;
            objectArray[1] = n10;
            objectArray[0] = l;
            sH.e(objectArray);
            this.A.a(new Object[0]);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        C = 71919987560360L;
        F = new HashMap(13);
        long l = C ^ 0x20C6950ABB1AL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -6366663532404058028L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                G = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new m6();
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

