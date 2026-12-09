/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.k9;
import dev.boze.client.tF;
import dev.boze.client.tG;
import dev.boze.client.tK;
import dev.boze.client.tL;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class tJ {
    public static final tJ a;
    private final Map b = new ConcurrentHashMap();
    private static final long c;
    private static final Map f;

    private tJ() {
    }

    public Collection a(Object[] objectArray) {
        return this.b.values();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    public void b(Object[] objectArray) {
        long l;
        String string;
        String string2;
        String string3;
        double d;
        double d9;
        double d10;
        String string4;
        String string5;
        String string6;
        String string7;
        tK tK2;
        tK tK3;
        long l10 = (Long)objectArray[0];
        JsonObject jsonObject = (JsonObject)objectArray[1];
        long l11 = l10 = c ^ l10;
        long l12 = l11 ^ 0x48D2ED2D295EL;
        long l13 = l11 ^ 0x62428120D75FL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = "pingId";
        objectArray2[1] = l13;
        objectArray2[0] = jsonObject;
        String string8 = tJ.c(objectArray2);
        try {
            if (string8 == null) {
                return;
            }
        }
        catch (NumberFormatException numberFormatException) {
            throw StringDecryptor.a("r", (Object)numberFormatException, (long)3019521000109644394L, (long)l10);
        }
        try {
            tK tK4;
            tK3 = tK4;
            tK2 = tK4;
            string7 = string8;
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = "kind";
            objectArray3[1] = l13;
            objectArray3[0] = jsonObject;
            string6 = tJ.c(objectArray3);
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = "from";
            objectArray4[1] = l13;
            objectArray4[0] = jsonObject;
            string5 = tJ.c(objectArray4);
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = "dim";
            objectArray5[1] = l13;
            objectArray5[0] = jsonObject;
            string4 = tJ.c(objectArray5);
            Object[] objectArray6 = new Object[3];
            objectArray6[2] = l12;
            objectArray6[1] = "x";
            objectArray6[0] = jsonObject;
            d10 = tJ.a(objectArray6);
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = l12;
            objectArray7[1] = "y";
            objectArray7[0] = jsonObject;
            d9 = tJ.a(objectArray7);
            Object[] objectArray8 = new Object[3];
            objectArray8[2] = l12;
            objectArray8[1] = "z";
            objectArray8[0] = jsonObject;
            d = tJ.a(objectArray8);
            Object[] objectArray9 = new Object[3];
            objectArray9[2] = "entityUuid";
            objectArray9[1] = l13;
            objectArray9[0] = jsonObject;
            string3 = tJ.c(objectArray9);
            Object[] objectArray10 = new Object[3];
            objectArray10[2] = "entityType";
            objectArray10[1] = l13;
            objectArray10[0] = jsonObject;
            string2 = tJ.c(objectArray10);
            Object[] objectArray11 = new Object[3];
            objectArray11[2] = "label";
            objectArray11[1] = l13;
            objectArray11[0] = jsonObject;
            string = tJ.c(objectArray11);
            l = jsonObject.has("expiresAt") ? jsonObject.get("expiresAt").getAsLong() : 0L;
        }
        catch (NumberFormatException numberFormatException) {
            throw StringDecryptor.a("r", (Object)numberFormatException, (long)3019521000109644394L, (long)l10);
        }
        tK3(string7, string6, string5, string4, d10, d9, d, string3, string2, string, l);
        tK tK5 = tK2;
        this.b.put(string8, tK5);
    }

    public void c(Object[] objectArray) {
        long l;
        JsonObject jsonObject;
        block2: {
            tK tK2;
            tK tK3;
            long l10;
            block3: {
                long l11 = (Long)objectArray[0];
                jsonObject = (JsonObject)objectArray[1];
                long l12 = l11 = c ^ l11;
                l = l12 ^ 0x2A22AEDA08D1L;
                l10 = l12 ^ 0xB2C2D7F6D0L;
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = "pingId";
                objectArray2[1] = l10;
                objectArray2[0] = jsonObject;
                tK3 = (tK)this.b.get(tJ.c(objectArray2));
                CallSite callSite = StringDecryptor.a("r", (long)584997473534497053L, (long)l11);
                try {
                    tK2 = tK3;
                    if (callSite == null) break block2;
                    if (tK2 != null) break block3;
                }
                catch (NumberFormatException numberFormatException) {
                    throw StringDecryptor.a("r", (Object)numberFormatException, (long)605765665154481125L, (long)l11);
                }
                return;
            }
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = "dim";
            objectArray3[1] = l10;
            objectArray3[0] = jsonObject;
            tK3.d = tJ.c(objectArray3);
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l;
            objectArray4[1] = "x";
            objectArray4[0] = jsonObject;
            tK3.e = tJ.a(objectArray4);
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = l;
            objectArray5[1] = "y";
            objectArray5[0] = jsonObject;
            tK3.f = tJ.a(objectArray5);
            tK2 = tK3;
        }
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l;
        objectArray6[1] = "z";
        objectArray6[0] = jsonObject;
        tK2.g = tJ.a(objectArray6);
    }

    public void d(Object[] objectArray) {
        String string = (String)objectArray[0];
        this.b.remove(string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object[] v8 = new Object[0];
        Object v9 = null;
        Object var10_7 = null;
        Object var12_9 = null;
        Object var13_10 = null;
        Object var14_11 = null;
        Object var15_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block24: {
            var2_2 = (Long)var1_1[0];
            v0 = var2_2 = tJ.c ^ var2_2;
            var4_3 = v0 ^ 98899594644874L;
            var6_4 = v0 ^ 83676141749916L;
            var8_5 = StringDecryptor.a("r", (long)4728535412838635676L, (long)var2_2);
            try {
                if (this.b.isEmpty()) {
                    return;
                }
            }
            catch (NumberFormatException v1) {
                throw StringDecryptor.a("r", (Object)v1, (long)4749443092647866980L, (long)var2_2);
            }
            var9_6 = Minecraft.getInstance();
            var10_7 = System.currentTimeMillis();
            try {
                var15_8 = var10_7;
                // pseudo: this.b.values().removeIf((Predicate<tK>)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Z, lambda$tick$0(long dev.boze.client.tK ), (Ldev/boze/client/tK;)Z)((long)var15_8));
                v2 = var9_6;
            }
            catch (NumberFormatException v3) {
                try {
                    throw StringDecryptor.a("r", (Object)v3, (long)4749443092647866980L, (long)var2_2);
                }
                catch (NumberFormatException v4) {
                    throw StringDecryptor.a("r", (Object)v4, (long)4749443092647866980L, (long)var2_2);
                }
            }
            {
                if (v2.level == null) { /* pseudo: GOTO lbl30 */ }
            }
            try {
                if (var9_6.player != null) break block24;
lbl30:
                // 2 sources

                return;
            }
            catch (NumberFormatException v5) {
                throw StringDecryptor.a("r", (Object)v5, (long)4749443092647866980L, (long)var2_2);
            }
        }
        var12_9 = this.b.values().iterator();
        while (true) {
            if (!var12_9.hasNext()) {
                return;
            }
            var13_10 = (tK)var12_9.next();
            try {
                if (!"entity".equals(var13_10.b)) continue;
            }
            catch (NumberFormatException v6) {
                throw StringDecryptor.a("r", (Object)v6, (long)4749443092647866980L, (long)var2_2);
            }
            if (var13_10.h == null) continue;
            try {
                if (var10_7 - var13_10.l < 5000L) {
                    continue;
                }
            }
            catch (NumberFormatException v7) {
                throw StringDecryptor.a("r", (Object)v7, (long)4749443092647866980L, (long)var2_2);
            }
            v8 = new Object[2];
            v8[1] = var6_4;
            v8[0] = var13_10.h;
            var14_11 = tJ.b(v8);
            try {
                if (var14_11 == null) continue;
            }
            catch (NumberFormatException v9) {
                throw StringDecryptor.a("r", (Object)v9, (long)4749443092647866980L, (long)var2_2);
            }
            try {
                if (!var14_11.isAlive()) {
                    continue;
                }
            }
            catch (NumberFormatException v10) {
                throw StringDecryptor.a("r", (Object)v10, (long)4749443092647866980L, (long)var2_2);
            }
            var13_10.l = var10_7;
            v11 = new Object[6];
            v11[5] = var14_11.getZ();
            v11[4] = var14_11.getY();
            v11[3] = var14_11.getX();
            v11[2] = tJ.b(new Object[0]);
            v11[1] = var13_10.a;
            v11[0] = var4_3;
            tG.a.i(v11);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void f(Object[] var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object[] v22 = new Object[0];
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object v25 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        Object var14_8 = null;
        Object var16_9 = null;
        long var17_10 = 0L;
        Object var19_12 = null;
        Object var20_11 = null;
        Object var21_13 = null;
        Object var22_14 = null;
        Object var23_19 = null;
        Object var24_15 = null;
        Object var24_16 = null;
        Object var25_17 = null;
        Object var25_18 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block36: {
            block35: {
                var2_2 = (Long)var1_1[0];
                v0 = var2_2 = tJ.c ^ var2_2;
                var4_3 = v0 ^ 122140619797863L;
                var6_4 = v0 ^ 7621717896686L;
                var8_5 = v0 ^ 112082013334052L;
                var10_6 = v0 ^ 17573355890345L;
                var12_7 = v0 ^ 53470465960308L;
                v1 = v0 ^ 82138690602247L;
                var14_8 = v1 >>> 8;
                var16_9 = (int)(v1 << 56 >>> 56);
                var17_10 = v0 ^ 121589527640716L;
                var20_11 = Minecraft.getInstance();
                var19_12 = StringDecryptor.a("r", (long)8342108207746853574L, (long)var2_2);
                try {
                    v2 = var20_11;
                }
                catch (NumberFormatException v3) {
                    try {
                        throw StringDecryptor.a("r", (Object)v3, (long)8337103561866362942L, (long)var2_2);
                    }
                    catch (NumberFormatException v4) {
                        throw StringDecryptor.a("r", (Object)v4, (long)8337103561866362942L, (long)var2_2);
                    }
                }
                {
                    if (v2.player == null) return;
                }
                try {
                    if (var20_11.level == null) {
                        return;
                    }
                }
                catch (NumberFormatException v5) {
                    throw StringDecryptor.a("r", (Object)v5, (long)8337103561866362942L, (long)var2_2);
                }
                try {
                    v6 = new Object[1];
                    v6[0] = var4_3;
                    if (!this.c(v6)) {
                        return;
                    }
                }
                catch (NumberFormatException v7) {
                    throw StringDecryptor.a("r", (Object)v7, (long)8337103561866362942L, (long)var2_2);
                }
                var21_13 = var20_11.hitResult;
                try {
                    if (var21_13 instanceof EntityHitResult) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (NumberFormatException v8) {
                    throw StringDecryptor.a("r", (Object)v8, (long)8337103561866362942L, (long)var2_2);
                }
                var22_14 = (EntityHitResult)var21_13;
                var24_15 = var22_14.getEntity();
                v9 = new Object[2];
                v9[1] = var24_15.getUUID().toString();
                v9[0] = var8_5;
                var25_17 = this.b(v9);
                try {
                    try {
                        if (var25_17 != null) {
                        }
                        // pseudo: GOTO lbl73
                    }
                    catch (NumberFormatException v10) {
                        throw StringDecryptor.a("r", (Object)v10, (long)8337103561866362942L, (long)var2_2);
                    }
                    v11 = new Object[2];
                    v11[1] = var10_6;
                    v11[0] = var25_17.a;
                    tG.a.j(v11);
                }
                catch (NumberFormatException v12) {
                    throw StringDecryptor.a("r", (Object)v12, (long)8337103561866362942L, (long)var2_2);
                }
                try {
                    break block35;
lbl73:
                    // 1 sources

                    v13 = new Object[2];
                    v13[1] = var24_15;
                    v13[0] = var12_7;
                    this.g(v13);
                }
                catch (NumberFormatException v14) {
                    throw StringDecryptor.a("r", (Object)v14, (long)8337103561866362942L, (long)var2_2);
                }
            }
            try {
                return;
            }
            catch (NumberFormatException v15) {
                try {
                    throw StringDecryptor.a("r", (Object)v15, (long)8337103561866362942L, (long)var2_2);
                }
                catch (NumberFormatException v16) {
                    throw StringDecryptor.a("r", (Object)v16, (long)8337103561866362942L, (long)var2_2);
                }
            }
lbl_1000:
            // 1 sources

            {
                v17 = var21_13 instanceof BlockHitResult;
            }
            if (!v17) { /* pseudo: GOTO lbl132 */ }
            var23_19 = (BlockHitResult)var21_13;
            var24_16 = var23_19.getBlockPos();
            v18 = new Object[5];
            v18[4] = (int)((byte)var16_9);
            v18[3] = var24_16.getZ();
            v18[2] = var24_16.getY();
            v18[1] = var24_16.getX();
            v18[0] = var14_8;
            var25_18 = this.c(v18);
            try {
                try {
                    if (var25_18 != null) {
                    }
                    // pseudo: GOTO lbl119
                }
                catch (NumberFormatException v19) {
                    throw StringDecryptor.a("r", (Object)v19, (long)8337103561866362942L, (long)var2_2);
                }
                v20 = new Object[2];
                v20[1] = var10_6;
                v20[0] = var25_18.a;
                tG.a.j(v20);
            }
            catch (NumberFormatException v21) {
                throw StringDecryptor.a("r", (Object)v21, (long)8337103561866362942L, (long)var2_2);
            }
            try {
                break block36;
lbl119:
                // 1 sources

                v22 = new Object[4];
                v22[3] = var17_10;
                v22[2] = var24_16.getZ();
                v22[1] = var24_16.getY();
                v22[0] = var24_16.getX();
                this.h(v22);
            }
            catch (NumberFormatException v23) {
                throw StringDecryptor.a("r", (Object)v23, (long)8337103561866362942L, (long)var2_2);
            }
        }
        try {
            return;
lbl132:
            // 1 sources

            v24 = new Object[2];
            v24[1] = var6_4;
            v24[0] = "Look at a block or entity to ping it.";
            StringDecryptor.a("\u00fd", (Object)k9.x, (Object)v24, (long)8226479794487068947L, (long)var2_2);
            return;
        }
        catch (NumberFormatException v25) {
            throw StringDecryptor.a("r", (Object)v25, (long)8337103561866362942L, (long)var2_2);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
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

    private void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Entity entity = (Entity)objectArray[1];
        long l10 = (l = c ^ l) ^ 0x318E993FEBE2L;
        Object[] objectArray2 = new Object[9];
        objectArray2[8] = StringDecryptor.a("\u00fd", (Object)entity.getName(), (long)-2732050007033585886L, (long)l);
        objectArray2[7] = entity.getType().builtInRegistryHolder().key().identifier().toString();
        objectArray2[6] = l10;
        objectArray2[5] = entity.getUUID().toString();
        objectArray2[4] = entity.getZ();
        objectArray2[3] = entity.getY();
        objectArray2[2] = entity.getX();
        objectArray2[1] = tJ.b(new Object[0]);
        objectArray2[0] = "entity";
        tG.a.h(objectArray2);
    }

    private void h(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        int n10 = (Integer)objectArray[1];
        int n11 = (Integer)objectArray[2];
        long l = (Long)objectArray[3];
        long l10 = (l = c ^ l) ^ 0x6FBACD84B81AL;
        Object[] objectArray2 = new Object[9];
        objectArray2[8] = null;
        objectArray2[7] = null;
        objectArray2[6] = l10;
        objectArray2[5] = null;
        objectArray2[4] = (double)n11 + 0.5;
        objectArray2[3] = (double)n10 + 0.5;
        objectArray2[2] = (double)n + 0.5;
        objectArray2[1] = tJ.b(new Object[0]);
        objectArray2[0] = "block";
        tG.a.h(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Unable to fully structure code
     */
    // removed duplicate method

    // removed duplicate method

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

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static /* synthetic */ boolean lambda$tick$0(long l, tK tK2) {
        long l10;
        block8: {
            Module[] moduleArray;
            block7: {
                long l11 = c ^ 0x3B92A0B35643L;
                moduleArray = tF.b();
                try {
                    long l12 = tK2.k - 0L;
                    l10 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                    if (moduleArray == null) break block7;
                }
                catch (NumberFormatException numberFormatException) {
                    try {
                        throw tJ.a((IllegalArgumentException)numberFormatException);
                    }
                    catch (NumberFormatException numberFormatException2) {
                        throw tJ.a((IllegalArgumentException)numberFormatException2);
                    }
                }
                {
                    if (l10 <= 0) break block8;
                }
                long l13 = l / 1000L - tK2.k;
                l10 = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
            }
            try {
                if (moduleArray == null) return (boolean)l10;
                if (l10 <= 0) break block8;
            }
            catch (NumberFormatException numberFormatException) {
                throw tJ.a((IllegalArgumentException)numberFormatException);
            }
            l10 = 1;
            return (boolean)l10;
        }
        l10 = 0;
        return (boolean)l10;
    }

    static {
        c = 111979273289909L;
        f = new HashMap(13);
        a = new tJ();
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

