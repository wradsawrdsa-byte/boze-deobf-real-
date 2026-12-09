/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.fV;
import dev.boze.client.g1;
import dev.boze.client.gA;
import dev.boze.client.gB;
import dev.boze.client.uf_;
import java.security.Key;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoRemovePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerInfoUpdatePacket;

public class ul_
implements MinecraftAccess {
    public static final ul_ a;
    private long b = 0L;
    private static final long c;
    private static final long d;

    @EventHandler
    private void a(g1 g12) {
        this.b = System.currentTimeMillis();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fV var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object[] v21 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_10 = null;
        Object var10_11 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_5 = null;
        Object var6_12 = null;
        Object var7_4 = null;
        Object var8_6 = null;
        Object var8_7 = null;
        Object var9_8 = null;
        Object var9_9 = null;
        block41: {
            block42: {
                var2_2 = ul_.c ^ 68924361824185L;
                var4_3 = uf_.b();
                try {
                    if (System.currentTimeMillis() - this.b < ul_.d) {
                        return;
                    }
                }
                catch (MatchException v0) {
                    throw new RuntimeException(v0);
                }
                var7_4 = var1_1.c;
                try {
                    if (!(var7_4 instanceof ClientboundPlayerInfoUpdatePacket)) break block41;
                }
                catch (MatchException v1) {
                    throw new RuntimeException(v1);
                }
                var5_5 = (ClientboundPlayerInfoUpdatePacket)var7_4;
                try {
                    v2 = var5_5;
                }
                catch (MatchException v3) {
                    try {
                        throw new RuntimeException(v3);
                    }
                    catch (MatchException v4) {
                        throw new RuntimeException(v4);
                    }
                }
                {
                    if (v2.actions().contains((Object)ClientboundPlayerInfoUpdatePacket.Action.ADD_PLAYER)) break block42;
                    return;
                }
            }
            var7_4 = var5_5.newEntries().iterator();
            while (var7_4.hasNext() != false) {
                block44: {
                    block43: {
                        var8_6 = var7_4.next();
                        var9_8 = var8_6.profile();
                        try {
                            try {
                                v5 = var9_8;
                            }
                            catch (MatchException v6) {
                                throw new RuntimeException(v6);
                            }
                            if (v5 != null) {
                            }
                            // pseudo: GOTO lbl66
                        }
                        catch (MatchException v7) {
                            throw new RuntimeException(v7);
                        }
                        try {
                            try {
                                if (var9_8.name() != null) break block43;
                            }
                            catch (MatchException v8) {
                                throw new RuntimeException(v8);
                            }
lbl66:
                            // 2 sources

                            v9 = "";
                            break block44;
                        }
                        catch (MatchException v10) {
                            throw new RuntimeException(v10);
                        }
                    }
                    v9 = var9_8.name();
                }
                var10_10 = v9;
                v11 = new Object[2];
                v11[1] = var8_6.profileId();
                v11[0] = var10_10;
                Boze.d.post(gA.a(v11));
            }
            return;
        }
        var7_4 = var1_1.c;
        try {
            v12 = var7_4 instanceof ClientboundPlayerInfoRemovePacket;
        }
        catch (MatchException v13) {
            throw new RuntimeException(v13);
        }
        if (v12 == false) return;
        var6_12 = (ClientboundPlayerInfoRemovePacket)var7_4;
        var7_4 = var6_12.profileIds().iterator();
        while (var7_4.hasNext() != false) {
            block45: {
                var8_7 = (UUID)var7_4.next();
                var9_9 = "";
                try {
                    if (ul_.l.getConnection() == null) break block45;
                }
                catch (MatchException v14) {
                    throw new RuntimeException(v14);
                }
                var10_11 = ul_.l.getConnection().getPlayerInfo(var8_7);
                try {
                    v15 = var10_11;
                }
                catch (MatchException v16) {
                    try {
                        throw new RuntimeException(v16);
                    }
                    catch (MatchException v17) {
                        try {
                            throw new RuntimeException(v17);
                        }
                        catch (MatchException v18) {
                            try {
                                throw new RuntimeException(v18);
                            }
                            catch (MatchException v19) {
                                try {
                                    throw new RuntimeException(v19);
                                }
                                catch (MatchException v20) {
                                    throw new RuntimeException(v20);
                                }
                            }
                        }
                    }
                }
                {
                    if (v15 == null) break block45;
                    // pseudo: if (var10_11.getProfile() == null) goto lbl141
                }
lbl_1000:
                // 1 sources

                {
                    if (var10_11.getProfile().name() != null) {
                        var9_9 = var10_11.getProfile().name();
                    }
                }
            }
            v21 = new Object[2];
            v21[1] = var8_7;
            v21[0] = var9_9;
            Boze.d.post(gB.a(v21));
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 7030373862585L;
        long l = c ^ 0x46D03A69E7B4L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -5989565050465942854L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = new ul_();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

