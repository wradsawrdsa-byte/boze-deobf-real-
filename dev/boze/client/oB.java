/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.lB;
import dev.boze.client.lK;
import dev.boze.client.oh_;
import dev.boze.client.oz_;
import dev.boze.client.sL;
import dev.boze.client.tB;
import java.lang.invoke.CallSite;
import java.util.function.Predicate;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oB
implements MinecraftAccess {
    public static final Predicate a;
    public static final Predicate b;
    private static final long c;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static float a(ItemStack itemStack) {
        float f;
        boolean bl;
        int n;
        long l;
        block22: {
            block23: {
                block20: {
                    block21: {
                        long l10 = c ^ 0x2BEB1F67A5FCL;
                        l = l10 ^ 0x363208053DFEL;
                        n = oz_.b();
                        try {
                            bl = itemStack.isEmpty();
                            if (n != 0) break block20;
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
                            if (!bl) break block21;
                            return -1.0f;
                        }
                    }
                    bl = itemStack.is(ItemTags.SPEARS);
                }
                try {
                    if (n != 0) break block22;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
                {
                    if (!bl) break block23;
                    return -1.0f;
                }
            }
            try {
                bl = itemStack.getItem() instanceof EndCrystalItem;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        try {
            if (bl) {
                return -1.0f;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = itemStack;
        objectArray[0] = l;
        float f5 = sL.j(objectArray);
        try {
            f = f5;
            if (n != 0) return f;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException4) {
                throw new RuntimeException(matchException4);
            }
        }
        {
            if (!(f > 0.0f)) return -1.0f;
        }
        f = f5;
        return f;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        lB lB2;
        block9: {
            long l = (Long)objectArray[0];
            l = c ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)81803612483241844L, (long)l);
            if (oB.l.player.getOffhandItem().getItem() == Items.END_CRYSTAL) return true;
            try {
                lB2 = lB.x;
                if (l < 0L || callSite == false) break block9;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (StringDecryptor.a("\u00fd", (Object)lB2, (Object)new Object[0], (long)115601808383813639L, (long)l) == false) return false;
            lB2 = lB.x;
        }
        if (lB2.ai != Items.END_CRYSTAL) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = c ^ l;
        long l11 = l10 ^ 0x90610B27C6EL;
        long l12 = l10 ^ 0x1287D87C0144L;
        long l13 = l10 ^ 0x345B8B94E732L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l12;
        if (!tB.c(objectArray2)) return;
        try {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            if (tB.a(objectArray3) != lK.x) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        StringDecryptor.a("\u00fd", (Object)lK.x.C, (Object)new Object[0], (long)-4010117760211163858L, (long)l);
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l13;
        objectArray4[0] = lK.x;
        tB.i(objectArray4);
    }

    static {
        c = 44751149471843L;
        a = itemStack -> itemStack.getItem() instanceof EndCrystalItem;
        b = itemStack -> itemStack.is(ItemTags.SWORDS);
    }
}

