/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.aH;
import dev.boze.client.aJ;
import dev.boze.client.d5;
import dev.boze.client.gT;
import dev.boze.client.lK;
import dev.boze.client.qx_;
import dev.boze.client.t4;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ow_
implements MinecraftAccess {
    private final lK a;
    private static double b;
    private static final long c;
    private static final Map f;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = c ^ l;
            if (!lK.z) return;
            if (ow_.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/ow_.a>" + ow_.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/ow_.a>" + string);
    }

    public ow_(lK lK2) {
        this.a = lK2;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object var10_7 = null;
        Object var11_8 = null;
        Object var2_3 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        Object var9_6 = null;
        var3_2 = (Long)var1_1[0];
        var2_3 = (gT)var1_1[1];
        v0 = var3_2 = ow_.c ^ var3_2;
        var5_4 = v0 ^ 20776797692480L;
        var7_5 = v0 ^ 111390241007253L;
        var9_6 = StringDecryptor.a("r", (long)7282772684027334232L, (long)var3_2);
        if (!lK.z) {
            return;
        }
        var10_7 = StringDecryptor.a("\u00fd", (Object)this.a.D, (Object)new Object[0], (long)7254455075657283329L, (long)var3_2).iterator();
        block7: while (true) {
            v1 /* !! */  = var10_7.hasNext();
            while (v1 /* !! */ ) {
                block13: {
                    block14: {
                        var11_8 = (LivingEntity)var10_7.next();
                        v2 /* !! */  = var9_6;
                        if (var3_2 < 0L) { /* pseudo: GOTO lbl55 */ }
                        if (var3_2 < 0L) break block13;
                        if (v2 /* !! */  != false) break block14;
                        try {
                            v3 = var11_8;
                            if (var9_6 == false) {
                            }
                            // pseudo: GOTO lbl57
                        }
                        catch (MatchException v4) {
                            throw v4;
                        }
                        catch (MatchException v5) {
                            throw v5;
                        }
                        if (v3 == null && var3_2 >= 0L) continue block7;
                        v6 = new Object[3];
                        v6[2] = var7_5;
                        v6[1] = aH.Full;
                        v6[0] = var11_8;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)v6, (long)7315511270527628550L, (long)var3_2);
                    }
                    v1 /* !! */  = var9_6;
                }
                if (var3_2 <= 0L) continue;
                if (v1 /* !! */ ) break block7;
                continue block7;
            }
            break;
        }
        if (var3_2 >= 0L && ow_.l.player != null) {
            v7 = new Object[3];
            v7[2] = var7_5;
            v7[1] = aH.Full;
            v7[0] = ow_.l.player;
            StringDecryptor.a("\u00fd", (Object)this, (Object)v7, (long)7315511270527628550L, (long)var3_2);
        }
        var10_7 = aH.Full.b.entrySet().iterator();
        do {
            v2 /* !! */  = (CallSite)var10_7.hasNext();
lbl55:
            // 2 sources

            if (v2 /* !! */  == false) break;
            v3 = var10_7.next();
lbl57:
            // 2 sources

            var11_8 = (Map.Entry)v3;
            v8 = new Object[4];
            v8[3] = qx_.g;
            v8[2] = var5_4;
            v8[1] = (Vec3)var11_8.getValue();
            v8[0] = ((LivingEntity)var11_8.getKey()).position();
            var2_3.d.o(v8);
        } while (var9_6 == false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = c ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)7898566435319308737L, (long)l);
        CallSite callSite2 = StringDecryptor.a("r", (long)7971629734221121001L, (long)l);
        for (CallSite callSite3 : callSite) {
            ((aH)((Object)callSite3)).b.clear();
            ((aH)((Object)callSite3)).c.clear();
            if (callSite2 == false) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        Object var15_10 = null;
        block17: {
            CallSite callSite;
            long l;
            long l10;
            long l11;
            long l12;
            block16: {
                l12 = (Long)objectArray[0];
                long l13 = l12 = c ^ l12;
                l11 = l13 ^ 0x6BF22B89DC73L;
                l10 = l13 ^ 0xDEF2DD13033L;
                l = l13 ^ 0x7108EC6E56CL;
                long l14 = l13 ^ 0x239F3AE452C9L;
                callSite = StringDecryptor.a("r", (long)-5849095494502726246L, (long)l12);
                if (!lK.z) {
                    block15: {
                        try {
                            if (this.a.D.c.a() == aJ.Off) break block15;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l14;
                        if (d5.a(objectArray2) != d5.TwoBuilders) break block16;
                    }
                    aH.Place.ticks = 0;
                    aH.Place.a = 0;
                    aH.Full.ticks = 0;
                    aH.Full.a = 0;
                    aH.Break.ticks = 0;
                    aH.Break.a = 0;
                    return;
                }
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l10;
            Object object = StringDecryptor.a("\u00fd", (Object)this.a.ah, (Object)objectArray3, (long)-5972674009808350240L, (long)l12);
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l;
            Object object2 = StringDecryptor.a("\u00fd", (Object)this.a.ah, (Object)objectArray4, (long)-6022257204320743551L, (long)l12);
            object = Math.min((float)object, 250.0f);
            object2 = Math.min((float)object2, 300.0f);
            reference var15_10 = object + object2;
            int n = Math.round((float)(object / 50.0f));
            int n10 = Math.round((float)(object2 / 50.0f));
            int n11 = Math.round((float)(var15_10 / 50.0f));
            aH.Place.ticks = n10;
            aH.Place.a = n10;
            aH.Full.ticks = n11;
            aH.Full.a = n10;
            aH.Break.ticks = n;
            aH.Break.a = 0;
            int n12 = lK.z;
            if (callSite == false) {
                try {
                    if (n12 == 0) break block17;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = "Expected Break Time: " + (float)object;
                objectArray5[0] = l11;
                StringDecryptor.a("r", (Object)objectArray5, (long)-5947333798999911239L, (long)l12);
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = "Expected Place Time: " + (float)object2;
                objectArray6[0] = l11;
                StringDecryptor.a("r", (Object)objectArray6, (long)-5947333798999911239L, (long)l12);
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = "Break Extrapolation: " + n;
                objectArray7[0] = l11;
                StringDecryptor.a("r", (Object)objectArray7, (long)-5947333798999911239L, (long)l12);
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = "Place Extrapolation: " + n10;
                objectArray8[0] = l11;
                StringDecryptor.a("r", (Object)objectArray8, (long)-5947333798999911239L, (long)l12);
                n12 = n11;
            }
            Object[] objectArray9 = new Object[2];
            objectArray9[1] = "Cycle Extrapolation: " + n12;
            objectArray9[0] = l11;
            StringDecryptor.a("r", (Object)objectArray9, (long)-5947333798999911239L, (long)l12);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        c = 119082436511915L;
        f = new HashMap(13);
        b = 0.0784;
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

