/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.lc_;
import dev.boze.client.lg_;
import dev.boze.client.tA;
import dev.boze.client.tB;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.item.ItemStack;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tz_
implements MinecraftAccess {
    private static final List a;
    private static final ReentrantLock b;
    private static final long c;
    private static final Map f;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l10 = (l = c ^ l) ^ 0x68067FE8B6CFL;
            CallSite callSite = StringDecryptor.a("r", (long)6161558415156297411L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            object = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)6262585339785200616L, (long)l);
            if (callSite != null) {
                try {
                    if (object != false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = lg_.x.O.a();
            }
            if (callSite == null) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    /*
     * Unable to fully structure code
     */
    public static boolean b(Object[] var0) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object var11_7 = null;
        Object var12_8 = null;
        long var1_1 = 0L;
        Object var3_2 = null;
        Object var4_3 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block7: {
            var1_1 = (Long)var0[0];
            var3_2 = (Integer)var0[1];
            var4_3 = (ItemStack)var0[2];
            v0 = var1_1 = tz_.c ^ var1_1;
            var5_4 = v0 ^ 13460782226778L;
            var7_5 = v0 ^ 94468991279233L;
            var9_6 = v0 ^ 78375144973483L;
            var11_7 = StringDecryptor.a("r", (long)226691335147415652L, (long)var1_1);
            v1 = new Object[1];
            v1[0] = var5_4;
            v2 = tz_.a(v1);
            if (var11_7 == null) { /* pseudo: GOTO lbl38 */ }
            {
                if (true) { // pseudo catch (MatchException v3)
                    throw v3;
                }
            }
            if (v2) break block7;
            return false;
        }
        tz_.b.lock();
        try {
            v5 = new Object[1];
            v5[0] = var9_6;
            tz_.c(v5);
            v6 = new Object[3];
            v6[2] = var7_5;
            v6[1] = var4_3;
            v6[0] = var3_2;
            v2 = tz_.c(v6);
lbl38:
            // 2 sources

            var12_8 = v2;
            return var12_8;
        }
        finally {
            tz_.b.unlock();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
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
    private static boolean c(Object[] objectArray) {
        Object object;
        int n = (Integer)objectArray[0];
        ItemStack itemStack = (ItemStack)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = c ^ l) ^ 0x682AE8F7CF41L;
        CallSite callSite = StringDecryptor.a("r", (long)2907382998535750424L, (long)l);
        try {
            if (a.isEmpty()) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Iterator iterator = a.iterator();
        while (iterator.hasNext()) {
            block59: {
                block58: {
                    int n10;
                    object = (tA)iterator.next();
                    try {
                        n10 = ((tA)object).a;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (n10 != n) continue;
                    try {
                        if (((tA)object).b.getItem() != itemStack.getItem()) continue;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    int n11 = itemStack.getCount();
                    int n12 = ((tA)object).b.getCount();
                    try {
                        if (n11 == n12) break block58;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (tz_.l.player == null) break block58;
                    int n13 = ((tA)object).e;
                    ItemStack itemStack2 = tz_.l.player.inventoryMenu.getSlot(n13).getItem();
                    if (itemStack2.getItem() == itemStack.getItem()) {
                        int n14 = itemStack2.getCount();
                        int n15 = n14 - (n12 - n11);
                        if (n15 <= 0) {
                            tz_.l.player.inventoryMenu.getSlot(n13).setByPlayer(ItemStack.EMPTY);
                        } else {
                            itemStack2.setCount(n15);
                        }
                        if (tB.b || tB.c) {
                            Object[] objectArray2 = new Object[3];
                            objectArray2[2] = l10;
                            objectArray2[1] = new Object[0];
                            objectArray2[0] = "[SilentQ @%d] COUNT FIX clientSlot %d: %d -> %d (server=%d, expected=%d)".formatted(tz_.l.player.tickCount, n13, n14, Math.max(0, n15), n11, n12);
                            ChatUtility.c(objectArray2);
                        }
                    }
                }
                if (tB.b || tB.c) {
                    try {
                        if (tz_.l.player == null) break block59;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = l10;
                    objectArray3[1] = new Object[0];
                    objectArray3[0] = "[SilentQ @%d] CANCEL slot %d = %s (matched %s@%d, remaining=%d)".formatted(tz_.l.player.tickCount, n, StringDecryptor.a("\u00fd", (Object)itemStack.getHoverName(), (long)3006071917839985792L, (long)l), ((tA)object).d, ((tA)object).c, a.size() - 1);
                    ChatUtility.c(objectArray3);
                }
            }
            iterator.remove();
            return true;
        }
        if (!tB.b) {
            if (!tB.c) return false;
        }
        if (tz_.l.player == null) return false;
        object = new StringBuilder();
        int n16 = 0;
        while (true) {
            tA tA2;
            block60: {
                if (n16 >= a.size()) {
                    Object[] objectArray4 = new Object[3];
                    objectArray4[2] = l10;
                    objectArray4[1] = new Object[0];
                    objectArray4[0] = "[SilentQ @%d] PASS slot %d = %s (no match in %d entries: [%s])".formatted(tz_.l.player.tickCount, n, StringDecryptor.a("\u00fd", (Object)itemStack.getHoverName(), (long)3006071917839985792L, (long)l), a.size(), object);
                    ChatUtility.c(objectArray4);
                    return false;
                }
                tA2 = (tA)a.get(n16);
                try {
                    if (n16 <= 0) break block60;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                ((StringBuilder)object).append(", ");
            }
            ((StringBuilder)object).append("s%d=%s(%s)".formatted(tA2.a, StringDecryptor.a("\u00fd", (Object)tA2.b.getHoverName(), (long)3006071917839985792L, (long)l), tA2.d));
            ++n16;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        int n = (Integer)objectArray[1];
        ItemStack itemStack = (ItemStack)objectArray[2];
        long l10 = l = c ^ l;
        long l11 = l10 ^ 0x66378C1B57B5L;
        long l12 = l10 ^ 0x3FE2DF952A6EL;
        long l13 = l10 ^ 0x2D41BB932E44L;
        CallSite callSite = StringDecryptor.a("r", (long)-3906251895590542709L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        if (!tz_.a(objectArray2)) {
            return false;
        }
        int n10 = n >= 0 && n < 9 ? 36 + n : (n >= 9 && n <= 35 ? n : n);
        b.lock();
        try {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l13;
            tz_.c(objectArray3);
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = l12;
            objectArray4[1] = itemStack;
            objectArray4[0] = n10;
            boolean bl = tz_.c(objectArray4);
            return bl;
        }
        finally {
            b.unlock();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        c = 19880767114237L;
        f = new HashMap(13);
        a = new ArrayList();
        b = new ReentrantLock();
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

