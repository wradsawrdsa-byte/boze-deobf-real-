/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.core.BlockPos;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class d5
extends Enum
implements MinecraftAccess {
    public static final d5 TwoBuilders;
    public static final d5 Pit;
    public static final d5 Generic;
    private static final d5[] a;
    private static final long c;
    private static final Map f;

    public static d5[] values() {
        return (d5[])a.clone();
    }

    public static d5 valueOf(String string) {
        return Enum.valueOf(d5.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private d5() {
        // pseudo: void var2_-1;
        // pseudo: void var1_-1;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] var0) {
        Object[] v0 = new Object[0];
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        boolean v5 = false;
        long var1_1 = 0L;
        long var3_2 = 0L;
        Object var5_4 = null;
        Object var6_3 = null;
        block7: {
            block8: {
                block6: {
                    var1_1 = (Long)var0[0];
                    var3_2 = (var1_1 = d5.c ^ var1_1) ^ 52572363367182L;
                    v0 = new Object[1];
                    v0[0] = var3_2;
                    var6_3 = d5.a(v0);
                    var5_4 = StringDecryptor.a("r", (long)-2377444214192234914L, (long)var1_1);
                    v1 = var6_3 == d5.TwoBuilders;
                    v2 = var5_4;
                    if (var1_1 < 0L) { /* pseudo: GOTO lbl16 */ }
                    if (v2 == false) break block7;
                    try {
                        v2 = StringDecryptor.a("r", (long)-2587069850097668436L, (long)var1_1);
lbl16:
                        // 2 sources

                        if (v2 == false) break block6;
                    }
                    catch (MatchException v3) {
                        throw v3;
                    }
                    catch (MatchException v4) {
                        throw v4;
                    }
                    v5 = false;
                    break block8;
                }
                v5 = true;
            }
            StringDecryptor.a("r", (boolean)v5, (long)-2451933054922006663L, (long)var1_1);
        }
        return v1;
    }

    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = c ^ l) ^ 0x40D9B08EB2CAL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        boolean bl = d5.a(objectArray2) == Pit;
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = c ^ l) ^ 0x21EE2E4BFBE4L;
        CallSite callSite = StringDecryptor.a("r", (long)570709391670724276L, (long)l);
        try {
            if (d5.l.player == null) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (d5.l.level == null) return false;
        if (d5.l.getConnection() == null) {
            return false;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (d5.a(objectArray2) != TwoBuilders) {
            return false;
        }
        try {
            if (!d5.l.player.isSpectator()) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        for (PlayerInfo playerInfo : d5.l.getConnection().getListedOnlinePlayers()) {
            if (playerInfo.getProfile().id().equals(d5.l.player.getUUID())) continue;
            return false;
        }
        BlockPos.MutableBlockPos mutableBlockPos = new BlockPos.MutableBlockPos();
        int n = d5.l.player.getBlockX();
        int n10 = d5.l.player.getBlockZ();
        int n11 = d5.l.level.getMinY() + d5.l.level.getHeight();
        int n12 = d5.l.level.getMinY();
        while (n12 < n11) {
            boolean bl;
            mutableBlockPos.set(n, n12, n10);
            try {
                bl = d5.l.level.getBlockState(mutableBlockPos).isAir();
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!bl) {
                return false;
            }
            ++n12;
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    static {
        c = 78750497866522L;
        long l = c ^ 0x32ED27D7D722L;
        f = new HashMap(13);
        d5.b((int)31);
        TwoBuilders = new d5("TwoBuilders", 0);
        Pit = new d5("Pit", 1);
        Generic = new d5("Generic", 2);
        a = d5.a(new Object[0]);
    }

    private static String a(byte[] byArray) {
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

