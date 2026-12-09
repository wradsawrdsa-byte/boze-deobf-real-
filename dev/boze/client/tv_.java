/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.mixin.HandledScreenAccessor;
import dev.boze.client.mixin.MountScreenHandlerAccessor;
import java.lang.invoke.CallSite;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.BiPredicate;
import java.util.stream.Collectors;
import net.minecraft.client.gui.screens.inventory.CreativeModeInventoryScreen;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.equine.AbstractChestedHorse;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.equine.SkeletonHorse;
import net.minecraft.world.entity.animal.equine.ZombieHorse;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.BeaconMenu;
import net.minecraft.world.inventory.BlastFurnaceMenu;
import net.minecraft.world.inventory.BrewingStandMenu;
import net.minecraft.world.inventory.CartographyTableMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.inventory.DispenserMenu;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.inventory.FurnaceMenu;
import net.minecraft.world.inventory.GrindstoneMenu;
import net.minecraft.world.inventory.HopperMenu;
import net.minecraft.world.inventory.HorseInventoryMenu;
import net.minecraft.world.inventory.InventoryMenu;
import net.minecraft.world.inventory.LecternMenu;
import net.minecraft.world.inventory.LoomMenu;
import net.minecraft.world.inventory.MerchantMenu;
import net.minecraft.world.inventory.ShulkerBoxMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.SmithingMenu;
import net.minecraft.world.inventory.SmokerMenu;
import net.minecraft.world.inventory.StonecutterMenu;
import net.minecraft.world.phys.Vec2;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tv_
implements MinecraftAccess {
    private static final long a = 115018651866798L;
    private static final Map d = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static int a(Object[] objectArray) {
        int n = (Integer)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = a ^ l;
        long l11 = l10 ^ 0xEAD3AB06E4L;
        long l12 = l10 ^ 0x6DAE3E7952D9L;
        long l13 = l10 ^ 0x113E701D6262L;
        long l14 = l10 ^ 0x315DDFFEB103L;
        long l15 = l10 ^ 0x609DBBDB856FL;
        long l16 = l10 ^ 0xB679B3B3784L;
        long l17 = l10 ^ 0x4737A62DF2C7L;
        long l18 = l10 ^ 0x87FE6A899A7L;
        long l19 = l10 ^ 0xA5840BD6A60L;
        long l20 = l10 ^ 0x2E276D70C90DL;
        long l21 = l10 ^ 0x23ABDACB7AE3L;
        long l22 = l10 ^ 0x432F8F54EB7L;
        long l23 = l10 ^ 0x7C5559C44086L;
        long l24 = l10 ^ 0x78170BAA2F02L;
        long l25 = l10 ^ 0x671A09466ABAL;
        long l26 = l10 ^ 0x70B4BE4C3C5DL;
        long l27 = l10 ^ 0x3B4674476D3CL;
        long l28 = l10 ^ 0x45CA0753A5C4L;
        CallSite callSite = StringDecryptor.a("r", (long)-4402045572323620088L, (long)l);
        LocalPlayer localPlayer = tv_.l.player;
        if (callSite != null) {
            try {
                if (localPlayer == null) {
                    return -1;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            localPlayer = tv_.l.player;
        }
        AbstractContainerMenu abstractContainerMenu = localPlayer.containerMenu;
        int n10 = abstractContainerMenu instanceof InventoryMenu;
        if (callSite != null) {
            block139: {
                try {
                    if (n10 == 0) break block139;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l11;
                objectArray2[0] = n;
                return tv_.b(objectArray2);
            }
            n10 = abstractContainerMenu instanceof CreativeModeInventoryScreen.ItemPickerMenu;
        }
        if (callSite != null) {
            block140: {
                try {
                    if (n10 == 0) break block140;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l28;
                objectArray3[0] = n;
                return tv_.c(objectArray3);
            }
            n10 = abstractContainerMenu instanceof ChestMenu;
        }
        if (callSite != null) {
            block141: {
                try {
                    if (n10 == 0) break block141;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = ((ChestMenu)abstractContainerMenu).getRowCount();
                objectArray4[1] = n;
                objectArray4[0] = l15;
                return tv_.d(objectArray4);
            }
            n10 = abstractContainerMenu instanceof CraftingMenu;
        }
        if (callSite != null) {
            block142: {
                try {
                    if (n10 == 0) break block142;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = n;
                objectArray5[0] = l12;
                return tv_.e(objectArray5);
            }
            n10 = abstractContainerMenu instanceof FurnaceMenu;
        }
        if (callSite != null) {
            block143: {
                try {
                    if (n10 == 0) break block143;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray6 = new Object[2];
                objectArray6[1] = n;
                objectArray6[0] = l17;
                return tv_.f(objectArray6);
            }
            n10 = abstractContainerMenu instanceof BlastFurnaceMenu;
        }
        if (callSite != null) {
            block144: {
                try {
                    if (n10 == 0) break block144;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = n;
                objectArray7[0] = l17;
                return tv_.f(objectArray7);
            }
            n10 = abstractContainerMenu instanceof SmokerMenu;
        }
        if (callSite != null) {
            block145: {
                try {
                    if (n10 == 0) break block145;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = n;
                objectArray8[0] = l17;
                return tv_.f(objectArray8);
            }
            n10 = abstractContainerMenu instanceof DispenserMenu;
        }
        if (callSite != null) {
            block146: {
                try {
                    if (n10 == 0) break block146;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = n;
                objectArray9[0] = l16;
                return tv_.g(objectArray9);
            }
            n10 = abstractContainerMenu instanceof EnchantmentMenu;
        }
        if (callSite != null) {
            block147: {
                try {
                    if (n10 == 0) break block147;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray10 = new Object[2];
                objectArray10[1] = n;
                objectArray10[0] = l24;
                return tv_.h(objectArray10);
            }
            n10 = abstractContainerMenu instanceof BrewingStandMenu;
        }
        if (callSite != null) {
            block148: {
                try {
                    if (n10 == 0) break block148;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray11 = new Object[2];
                objectArray11[1] = n;
                objectArray11[0] = l25;
                return tv_.i(objectArray11);
            }
            n10 = abstractContainerMenu instanceof MerchantMenu;
        }
        if (callSite != null) {
            block149: {
                try {
                    if (n10 == 0) break block149;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray12 = new Object[2];
                objectArray12[1] = n;
                objectArray12[0] = l18;
                return tv_.j(objectArray12);
            }
            n10 = abstractContainerMenu instanceof BeaconMenu;
        }
        if (callSite != null) {
            block150: {
                try {
                    if (n10 == 0) break block150;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray13 = new Object[2];
                objectArray13[1] = l19;
                objectArray13[0] = n;
                return tv_.k(objectArray13);
            }
            n10 = abstractContainerMenu instanceof AnvilMenu;
        }
        if (callSite != null) {
            block151: {
                try {
                    if (n10 == 0) break block151;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray14 = new Object[2];
                objectArray14[1] = l22;
                objectArray14[0] = n;
                return tv_.l(objectArray14);
            }
            n10 = abstractContainerMenu instanceof HopperMenu;
        }
        if (callSite != null) {
            block152: {
                try {
                    if (n10 == 0) break block152;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray15 = new Object[2];
                objectArray15[1] = n;
                objectArray15[0] = l23;
                return tv_.m(objectArray15);
            }
            n10 = abstractContainerMenu instanceof ShulkerBoxMenu;
        }
        if (callSite != null) {
            block153: {
                try {
                    if (n10 == 0) break block153;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray16 = new Object[3];
                objectArray16[2] = 3;
                objectArray16[1] = n;
                objectArray16[0] = l15;
                return tv_.d(objectArray16);
            }
            n10 = abstractContainerMenu instanceof HorseInventoryMenu;
        }
        if (callSite != null) {
            block154: {
                try {
                    if (n10 == 0) break block154;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray17 = new Object[3];
                objectArray17[2] = l26;
                objectArray17[1] = n;
                objectArray17[0] = abstractContainerMenu;
                return tv_.n(objectArray17);
            }
            n10 = abstractContainerMenu instanceof CartographyTableMenu;
        }
        if (callSite != null) {
            block155: {
                try {
                    if (n10 == 0) break block155;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray18 = new Object[2];
                objectArray18[1] = n;
                objectArray18[0] = l21;
                return tv_.o(objectArray18);
            }
            n10 = abstractContainerMenu instanceof GrindstoneMenu;
        }
        if (callSite != null) {
            block156: {
                try {
                    if (n10 == 0) break block156;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray19 = new Object[2];
                objectArray19[1] = n;
                objectArray19[0] = l13;
                return tv_.p(objectArray19);
            }
            n10 = abstractContainerMenu instanceof SmithingMenu;
        }
        if (callSite != null) {
            block157: {
                try {
                    if (n10 == 0) break block157;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray20 = new Object[2];
                objectArray20[1] = l14;
                objectArray20[0] = n;
                return tv_.q(objectArray20);
            }
            n10 = abstractContainerMenu instanceof LecternMenu;
        }
        if (callSite != null) {
            try {
                if (n10 != 0) {
                    return tv_.r(new Object[0]);
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            n10 = abstractContainerMenu instanceof LoomMenu;
        }
        if (callSite != null) {
            block158: {
                try {
                    if (n10 == 0) break block158;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray21 = new Object[2];
                objectArray21[1] = n;
                objectArray21[0] = l27;
                return tv_.s(objectArray21);
            }
            n10 = abstractContainerMenu instanceof StonecutterMenu;
        }
        if (callSite == null) return n10;
        try {
            if (n10 == 0) return -1;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray22 = new Object[2];
        objectArray22[1] = l20;
        objectArray22[0] = n;
        return tv_.t(objectArray22);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int b(Object[] objectArray) {
        int n;
        int n10;
        block12: {
            CallSite callSite;
            block10: {
                long l;
                block11: {
                    n10 = (Integer)objectArray[0];
                    long l10 = (Long)objectArray[1];
                    long l11 = l10 = a ^ l10;
                    long l12 = l11 ^ 0x7F5FF17C5999L;
                    l = l11 ^ 0x7FDA6756ECF6L;
                    callSite = StringDecryptor.a("r", (long)-3268871635614442686L, (long)l10);
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = n10;
                    objectArray2[0] = l12;
                    n = tv_.a(objectArray2);
                    if (callSite == null) break block10;
                    if (n == 0) break block11;
                    return 36 + n10;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = n10;
                objectArray3[0] = l;
                n = tv_.c(objectArray3) ? 1 : 0;
            }
            if (callSite == null) return n;
            if (n == 0) break block12;
            return 5 + (n10 - 36);
        }
        n = n10;
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int c(Object[] objectArray) {
        int n;
        long l;
        int n10;
        block5: {
            n10 = (Integer)objectArray[0];
            long l10 = (Long)objectArray[1];
            l = (l10 = a ^ l10) ^ 0x2DBB091BB58EL;
            CallSite callSite = StringDecryptor.a("r", (long)8179354624313096290L, (long)l10);
            n = tv_.l.gui.screen() instanceof CreativeModeInventoryScreen;
            if (callSite == null) return n;
            if (n != 0) break block5;
            return -1;
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = n10;
        n = tv_.b(objectArray2);
        return n;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int d(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        int n11;
        block10: {
            long l;
            block11: {
                long l10 = (Long)objectArray[0];
                n11 = (Integer)objectArray[1];
                n10 = (Integer)objectArray[2];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x1F28990CDA12L;
                l = l11 ^ 0x76DBA75022ADL;
                callSite = StringDecryptor.a("r", (long)5848419885937940681L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n11;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return (n10 + 3) * 9 + n11;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n11;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return n10 * 9 + (n11 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int e(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                long l10 = (Long)objectArray[0];
                n10 = (Integer)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x121B1CAE0DA4L;
                l = l11 ^ 0x7BE822F2F51BL;
                callSite = StringDecryptor.a("r", (long)-8746043433786044545L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 37 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return n10 + 1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int f(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                long l10 = (Long)objectArray[0];
                n10 = (Integer)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x388284FAADBAL;
                l = l11 ^ 0x5171BAA65505L;
                callSite = StringDecryptor.a("r", (long)2774750962087047009L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 30 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return 3 + (n10 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int g(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                long l10 = (Long)objectArray[0];
                n10 = (Integer)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x74D2B9EC68F9L;
                l = l11 ^ 0x1D2187B09046L;
                callSite = StringDecryptor.a("r", (long)-2034878142714615262L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 36 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return n10;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int h(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                long l10 = (Long)objectArray[0];
                n10 = (Integer)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x7A2297D707FL;
                l = l11 ^ 0x6E51172188C0L;
                callSite = StringDecryptor.a("r", (long)-340907510777449820L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 29 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return 2 + (n10 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int i(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                long l10 = (Long)objectArray[0];
                n10 = (Integer)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x18AF2B9135C7L;
                l = l11 ^ 0x715C15CDCD78L;
                callSite = StringDecryptor.a("r", (long)-4684652488409434340L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 32 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return 5 + (n10 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int j(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                long l10 = (Long)objectArray[0];
                n10 = (Integer)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x77CAC47FC6DAL;
                l = l11 ^ 0x1E39FA233E65L;
                callSite = StringDecryptor.a("r", (long)5611953545841099777L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 30 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return 3 + (n10 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int k(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                n10 = (Integer)objectArray[0];
                long l10 = (Long)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x75ED626A351DL;
                l = l11 ^ 0x1C1E5C36CDA2L;
                callSite = StringDecryptor.a("r", (long)-4744920286463281210L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 28 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return 1 + (n10 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int l(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                n10 = (Integer)objectArray[0];
                long l10 = (Long)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x7B87DA2211CAL;
                l = l11 ^ 0x1274E47EE975L;
                callSite = StringDecryptor.a("r", (long)-7281856289388915951L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 30 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return 3 + (n10 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int m(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                long l10 = (Long)objectArray[0];
                n10 = (Integer)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x3E07B131FFBL;
                l = l11 ^ 0x6A13454FE744L;
                callSite = StringDecryptor.a("r", (long)-7727932669191348960L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 32 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return 5 + (n10 - 9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static int n(Object[] objectArray) {
        int n;
        boolean bl;
        boolean bl2;
        long l;
        int n10;
        block51: {
            int n11;
            LivingEntity livingEntity;
            long l10;
            block50: {
                block49: {
                    AbstractContainerMenu abstractContainerMenu = (AbstractContainerMenu)objectArray[0];
                    n10 = (Integer)objectArray[1];
                    long l11 = (Long)objectArray[2];
                    long l12 = l11 = a ^ l11;
                    l10 = l12 ^ 0xF019C9B6320L;
                    l = l12 ^ 0x66F2A2C79B9FL;
                    livingEntity = ((MountScreenHandlerAccessor)((Object)abstractContainerMenu)).getMount();
                    CallSite callSite = StringDecryptor.a("r", (long)-1721550644373954053L, (long)l11);
                    if (livingEntity instanceof Llama) {
                        int n12 = ((Llama)livingEntity).getStrength();
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = n10;
                        objectArray2[0] = l10;
                        try {
                            if (tv_.a(objectArray2)) {
                                return 2 + 3 * n12 + 28 + n10;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = n10;
                        objectArray3[0] = l;
                        if (!tv_.b(objectArray3)) return -1;
                        return 2 + 3 * n12 + 1 + (n10 - 9);
                    }
                    if (!(livingEntity instanceof Horse)) {
                        boolean bl3;
                        try {
                            bl3 = livingEntity instanceof SkeletonHorse;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (bl3) break block49;
                        boolean bl4 = livingEntity instanceof ZombieHorse;
                        if (!bl4) break block50;
                    }
                }
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = n10;
                objectArray4[0] = l10;
                if (!tv_.a(objectArray4)) {
                    Object[] objectArray5 = new Object[2];
                    objectArray5[1] = n10;
                    objectArray5[0] = l;
                    if (!tv_.b(objectArray5)) return -1;
                    return 2 + (n10 - 9);
                }
                return 29 + n10;
            }
            if (!(livingEntity instanceof AbstractChestedHorse)) return -1;
            bl2 = ((AbstractChestedHorse)livingEntity).hasChest();
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = n10;
            objectArray6[0] = l10;
            try {
                if (!tv_.a(objectArray6)) break block51;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl5 = bl2;
            if (bl5) {
                n11 = 44;
                return n11 + n10;
            }
            n11 = 29;
            return n11 + n10;
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = n10;
        objectArray7[0] = l;
        if (!tv_.b(objectArray7)) return -1;
        try {
            bl = bl2;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (bl) {
            n = 17;
            return n + (n10 - 9);
        }
        n = 2;
        return n + (n10 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int o(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                long l10 = (Long)objectArray[0];
                n10 = (Integer)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x5C1EF81C259EL;
                l = l11 ^ 0x35EDC640DD21L;
                callSite = StringDecryptor.a("r", (long)-5862136609470044347L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 30 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return 3 + (n10 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int p(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                long l10 = (Long)objectArray[0];
                n10 = (Integer)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x6E8B52CA3D1FL;
                l = l11 ^ 0x7786C96C5A0L;
                callSite = StringDecryptor.a("r", (long)-5321931747801186364L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 30 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return 3 + (n10 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int q(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                n10 = (Integer)objectArray[0];
                long l10 = (Long)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x4EE8FD29EE7EL;
                l = l11 ^ 0x271BC37516C1L;
                callSite = StringDecryptor.a("r", (long)7297400562684554405L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 31 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return 4 + (n10 - 9);
    }

    private static int r(Object[] objectArray) {
        return -1;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int s(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                long l10 = (Long)objectArray[0];
                n10 = (Integer)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x44F356903241L;
                l = l11 ^ 0x2D0068CCCAFEL;
                callSite = StringDecryptor.a("r", (long)-5081580739423260518L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 31 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return 4 + (n10 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int t(Object[] objectArray) {
        int n;
        CallSite callSite;
        int n10;
        block10: {
            long l;
            block11: {
                n10 = (Integer)objectArray[0];
                long l10 = (Long)objectArray[1];
                long l11 = l10 = a ^ l10;
                long l12 = l11 ^ 0x51924FA79670L;
                l = l11 ^ 0x386171FB6ECFL;
                callSite = StringDecryptor.a("r", (long)2110935180071015595L, (long)l10);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = n10;
                objectArray2[0] = l12;
                n = tv_.a(objectArray2);
                if (callSite == null) break block10;
                if (n == 0) break block11;
                return 29 + n10;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = n10;
            objectArray3[0] = l;
            n = tv_.b(objectArray3) ? 1 : 0;
        }
        if (callSite == null) return n;
        if (n == 0) return -1;
        return 2 + (n10 - 9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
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

    // removed duplicate method
}

