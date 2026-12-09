/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.b8;
import dev.boze.client.dJ;
import dev.boze.client.f0;
import dev.boze.client.r1;
import dev.boze.client.rI;
import dev.boze.client.sH;
import dev.boze.client.tl_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;

public class mN
extends Module {
    public static final mN x;
    private final rI y;
    private boolean z;
    private static final long A;
    private static final Map D;
    private static final long E;

    public mN() {
        long l = A ^ 0x5AC43B86A758L;
        long l10 = l ^ 0x1373D505E8B1L;
        super("PauseBaritone", "Pause baritone when holding a key", ModuleCategory.Misc, l10);
        this.y = new rI("Bind", tl_.b(new Object[]{(int)E}), "Bind to pause baritone");
        this.z = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        block26: {
            long l = (Long)objectArray[0];
            long l10 = l;
            long l11 = l10 ^ 0x6DC56EF633CEL;
            long l12 = l10 ^ 0x66DCED5FC4E6L;
            long l13 = l10 ^ 0x3FD72F74FF50L;
            CallSite callSite = StringDecryptor.a("r", (long)-511214563244721464L, (long)l);
            int n = sH.a();
            if (callSite != null) {
                if (n == 0) {
                    return;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                n = r1.a(objectArray2) ? 1 : 0;
            }
            if (callSite != null) {
                try {
                    if (n == 0) break block26;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                n = this.y.a(new Object[0]).a(new Object[0]);
            }
            if (callSite != null) {
                try {
                    if (n != -1) break block26;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l12;
                n = sH.b(objectArray3) ? 1 : 0;
            }
            if (callSite != null) {
                try {
                    if (n == 0) break block26;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                mN mN2 = this;
                n = mN2.z ? 1 : 0;
            }
            if (n == 0) {
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l13;
                objectArray4[0] = "pause";
                sH.a(objectArray4);
                this.z = true;
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        boolean bl;
        long l;
        long l10 = l = A ^ 0x4AF199488FA5L;
        long l11 = l10 ^ 0x28CC25FECD98L;
        long l12 = l10 ^ 0x7ADE647C0106L;
        String string = b8.b();
        try {
            if (!sH.a()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l11;
        try {
            try {
                if (!r1.a(objectArray)) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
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
        {
            bl = this.z;
        }
        try {
            if (!bl) return;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l12;
            objectArray2[0] = "resume";
            sH.a(objectArray2);
            mN mN2 = this;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        mN2.z = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f0 var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object v3 = null;
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        v0 = var2_2 = mN.A ^ 132478293802890L;
        var4_3 = v0 ^ 215540140019L;
        var6_4 = v0 ^ 19075002256031L;
        var8_5 = v0 ^ 79521261875497L;
        var10_6 = b8.b();
        try {
            if (!sH.a()) {
                return;
            }
        }
        catch (MatchException v1) {
            throw new RuntimeException(v1);
        }
        try {
            try {
                if (this.y.a(new Object[0]).a(new Object[0]) == -1) {
                    return;
                }
            }
            catch (MatchException v2) {
                throw new RuntimeException(v2);
            }
        }
        catch (MatchException v3) {
            throw new RuntimeException(v3);
        }
        v4 = new Object[3];
        v4[2] = var1_1.d;
        v4[1] = true;
        v4[0] = var4_3;
        try {
            if (this.y.a(new Object[0]).b(v4) == false) return;
        }
        catch (MatchException v5) {
            try {
                throw new RuntimeException(v5);
            }
            catch (MatchException v6) {
                try {
                    throw new RuntimeException(v6);
                }
                catch (MatchException v7) {
                    try {
                        throw new RuntimeException(v7);
                    }
                    catch (MatchException v8) {
                        try {
                            throw new RuntimeException(v8);
                        }
                        catch (MatchException v9) {
                            try {
                                throw new RuntimeException(v9);
                            }
                            catch (MatchException v10) {
                                throw new RuntimeException(v10);
                            }
                        }
                    }
                }
            }
        }
        {
            if (var1_1.g != dJ.Press) { /* pseudo: GOTO lbl91 */ }
        }
        v11 = new Object[1];
        v11[0] = var6_4;
        v12 = sH.b(v11);
        if (!v12) { /* pseudo: GOTO lbl91 */ }
        try {
            if (!this.z) {
                v13 = new Object[2];
                v13[1] = var8_5;
                v13[0] = "pause";
                sH.a(v13);
                v14 = this;
            }
            // pseudo: GOTO lbl91
        }
        catch (MatchException v15) {
            throw new RuntimeException(v15);
        }
        try {
            v14.z = true;
            return;
lbl91:
            // 3 sources

            v16 = var1_1.g;
            v17 = dJ.Release;
        }
        catch (MatchException v18) {
            throw new RuntimeException(v18);
        }
        try {
            if (v16 != v17) return;
        }
        catch (MatchException v19) {
            try {
                throw new RuntimeException(v19);
            }
            catch (MatchException v20) {
                try {
                    throw new RuntimeException(v20);
                }
                catch (MatchException v21) {
                    throw new RuntimeException(v21);
                }
            }
        }
        {
            if (this.z == false) return;
        }
        v22 = new Object[2];
        v22[1] = var8_5;
        v22[0] = "resume";
        sH.a(v22);
        this.z = false;
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        A = 68653915082277L;
        D = new HashMap(13);
        long l = A ^ 0xC0AF1ABBA77L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 5709921411620245811L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                E = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new mN();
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

