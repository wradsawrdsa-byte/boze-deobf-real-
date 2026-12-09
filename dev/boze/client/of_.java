/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.gS;
import dev.boze.client.t__;
import dev.boze.client.wn;
import java.security.Key;
import java.time.LocalDate;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class of_
implements MinecraftAccess {
    public static final of_ a;
    private long b = System.currentTimeMillis();
    private Boolean c = null;
    private static final long d;
    private static final long e;
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        boolean v9 = false;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        block18: {
            block19: {
                block22: {
                    block20: {
                        block21: {
                            var2_2 = (Long)var1_1[0];
                            var2_2 = of_.d ^ var2_2;
                            var4_3 = StringDecryptor.a("r", (long)-6557644934878275420L, (long)var2_2);
                            v0 = this.c;
                            if (var4_3 == false) break block18;
                            if (v0 != null) break block19;
                            var5_4 = LocalDate.now();
                            v1 = var5_4.getMonthValue();
                            v2 = 4;
                            v3 = var4_3;
                            if (var2_2 < 0L) break block20;
                            if (v3 == false) break block21;
                            try {
                                if (v1 == v2) {
                                }
                                // pseudo: GOTO lbl_1000
                            }
                            catch (MatchException v4) {
                                throw v4;
                            }
                            catch (MatchException v5) {
                                throw v5;
                            }
                            v1 = var5_4.getDayOfMonth();
                            v2 = 1;
                        }
                        v3 = var4_3;
                    }
                    if (v3 == false) break block22;
                    try {
                        if (v1 == v2) {
                        }
                        // pseudo: GOTO lbl_1000
                    }
                    catch (MatchException v6) {
                        throw v6;
                    }
                    catch (MatchException v7) {
                        throw v7;
                    }
                    v1 = var5_4.getYear();
                    v2 = (int)of_.e;
                }
                if (v1 == v2) {
                    v9 = true;
                } else lbl_1000:
                // 3 sources

                {
                    v9 = false;
                }
                this.c = v9;
            }
            v0 = this.c;
        }
        return v0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gS gS2) {
        long l;
        block24: {
            Minecraft minecraft;
            boolean bl;
            block22: {
                block23: {
                    long l10 = d ^ 0x4CDFC0E70F7AL;
                    long l11 = l10 ^ 0x13CDD9C3AF77L;
                    bl = t__.c();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l11;
                        if (!this.a(objectArray)) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        minecraft = of_.l;
                        if (!bl) break block22;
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
                        if (minecraft.player != null) break block23;
                        return;
                    }
                }
                minecraft = of_.l;
            }
            try {
                if (minecraft.gui.screen() instanceof wn) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            long l12 = System.currentTimeMillis() - this.b;
            try {
                long l13 = l12 - f;
                l = l13 == 0L ? (byte)0 : (l13 < 0L ? (byte)-1 : 1);
                if (!bl) break block24;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    try {
                        throw new RuntimeException(matchException3);
                    }
                    catch (MatchException matchException4) {
                        throw new RuntimeException(matchException4);
                    }
                }
            }
            {
                if (l < 0) return;
                l = of_.l.gui.screen() instanceof AbstractContainerScreen;
            }
        }
        try {
            if (l != false) {
                of_.l.player.closeContainer();
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        of_.l.gui.setScreen(new wn());
        this.b = System.currentTimeMillis();
    }
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = 6063900021269L;
        long l = d ^ 0x3D5367782E4CL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l10 = -9012241887771567505L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
        e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l11 = -7097814712925088457L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                f = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                a = new of_();
                return;
            }
            byArray5 = byArray5;
            byArray5[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

