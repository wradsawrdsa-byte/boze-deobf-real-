/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.lB;
import dev.boze.client.lK;
import dev.boze.client.lL;
import dev.boze.client.lO;
import dev.boze.client.lg_;
import dev.boze.client.lt_;
import dev.boze.client.mR;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.od_;
import dev.boze.client.sP;
import dev.boze.client.tB;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tD
implements MinecraftAccess {
    public static boolean a;
    private static final ThreadLocal b;
    private static String c;
    private static final long d;
    private static final Map g;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object v2 = null;
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        Object[] v5 = new Object[0];
        Object v6 = null;
        boolean var1_2 = false;
        long var2_1 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        block7: {
            var2_1 = (Long)var0[0];
            var1_2 = (Boolean)var0[1];
            v0 = var2_1 = tD.d ^ var2_1;
            var4_3 = v0 ^ 99878517558223L;
            var6_4 = v0 ^ 35749328826924L;
            tD.a = var1_2;
            var8_5 = StringDecryptor.a("r", (long)7996992243064407482L, (long)var2_1);
            try {
                if (var8_5 == null) break block7;
            }
            catch (MatchException v1) {
                try {
                    throw StringDecryptor.a("r", (Object)v1, (long)7958082380482767496L, (long)var2_1);
                }
                catch (MatchException v2) {
                    throw StringDecryptor.a("r", (Object)v2, (long)7958082380482767496L, (long)var2_1);
                }
            }
            {
                if (!var1_2) { /* pseudo: GOTO lbl33 */ }
            }
            tD.c = null;
            v3 = new Object[2];
            v3[1] = var6_4;
            v3[0] = "ENABLED, dumping settings";
            tD.h(v3);
            v4 = new Object[1];
            v4[0] = var4_3;
            tD.g(v4);
        }
        try {
            if (var8_5 != null) return;
lbl33:
            // 2 sources

            v5 = new Object[2];
            v5[1] = var6_4;
            v5[0] = "DISABLED";
            tD.h(v5);
            return;
        }
        catch (MatchException v6) {
            throw StringDecryptor.a("r", (Object)v6, (long)7958082380482767496L, (long)var2_1);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void b(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = d ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)9119592706873202126L, (long)l);
            try {
                if (callSite == null) return;
            }
            catch (MatchException matchException) {
                try {
                    throw StringDecryptor.a("r", (Object)matchException, (long)9080526707801946876L, (long)l);
                }
                catch (MatchException matchException2) {
                    throw StringDecryptor.a("r", (Object)matchException2, (long)9080526707801946876L, (long)l);
                }
            }
            if (a) break block5;
            return;
        }
        b.set(string);
    }
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * Loose catch block
     */
    public static void c(Object[] objectArray) {
        block6: {
            long l12;
            long l10;
            String string;
            block7: {
                long l11 = (Long)objectArray[0];
                string = (String)objectArray[1];
                long l12 = l11 = d ^ l11;
                l10 = l12 ^ 0x16236DB79EC1L;
                l12 = l12 ^ 0x19E385B4FAC1L;
                CallSite callSite = StringDecryptor.a("r", (long)2744450786902134103L, (long)l11);
                if (callSite == null) break block6;
                {
                    if (true) { // pseudo catch (Throwable throwable)
                        throw StringDecryptor.a("r", (Object)throwable, (long)2782644727290733157L, (long)l11);
                    }
                }
                try {
                    if (a) break block7;
                    return;
                }
                catch (Throwable throwable) {
                    throw StringDecryptor.a("r", (Object)throwable, (long)2782644727290733157L, (long)l11);
                }
            }
            try {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = string + " " + tD.b(objectArray2);
                tD.h(objectArray3);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    /*
     * Loose catch block
     */
    public static void d(Object[] objectArray) {
        block6: {
            long l12;
            long l10;
            String string;
            String string2;
            block7: {
                string2 = (String)objectArray[0];
                string = (String)objectArray[1];
                long l11 = (Long)objectArray[2];
                long l12 = l11 = d ^ l11;
                l10 = l12 ^ 0x1BD8B8C3601DL;
                l12 = l12 ^ 0x141850C0041DL;
                CallSite callSite = StringDecryptor.a("r", (long)-2825390252671945845L, (long)l11);
                if (callSite == null) break block6;
                {
                    if (true) { // pseudo catch (Throwable throwable)
                        throw StringDecryptor.a("r", (Object)throwable, (long)-2863729328276644679L, (long)l11);
                    }
                }
                try {
                    if (a) break block7;
                    return;
                }
                catch (Throwable throwable) {
                    throw StringDecryptor.a("r", (Object)throwable, (long)-2863729328276644679L, (long)l11);
                }
            }
            try {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = string2 + " " + string + " " + tD.b(objectArray2);
                tD.h(objectArray3);
            }
            catch (Throwable throwable) {
                // empty catch block
            }
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void e(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object[] v16 = new Object[0];
        Object[] v17 = new Object[0];
        Object[] v2 = new Object[0];
        Object v3 = null;
        Object v4 = null;
        String v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var11_8 = 0L;
        long var13_9 = 0L;
        Object var15_10 = null;
        Object var16_11 = null;
        Object var16_12 = null;
        Object var17_13 = null;
        Object var18_14 = null;
        Object var19_15 = null;
        Object var1_3 = null;
        Object var20_16 = null;
        Object var21_17 = null;
        Object var22_18 = null;
        Object var2_2 = null;
        Object var3_5 = null;
        long var4_4 = 0L;
        String var6_1 = null;
        long var7_6 = 0L;
        long var9_7 = 0L;
        var6_1 = (String)var0[0];
        var2_2 = (InteractionHand)var0[1];
        var1_3 = (BlockPos)var0[2];
        var4_4 = (Long)var0[3];
        var3_5 = (Item)var0[4];
        v0 = var4_4 = tD.d ^ var4_4;
        var7_6 = v0 ^ 3260140969763L;
        var9_7 = v0 ^ 78799920245147L;
        var11_8 = v0 ^ 14533758827299L;
        var13_9 = v0 ^ 3580560362406L;
        var15_10 = StringDecryptor.a("r", (long)-1732711958980129611L, (long)var4_4);
        try {
            if (!tD.a) {
                return;
            }
        }
        catch (Throwable v1) {
            throw StringDecryptor.a("r", (Object)v1, (long)-1765441331158850681L, (long)var4_4);
        }
        v2 = new Object[2];
        v2[1] = var2_2;
        v2[0] = var9_7;
        var16_11 = tD.a(v2);
        v3 = var3_5;
        if (var15_10 == null) { /* pseudo: GOTO lbl40 */ }
        {
            if (true) { // pseudo catch (Throwable v4)
                throw StringDecryptor.a("r", (Object)v4, (long)-1765441331158850681L, (long)var4_4);
            }
        }
        try {
            if (v3 != null) { /* pseudo: GOTO lbl38 */ }
            v5 = "";
            // pseudo: GOTO lbl57
        }
        catch (Throwable v6) {
            throw StringDecryptor.a("r", (Object)v6, (long)-1765441331158850681L, (long)var4_4);
lbl38:
            // 1 sources

            v3 = var16_11.getItem();
lbl40:
            // 3 sources

            if (var15_10 == null) { /* pseudo: GOTO lbl52 */ }
            {
                if (true) { // pseudo catch (Throwable v7)
                    throw StringDecryptor.a("r", (Object)v7, (long)-1765441331158850681L, (long)var4_4);
                }
            }
            try {
                if (v3 != var3_5) { /* pseudo: GOTO lbl50 */ }
                v5 = " OK";
                // pseudo: GOTO lbl57
            }
            catch (Throwable v8) {
                throw StringDecryptor.a("r", (Object)v8, (long)-1765441331158850681L, (long)var4_4);
lbl50:
                // 1 sources

                v3 = var3_5;
lbl52:
                // 2 sources

                v9 = new Object[2];
                v9[1] = v3.getDefaultInstance();
                v9[0] = var13_9;
                v5 = " WRONG_ITEM(expected=" + tD.d(v9) + ")";
lbl57:
                // 3 sources

                var17_13 = v5;
                v10 = var6_1;
                v11 = var1_3;
                if (var15_10 == null) { /* pseudo: GOTO lbl72 */ }
                {
                    if (true) { // pseudo catch (Throwable v12)
                        throw StringDecryptor.a("r", (Object)v12, (long)-1765441331158850681L, (long)var4_4);
                    }
                }
                try {
                    if (v11 != null) { /* pseudo: GOTO lbl71 */ }
                    v13 = "null";
                    // pseudo: GOTO lbl73
                }
                catch (Throwable v14) {
                    try {
                        throw StringDecryptor.a("r", (Object)v14, (long)-1765441331158850681L, (long)var4_4);
lbl71:
                        // 1 sources

                        v11 = var1_3;
lbl72:
                        // 2 sources

                        v13 = v11.toShortString();
lbl73:
                        // 2 sources

                        v15 = new Object[2];
                        v15[1] = var16_11;
                        v15[0] = var13_9;
                        v16 = new Object[1];
                        v16[0] = var7_6;
                        var18_14 = tD.b(v16);
                        var19_15 = var17_13;
                        var20_16 = tD.d(v15);
                        var21_17 = String.valueOf((Object)var2_2);
                        var22_18 = v13;
                        v17 = new Object[2];
                        v17[1] = var11_8;
                        v17[0] = v10 + " PLACE pos=" + var22_18 + " hand=" + var21_17 + " serverWillUse=" + var20_16 + var19_15 + " " + var18_14;
                        tD.h(v17);
                        return;
                    }
                    catch (Throwable var16_12) {
                        // empty catch block
                    }
                }
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
     */
    public static void f(Object[] var0) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object v14 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object[] v7 = new Object[0];
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var11_6 = 0L;
        Object var13_7 = null;
        Object var14_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        long var1_1 = 0L;
        long var3_2 = 0L;
        long var5_3 = 0L;
        long var7_4 = 0L;
        long var9_5 = 0L;
        block23: {
            block24: {
                block22: {
                    block20: {
                        var1_1 = (Long)var0[0];
                        v0 = var1_1 = tD.d ^ var1_1;
                        var3_2 = v0 ^ 22419690636667L;
                        var5_3 = v0 ^ 107710669772952L;
                        var7_4 = v0 ^ 9105990247217L;
                        var9_5 = v0 ^ 12231165187483L;
                        var11_6 = v0 ^ 121181163666584L;
                        var13_7 = StringDecryptor.a("r", (long)6939845428692486926L, (long)var1_1);
                        if (!tD.a) { /* pseudo: GOTO lbl38 */ }
                        {
                            if (true) { // pseudo catch (Throwable v1)
                                throw StringDecryptor.a("r", (Object)v1, (long)6972847072001483836L, (long)var1_1);
                            }
                        }
                        v2 = tD.l;
                        if (var13_7 == null) break block20;
                        try {
                            block26: {
                                if (v2.player == null) { /* pseudo: GOTO lbl38 */ }
                                break block26;
                                if (true) { // pseudo catch (Throwable v3)
                                    throw StringDecryptor.a("r", (Object)v3, (long)6972847072001483836L, (long)var1_1);
                                }
                            }
                            v2 = tD.l;
                        }
                        catch (Throwable v4) {
                            throw StringDecryptor.a("r", (Object)v4, (long)6972847072001483836L, (long)var1_1);
                        }
                    }
                    if (var13_7 == null) { /* pseudo: GOTO lbl48 */ }
                    {
                        if (true) { // pseudo catch (Throwable v5)
                            throw StringDecryptor.a("r", (Object)v5, (long)6972847072001483836L, (long)var1_1);
                        }
                    }
                    try {
                        if (v2.gameMode != null) break block22;
lbl38:
                        // 3 sources

                        return;
                    }
                    catch (Throwable v6) {
                        throw StringDecryptor.a("r", (Object)v6, (long)6972847072001483836L, (long)var1_1);
                    }
                }
                v7 = new Object[1];
                v7[0] = var3_2;
                tD.g(v7);
                v2 = tD.l;
lbl48:
                // 2 sources

                var14_8 = v2.player.getInventory().getSelectedSlot();
                v8 = new Object[1];
                v8[0] = var7_4;
                var15_10 = tD.a(v8);
                if (var13_7 == null) break block23;
                {
                    if (true) { // pseudo catch (Throwable v9)
                        throw StringDecryptor.a("r", (Object)v9, (long)6972847072001483836L, (long)var1_1);
                    }
                }
                if (var14_8 != var15_10) {
                    break block24;
                }
                // pseudo: GOTO lbl83
            }
            try {
                block25: {
                    try {
                        block27: {
                            v10 = new Object[1];
                            v10[0] = var9_5;
                            if (tB.d(v10)) break block25;
                            break block27;
                            if (true) { // pseudo catch (Throwable v11)
                                throw StringDecryptor.a("r", (Object)v11, (long)6972847072001483836L, (long)var1_1);
                            }
                        }
                        v12 = new Object[1];
                        v12[0] = var5_3;
                        v13 = new Object[2];
                        v13[1] = var11_6;
                        v13[0] = "LEAKED SLOT (no silent swap owns it) " + tD.b(v12);
                        tD.h(v13);
                    }
                    catch (Throwable v14) {
                        throw StringDecryptor.a("r", (Object)v14, (long)6972847072001483836L, (long)var1_1);
                    }
                }
                tD.b.set("idle");
            }
            catch (Throwable var14_9) {
                // empty catch block
            }
        }
    }

    public static void g(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = d ^ l;
        long l11 = l10 ^ 0x1A6B39BD0D50L;
        long l12 = l10 ^ 0x1228E02D6E3FL;
        CallSite callSite = StringDecryptor.a("r", (long)-5555132174051681879L, (long)l);
        try {
            if (!a) {
                return;
            }
        }
        catch (Throwable throwable) {
            throw StringDecryptor.a("r", (Object)throwable, (long)-5592349881460148581L, (long)l);
        }
        try {
            Object object;
            block7: {
                String string;
                block8: {
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    string = tD.c(objectArray2);
                    try {
                        object = string;
                        if (callSite == null) break block7;
                        if (!((String)object).equals(c)) break block8;
                    }
                    catch (Throwable throwable) {
                        throw StringDecryptor.a("r", (Object)throwable, (long)-5592349881460148581L, (long)l);
                    }
                    return;
                }
                c = string;
                object = "SETTINGS " + string;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l12;
            objectArray3[0] = object;
            tD.h(objectArray3);
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    // removed duplicate method

    private static void h(Object[] objectArray) {
        String string = (String)objectArray[0];
        ((Long)objectArray[1]).longValue();
        System.out.println("[SwapDiag] " + string);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    static {
        d = 114888993773532L;
        g = new HashMap(13);
        a = false;
        b = ThreadLocal.withInitial(() -> "?");
        c = null;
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

