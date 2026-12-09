/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.d7;
import dev.boze.client.ei_;
import dev.boze.client.k4;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.od_;
import dev.boze.client.sH;
import dev.boze.client.to_;
import dev.boze.client.uT;
import dev.boze.client.uW;
import dev.boze.client.uY;
import dev.boze.client.ug_;
import dev.boze.client.vc_;
import java.lang.invoke.CallSite;
import java.lang.management.ManagementFactory;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.IdentifierException;
import net.minecraft.SharedConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.ClientPacketListener;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.NonNullList;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.GameType;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.meteordev.starscript.Script;
import org.meteordev.starscript.StandardLib;
import org.meteordev.starscript.Starscript;
import org.meteordev.starscript.compiler.Compiler;
import org.meteordev.starscript.compiler.Parser;
import org.meteordev.starscript.utils.Error;
import org.meteordev.starscript.utils.StarscriptError;
import org.meteordev.starscript.value.Value;
import org.meteordev.starscript.value.ValueMap;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uQ
implements MinecraftAccess {
    public static final Starscript a;
    private static final BlockPos.MutableBlockPos b;
    private static String c;
    private static String d;
    private static int e;
    private static final ValueMap f;
    private static final Random g;
    private static int[] h;
    private static final long i;
    private static final Map m;

    public static void a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = i ^ l;
        long l11 = l10 ^ 0x4273C667D845L;
        long l12 = l10 ^ 0x6025FA47292FL;
        long l13 = l10 ^ 0x2A0FD1607CCL;
        long l14 = l10 ^ 0x450A548D6FE3L;
        long l15 = l10 ^ 0x2E6D0CB8098BL;
        long l16 = l10 ^ 0xB3514111F9FL;
        long l17 = l10 ^ 0x423E58A1473DL;
        long l18 = l10 ^ 0x189E96B9DCFAL;
        long l19 = l10 ^ 0x77F84D57B98EL;
        long l20 = l10 ^ 0xB863013AD64L;
        long l21 = l10 ^ 0x253096EEE383L;
        long l22 = l10 ^ 0x66EBFD5CB809L;
        long l23 = l10 ^ 0x588BC6DE7DEDL;
        long l24 = l10 ^ 0x1BFCEC4D7F04L;
        long l25 = l10 ^ 0x1CF9616B13E4L;
        long l26 = l10 ^ 0x4B6EA350468EL;
        long l27 = l10 ^ 0x4185B6CC0F1BL;
        long l28 = l10 ^ 0x420EF07B1D67L;
        long l29 = l10 ^ 0x73687FF2ECBL;
        long l30 = l10 ^ 0x4C9E53E740ECL;
        StandardLib.init(a);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l20;
        uQ.b(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        uQ.c(objectArray3);
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l26;
        uQ.d(objectArray4);
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l12;
        uQ.e(objectArray5);
        Object[] objectArray6 = new Object[1];
        objectArray6[0] = l23;
        uQ.f(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l28;
        uQ.g(objectArray7);
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l27;
        uQ.h(objectArray8);
        Object[] objectArray9 = new Object[1];
        objectArray9[0] = l14;
        uQ.i(objectArray9);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l18;
        uQ.j(objectArray10);
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = l19;
        uQ.k(objectArray11);
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = l29;
        uQ.l(objectArray12);
        Object[] objectArray13 = new Object[1];
        objectArray13[0] = l22;
        uQ.m(objectArray13);
        Object[] objectArray14 = new Object[1];
        objectArray14[0] = l30;
        uQ.n(objectArray14);
        Object[] objectArray15 = new Object[1];
        objectArray15[0] = l24;
        uQ.o(objectArray15);
        Object[] objectArray16 = new Object[1];
        objectArray16[0] = l21;
        uQ.p(objectArray16);
        Object[] objectArray17 = new Object[1];
        objectArray17[0] = l16;
        uQ.q(objectArray17);
        Object[] objectArray18 = new Object[1];
        objectArray18[0] = l13;
        uQ.r(objectArray18);
        Object[] objectArray19 = new Object[1];
        objectArray19[0] = l17;
        uQ.s(objectArray19);
        Object[] objectArray20 = new Object[1];
        objectArray20[0] = l25;
        uQ.t(objectArray20);
        if (sH.a()) {
            Object[] objectArray21 = new Object[1];
            objectArray21[0] = l15;
            uQ.v(objectArray21);
        }
    }

    private static void b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.b>", SharedConstants.getCurrentVersion().name());
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.b>", () -> Value.number(((MinecraftClientAccessor)((Object)l)).callGetCurrentFps()));
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.b>", () -> Value.number(ug_.a.b));
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.b>", () -> Value.string(LocalTime.now().withNano(0).format(DateTimeFormatter.ofPattern("HH:mm"))));
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.b>", () -> Value.string(LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE)));
    }

    private static void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", "<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>").set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", ei_.a).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", () -> {
            String string;
            block3: {
                block2: {
                    long l = i ^ 0x3F6FF6201173L;
                    int[] nArray = uQ.b();
                    try {
                        if (Boze.b != null) break block2;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    string = "";
                    break block3;
                }
                string = Boze.b;
            }
            return Value.string(string);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", () -> Value.string(k4.x.y.b(new Object[0]))).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", () -> {
            double d;
            block5: {
                od_ od_2;
                long l = i ^ 0x405A4ED40EDFL;
                int[] nArray = uQ.b();
                try {
                    od_2 = Boze.a(new Object[0]);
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
                    if (od_2 != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = Boze.a((Object[])new Object[0]).a.size();
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", uQ::a).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", uQ::a).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", uQ::b).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.c>", uQ::c));
    }

    private static Value a() {
        long l = i ^ 0x3FCE5F142BAL;
        int[] nArray = uQ.b();
        try {
            if (Boze.a(new Object[0]) == null) {
                return Value.number(0.0);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        int n = 0;
        for (Module module : Boze.a((Object[])new Object[0]).a) {
            try {
                if (!module.m(new Object[0])) continue;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            ++n;
        }
        return Value.number(n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value a(Starscript starscript, int n) {
        boolean bl;
        block13: {
            Module module;
            block14: {
                long l;
                block12: {
                    od_ od_2;
                    long l10 = i ^ 0x180B1D0B105CL;
                    l = l10 ^ 0x72E5FFBC1FB6L;
                    int[] nArray = uQ.b();
                    try {
                        if (n != 1) {
                            starscript.error("boze.is_active() requires 1 argument, got %d.", n);
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        od_2 = Boze.a(new Object[0]);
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
                        if (od_2 != null) break block12;
                    }
                    module = null;
                    break block14;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = starscript.popString("Argument to boze.is_active() must be a string.");
                objectArray[0] = l;
                module = Boze.a(new Object[0]).a(objectArray);
            }
            Module module2 = module;
            try {
                if (module2 == null) break block13;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (!module2.m(new Object[0])) break block13;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            bl = true;
            return Value.bool(bl);
        }
        bl = false;
        return Value.bool(bl);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value b(Starscript starscript, int n) {
        String string;
        String string2;
        block19: {
            Module module;
            long l;
            block20: {
                long l10;
                block17: {
                    od_ od_2;
                    long l11;
                    long l12 = l11 = i ^ 0x1E58F73F2744L;
                    l10 = l12 ^ 0x74B6158828AEL;
                    l = l12 ^ 0x2921E9E5F434L;
                    int[] nArray = uQ.b();
                    try {
                        if (n != 1) {
                            starscript.error("boze.module_info() requires 1 argument, got %d.", n);
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        od_2 = Boze.a(new Object[0]);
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
                        if (od_2 != null) break block17;
                    }
                    module = null;
                    break block20;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = starscript.popString("Argument to boze.module_info() must be a string.");
                objectArray[0] = l10;
                module = Boze.a(new Object[0]).a(objectArray);
            }
            Module module2 = module;
            try {
                if (module2 == null) return Value.string("");
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                try {
                    if (!module2.m(new Object[0])) {
                        return Value.string("");
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            string2 = module2.b(objectArray);
            try {
                if (string2 != null) break block19;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            string = "";
            return Value.string(string);
        }
        string = string2;
        return Value.string(string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value c(Starscript starscript, int n) {
        boolean bl;
        Object object;
        block37: {
            block36: {
                block35: {
                    Object object2;
                    Option option;
                    Module module;
                    String string;
                    String string2;
                    long l;
                    block34: {
                        Module module2;
                        Module module3;
                        block38: {
                            long l10;
                            block33: {
                                od_ od_2;
                                long l11;
                                long l12 = l11 = i ^ 0x1C84D0505599L;
                                l10 = l12 ^ 0x766A32E75A73L;
                                l = l12 ^ 0x791CCDC35A79L;
                                int[] nArray = uQ.b();
                                try {
                                    if (n != 2) {
                                        starscript.error("boze.get_setting() requires 2 arguments, got %d.", n);
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                string2 = starscript.popString("Second argument to boze.get_setting() must be a string.");
                                string = starscript.popString("First argument to boze.get_setting() must be a string.");
                                try {
                                    od_2 = Boze.a(new Object[0]);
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
                                    if (od_2 != null) break block33;
                                }
                                module3 = null;
                                break block38;
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = string;
                            objectArray[0] = l10;
                            module3 = Boze.a(new Object[0]).a(objectArray);
                        }
                        module = module3;
                        try {
                            module2 = module;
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
                            if (module2 != null) break block34;
                        }
                        starscript.error("Unknown module: %s", string);
                        return Value.null_();
                    }
                    Iterator iterator = module.a(new Object[0]).iterator();
                    while (true) {
                        String string3;
                        if (!iterator.hasNext()) {
                            starscript.error("Unknown setting '%s' on module '%s'.", string2, string);
                            return Value.null_();
                        }
                        option = (Option)iterator.next();
                        try {
                            try {
                                string3 = option.a;
                                continue;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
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
                            if (!string3.equalsIgnoreCase(string2)) continue;
                        }
                        break;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    object = option.a(objectArray);
                    try {
                        object2 = object;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException5) {
                            throw new RuntimeException(matchException5);
                        }
                    }
                    {
                        if (object2 != null) break block35;
                        return Value.null_();
                    }
                }
                try {
                    if (!(object instanceof Boolean)) break block36;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Boolean bl2 = (Boolean)object;
                return Value.bool(bl2);
            }
            try {
                if (!(object instanceof Number)) break block37;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Number number = (Number)object;
            return Value.number(number.doubleValue());
        }
        try {
            bl = object instanceof List;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (!bl) return Value.string(object.toString());
        List list = (List)object;
        return Value.number(list.size());
    }

    private static void d(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> Value.string(l.getUser().getName())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> Value.string(l.getUser().getName())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            String string;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x5E47A75E3FDBL;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                string = "";
                return Value.string(string);
            }
            string = uQ.l.player.getStringUUID();
            return Value.string(string);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x85E00141EA2L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = (double)uQ.l.player.getHealth();
            d = uQ.b(objectArray);
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x8810E993A67L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = (double)uQ.l.player.getMaxHealth();
            d = uQ.b(objectArray);
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x46265CAE2743L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = (double)uQ.l.player.getAbsorptionAmount();
            d = uQ.b(objectArray);
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x2DCE9920DA00L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.player.getFoodData().getFoodLevel();
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x6DAC6C9E7FD1L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = (double)uQ.l.player.getFoodData().getSaturationLevel();
            d = uQ.b(objectArray);
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x2943EE03F8B7L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.player.getAirSupply();
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x8FC6B14A49EL;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.player.getArmorValue();
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", uQ::c).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x1050100C8DF8L;
            long l10 = l ^ 0x514C72A35979L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            return Value.string(uQ.a(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x7A1CCA2BA299L;
            long l10 = l ^ 0x6028358C6AD4L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            return Value.string(uQ.b(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", uQ::e).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x4A7956A07A94L;
            long l10 = l ^ 0x125814918347L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = false;
            return uQ.e(objectArray);
        }).set("x", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x4E8265233EC5L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = uQ.l.player.getX();
            d = uQ.c(objectArray);
            return Value.number(d);
        }).set("y", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x35B836DF22C8L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = uQ.l.player.getY();
            d = uQ.c(objectArray);
            return Value.number(d);
        }).set("z", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x517684C14038L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = uQ.l.player.getZ();
            d = uQ.c(objectArray);
            return Value.number(d);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x4D2F0DB66786L;
            long l10 = l ^ 0x150E4F879E55L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = true;
            return uQ.e(objectArray);
        }).set("x", () -> {
            long l = i ^ 0x56548FDB01AEL;
            long l10 = l ^ 0x69A81816E701L;
            Object[] objectArray = new Object[2];
            objectArray[1] = false;
            objectArray[0] = l10;
            return uQ.c(objectArray);
        }).set("y", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x56209A6F1832L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = uQ.l.player.getY();
            d = uQ.c(objectArray);
            return Value.number(d);
        }).set("z", () -> {
            long l = i ^ 0x5DAAAA511CB5L;
            long l10 = l ^ 0x7589B9E150ECL;
            Object[] objectArray = new Object[2];
            objectArray[1] = false;
            objectArray[0] = l10;
            return uQ.d(objectArray);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x30F51F82E8FAL;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (localPlayer != null) break block5;
                return Value.string("");
            }
            BlockPos blockPos = uQ.l.player.blockPosition();
            return Value.string(String.format("X: %d Y: %d Z: %d", blockPos.getX(), blockPos.getY(), blockPos.getZ()));
        }).set("x", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x5D6B6444FEDAL;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.player.getBlockX();
            return Value.number(d);
        }).set("y", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x2E95F3238206L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.player.getBlockY();
            return Value.number(d);
        }).set("z", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x7A40D670231DL;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.player.getBlockZ();
            return Value.number(d);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x263BC48F1B7FL;
            long l10 = l ^ 0x7CE845BBA768L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = false;
            return uQ.a(objectArray);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x64A2F70DD10L;
            long l10 = l ^ 0x6D97C4C6FB36L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = false;
            return uQ.b(objectArray);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            float f;
            long l;
            long l10;
            block6: {
                block5: {
                    LocalPlayer localPlayer;
                    long l11;
                    long l12 = l11 = i ^ 0x549EEED52F89L;
                    l10 = l12 ^ 0x53E44B69A175L;
                    l = l12 ^ 0x53CE57726EB3L;
                    int[] nArray = uQ.b();
                    try {
                        localPlayer = uQ.l.player;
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
                        if (localPlayer != null) break block5;
                    }
                    f = 0.0f;
                    break block6;
                }
                f = uQ.l.player.getYRot();
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(f);
            objectArray[0] = l;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = d7.a(objectArray);
            return uQ.j(objectArray2);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", uQ::b).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            long l = i ^ 0x717813BA9107L;
            long l10 = l ^ 0x2E61325B6A2EL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = uQ.a(objectArray) * 3.6;
            return Value.number(uQ.c(objectArray2));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", new ValueMap().set("x", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x1BE10E25BEF4L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = uQ.l.player.getDeltaMovement().x;
            d = uQ.d(objectArray);
            return Value.number(d);
        }).set("y", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x52EC70420B6L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = uQ.l.player.getDeltaMovement().y;
            d = uQ.d(objectArray);
            return Value.number(d);
        }).set("z", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x7FFA696C48F9L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = uQ.l.player.getDeltaMovement().z;
            d = uQ.d(objectArray);
            return Value.number(d);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block7: {
                LocalPlayer localPlayer;
                long l = i ^ 0x6A84EFDA8EFL;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer == null) break block7;
                }
                LocalPlayer localPlayer2 = uQ.l.player;
                try {
                    if (!localPlayer2.isShiftKeyDown()) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block7: {
                LocalPlayer localPlayer;
                long l = i ^ 0x662AFF09DF99L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer == null) break block7;
                }
                LocalPlayer localPlayer2 = uQ.l.player;
                try {
                    if (!localPlayer2.isSprinting()) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block7: {
                LocalPlayer localPlayer;
                long l = i ^ 0x4896526C99E9L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer == null) break block7;
                }
                LocalPlayer localPlayer2 = uQ.l.player;
                try {
                    if (!localPlayer2.getAbilities().flying) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block7: {
                LocalPlayer localPlayer;
                long l = i ^ 0x52AF949D1C18L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer == null) break block7;
                }
                LocalPlayer localPlayer2 = uQ.l.player;
                try {
                    if (!localPlayer2.isSwimming()) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block7: {
                LocalPlayer localPlayer;
                long l = i ^ 0x39A297F475D5L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer == null) break block7;
                }
                LocalPlayer localPlayer2 = uQ.l.player;
                try {
                    if (!localPlayer2.onGround()) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block7: {
                LocalPlayer localPlayer;
                long l = i ^ 0x584BFBB75DDBL;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer == null) break block7;
                }
                LocalPlayer localPlayer2 = uQ.l.player;
                try {
                    if (!localPlayer2.isInWater()) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block7: {
                LocalPlayer localPlayer;
                long l = i ^ 0x2F65329047F2L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer == null) break block7;
                }
                LocalPlayer localPlayer2 = uQ.l.player;
                try {
                    if (!localPlayer2.isInLava()) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            boolean bl;
            block7: {
                LocalPlayer localPlayer;
                long l = i ^ 0x856E33E0B48L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer == null) break block7;
                }
                LocalPlayer localPlayer2 = uQ.l.player;
                try {
                    if (!localPlayer2.isUsingItem()) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            Value value;
            long l;
            block5: {
                LocalPlayer localPlayer;
                long l10 = i ^ 0x577114711C80L;
                l = l10 ^ 0x18457C277932L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                value = Value.null_();
                return value;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = uQ.l.player.getMainHandItem();
            objectArray[0] = l;
            value = uQ.g(objectArray);
            return value;
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            Value value;
            long l;
            block5: {
                LocalPlayer localPlayer;
                long l10 = i ^ 0x4DFDB20B0C9CL;
                l = l10 ^ 0x2C9DA5D692EL;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                value = Value.null_();
                return value;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = uQ.l.player.getOffhandItem();
            objectArray[0] = l;
            value = uQ.g(objectArray);
            return value;
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", uQ::d).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", uQ::d).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", uQ::e).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x7771B8263FC2L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.player.getInventory().getSelectedSlot();
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x79318579B5BL;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.player.experienceLevel;
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x3EC26F978A2AL;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.player.experienceProgress;
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x148B142D7030L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.player.totalExperience;
            return Value.number(d);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", uQ::f).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.d>", uQ::g));
    }

    private static Value b() {
        long l = i ^ 0x485AA9352D8CL;
        long l10 = l ^ 0x174388D4D6A5L;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = uQ.a(objectArray);
        return Value.number(uQ.c(objectArray2));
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
    private static Value c() {
        Object object;
        String string;
        block28: {
            boolean bl;
            GameType gameType;
            block27: {
                GameType gameType2;
                PlayerInfo playerInfo;
                block26: {
                    PlayerInfo playerInfo2;
                    block25: {
                        ClientPacketListener clientPacketListener;
                        Minecraft minecraft;
                        long l = i ^ 0x6DF00D95727EL;
                        int[] nArray = uQ.b();
                        try {
                            minecraft = uQ.l;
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
                            if (minecraft.player == null) return Value.string("");
                        }
                        try {
                            clientPacketListener = uQ.l.getConnection();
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
                            if (clientPacketListener != null) break block25;
                            return Value.string("");
                        }
                    }
                    playerInfo = l.getConnection().getPlayerInfo(uQ.l.player.getUUID());
                    try {
                        playerInfo2 = playerInfo;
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
                        if (playerInfo2 != null) break block26;
                        return Value.string("");
                    }
                }
                gameType = playerInfo.getGameMode();
                try {
                    gameType2 = gameType;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException5) {
                        throw new RuntimeException(matchException5);
                    }
                }
                {
                    if (gameType2 != null) break block27;
                    return Value.string("");
                }
            }
            string = gameType.getName();
            try {
                bl = string.isEmpty();
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException6) {
                    throw new RuntimeException(matchException6);
                }
            }
            {
                if (!bl) break block28;
            }
            object = "";
            return Value.string((String)object);
        }
        object = Character.toUpperCase(string.charAt(0)) + string.substring(1);
        return Value.string((String)object);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Value d() {
        ItemStack itemStack;
        long l;
        block8: {
            block7: {
                LocalPlayer localPlayer;
                long l10 = i ^ 0x45347F9943EFL;
                l = l10 ^ 0xA0017CF265DL;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                if (localPlayer != null) break block7;
                return Value.null_();
            }
            itemStack = uQ.l.player.getMainHandItem();
            try {
                if (!itemStack.isEmpty()) break block8;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            itemStack = uQ.l.player.getOffhandItem();
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = itemStack;
        objectArray[0] = l;
        return uQ.g(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value d(Starscript var0, int var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object[] v6 = new Object[0];
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        block15: {
            block14: {
                var2_2 = uQ.i ^ 33228083945524L;
                var4_3 = var2_2 ^ 89115948582278L;
                var6_4 = uQ.b();
                try {
                    v0 = var1_1;
                }
                catch (MatchException v1) {
                    try {
                        throw new RuntimeException(v1);
                    }
                    catch (MatchException v2) {
                        throw new RuntimeException(v2);
                    }
                }
                {
                    if (v0 == 1) break block14;
                }
                var0.error("player.get_item() requires 1 argument, got %d.", new Object[]{var1_1});
            }
            var7_5 = (int)var0.popNumber("Argument to player.get_item() must be a number.");
            try {
                if (uQ.l.player != null) {
                }
                // pseudo: GOTO lbl29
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
                if (var7_5 < 0) { /* pseudo: GOTO lbl29 */ }
            }
            try {
                if (var7_5 < uQ.l.player.getInventory().getContainerSize()) break block15;
lbl29:
                // 3 sources

                return Value.null_();
            }
            catch (MatchException v5) {
                throw new RuntimeException(v5);
            }
        }
        v6 = new Object[2];
        v6[1] = uQ.l.player.getInventory().getItem(var7_5);
        v6[0] = var4_3;
        return uQ.g(v6);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Value e(Starscript starscript, int n) {
        Item item;
        block11: {
            long l = i ^ 0x768B0CC5E032L;
            long l10 = l ^ 0x1E50A40045FCL;
            int[] nArray = uQ.b();
            try {
                if (n != 1) {
                    starscript.error("player.count_items() requires 1 argument, got %d.", n);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = "Argument to player.count_items() must be an item id string.";
            objectArray[1] = l10;
            objectArray[0] = starscript;
            item = uQ.a(objectArray);
            try {
                if (item == Items.AIR) return Value.number(0.0);
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (uQ.l.player != null) break block11;
            return Value.number(0.0);
        }
        int n10 = 0;
        for (int i = 0; i < uQ.l.player.getInventory().getContainerSize(); ++i) {
            ItemStack itemStack = uQ.l.player.getInventory().getItem(i);
            try {
                if (itemStack.getItem() != item) continue;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            n10 += itemStack.getCount();
        }
        return Value.number(n10);
    }

    private static Value f(Starscript starscript, int n) {
        boolean bl;
        Optional<Holder.Reference<MobEffect>> optional;
        block10: {
            long l = i ^ 0x6A3A054B7BFL;
            int[] nArray = uQ.b();
            try {
                if (n != 1) {
                    starscript.error("player.has_effect() requires 1 argument, got %d.", n);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (uQ.l.player == null) {
                    return Value.bool(false);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = "Argument to player.has_effect() must be a string.";
            objectArray[0] = starscript;
            Identifier identifier = uQ.a(objectArray);
            optional = BuiltInRegistries.MOB_EFFECT.get(identifier);
            try {
                if (!optional.isEmpty()) break block10;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return Value.bool(false);
        }
        try {
            bl = uQ.l.player.getEffect((Holder<MobEffect>)optional.get()) != null;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return Value.bool(bl);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value g(Starscript starscript, int n) {
        Value value;
        MobEffectInstance mobEffectInstance;
        long l;
        block14: {
            MobEffectInstance mobEffectInstance2;
            long l10 = i ^ 0x11967E6F9D85L;
            l = l10 ^ 0x49DD8A11D2A7L;
            int[] nArray = uQ.b();
            try {
                if (n != 1) {
                    starscript.error("player.get_effect() requires 1 argument, got %d.", n);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (uQ.l.player == null) {
                    return Value.null_();
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = "Argument to player.get_effect() must be a string.";
            objectArray[0] = starscript;
            Identifier identifier = uQ.a(objectArray);
            Optional<Holder.Reference<MobEffect>> optional = BuiltInRegistries.MOB_EFFECT.get(identifier);
            try {
                if (optional.isEmpty()) {
                    return Value.null_();
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            mobEffectInstance = uQ.l.player.getEffect((Holder<MobEffect>)optional.get());
            try {
                mobEffectInstance2 = mobEffectInstance;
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
                if (mobEffectInstance2 != null) break block14;
            }
            value = Value.null_();
            return value;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = mobEffectInstance;
        value = uQ.k(objectArray);
        return value;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value e() {
        block10: {
            ClientLevel clientLevel;
            Minecraft minecraft;
            long l = i ^ 0x7F60ACEC6FF7L;
            int[] nArray = uQ.b();
            try {
                minecraft = uQ.l;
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
                if (minecraft.player == null) return Value.string("");
            }
            try {
                clientLevel = uQ.l.level;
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
                if (clientLevel != null) break block10;
                return Value.string("");
            }
        }
        b.set(uQ.l.player.getX(), uQ.l.player.getY(), uQ.l.player.getZ());
        Holder<Biome> holder = uQ.l.level.getBiome(b);
        return Value.string(holder.unwrap().map(resourceKey -> {
            long l = i ^ 0x30C7C34BD733L;
            long l10 = l ^ 0xECCB3E225BDL;
            Object[] objectArray = new Object[2];
            objectArray[1] = resourceKey.identifier().getPath();
            objectArray[0] = l10;
            return uQ.l(objectArray);
        }, biome -> "Unknown"));
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static void e(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", () -> {
            long l = i ^ 0x3D70ABB4A1EL;
            long l10 = l ^ 0x5A2B4C512F16L;
            Object[] objectArray = new Object[2];
            objectArray[1] = false;
            objectArray[0] = l10;
            return uQ.f(objectArray);
        }).set("x", () -> {
            double d;
            block5: {
                GameRenderer gameRenderer;
                long l = i ^ 0x38DBD1C8A0CFL;
                int[] nArray = uQ.b();
                try {
                    gameRenderer = uQ.l.gameRenderer;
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
                    if (gameRenderer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = uQ.l.gameRenderer.mainCamera().position().x;
            d = uQ.c(objectArray);
            return Value.number(d);
        }).set("y", () -> {
            double d;
            block5: {
                GameRenderer gameRenderer;
                long l = i ^ 0x14AC660610D6L;
                int[] nArray = uQ.b();
                try {
                    gameRenderer = uQ.l.gameRenderer;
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
                    if (gameRenderer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = uQ.l.gameRenderer.mainCamera().position().y;
            d = uQ.c(objectArray);
            return Value.number(d);
        }).set("z", () -> {
            double d;
            block5: {
                GameRenderer gameRenderer;
                long l = i ^ 0x1CFF73399FA4L;
                int[] nArray = uQ.b();
                try {
                    gameRenderer = uQ.l.gameRenderer;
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
                    if (gameRenderer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = uQ.l.gameRenderer.mainCamera().position().z;
            d = uQ.c(objectArray);
            return Value.number(d);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", () -> {
            long l = i ^ 0x7F9514035662L;
            long l10 = l ^ 0x266952E9336AL;
            Object[] objectArray = new Object[2];
            objectArray[1] = true;
            objectArray[0] = l10;
            return uQ.f(objectArray);
        }).set("x", () -> {
            long l = i ^ 0x35CE3B272E83L;
            long l10 = l ^ 0xA32ACEAC82CL;
            Object[] objectArray = new Object[2];
            objectArray[1] = true;
            objectArray[0] = l10;
            return uQ.c(objectArray);
        }).set("y", () -> {
            double d;
            block5: {
                GameRenderer gameRenderer;
                long l = i ^ 0x4755FDD6CE44L;
                int[] nArray = uQ.b();
                try {
                    gameRenderer = uQ.l.gameRenderer;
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
                    if (gameRenderer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = uQ.l.gameRenderer.mainCamera().position().y;
            d = uQ.c(objectArray);
            return Value.number(d);
        }).set("z", () -> {
            long l = i ^ 0x3BB0A2860C78L;
            long l10 = l ^ 0x1393B1364021L;
            Object[] objectArray = new Object[2];
            objectArray[1] = true;
            objectArray[0] = l10;
            return uQ.d(objectArray);
        })).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", () -> {
            long l = i ^ 0x2CADA0B64E91L;
            long l10 = l ^ 0x767E2182F286L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = true;
            return uQ.a(objectArray);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", () -> {
            long l = i ^ 0x5AA5D90A4C3DL;
            long l10 = l ^ 0x317832BC6A1BL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = true;
            return uQ.b(objectArray);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.e>", () -> {
            float f;
            long l;
            long l10;
            block6: {
                block5: {
                    GameRenderer gameRenderer;
                    long l11;
                    long l12 = l11 = i ^ 0x7E2872B19B1BL;
                    l10 = l12 ^ 0x7952D70D15E7L;
                    l = l12 ^ 0x7978CB16DA21L;
                    int[] nArray = uQ.b();
                    try {
                        gameRenderer = uQ.l.gameRenderer;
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
                        if (gameRenderer != null) break block5;
                    }
                    f = 0.0f;
                    break block6;
                }
                f = uQ.l.gameRenderer.mainCamera().yRot();
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = Float.valueOf(f);
            objectArray[0] = l;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = d7.a(objectArray);
            return uQ.j(objectArray2);
        }));
    }

    private static void f(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.f>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.f>", uQ::f).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.f>", uQ::g));
    }

    /*
     * Exception decompiling
     */
    private static Value f() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[TRYBLOCK]], but top level block is 2[SWITCH]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value g() {
        long l;
        block19: {
            long l10;
            block17: {
                HitResult hitResult;
                Minecraft minecraft;
                long l11;
                long l12 = l11 = i ^ 0x6D792AF5497FL;
                l10 = l12 ^ 0x39B94F7CEA59L;
                l = l12 ^ 0x5D1573997F8AL;
                int[] nArray = uQ.b();
                try {
                    minecraft = uQ.l;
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
                    if (minecraft.level == null) return Value.null_();
                }
                try {
                    hitResult = uQ.l.hitResult;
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
                    if (hitResult != null) break block17;
                    return Value.null_();
                }
            }
            try {
                try {
                    if (uQ.l.hitResult.getType() == HitResult.Type.MISS) {
                        return Value.string("");
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            HitResult hitResult = uQ.l.hitResult;
            try {
                if (!(hitResult instanceof BlockHitResult)) break block19;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            BlockHitResult blockHitResult = (BlockHitResult)hitResult;
            Object[] objectArray = new Object[3];
            objectArray[2] = uQ.l.level.getBlockState(blockHitResult.getBlockPos());
            objectArray[1] = blockHitResult.getBlockPos();
            objectArray[0] = l10;
            return uQ.h(objectArray);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = ((EntityHitResult)uQ.l.hitResult).getEntity();
        return uQ.i(objectArray);
    }

    private static void g(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            double d;
            block5: {
                ClientLevel clientLevel;
                long l = i ^ 0x326C90EABC34L;
                int[] nArray = uQ.b();
                try {
                    clientLevel = uQ.l.level;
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
                    if (clientLevel != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.level.getOverworldClockTime() % 24000L;
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            double d;
            block5: {
                ClientLevel clientLevel;
                long l = i ^ 0x1B1B6925E757L;
                int[] nArray = uQ.b();
                try {
                    clientLevel = uQ.l.level;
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
                    if (clientLevel != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.level.getOverworldClockTime() / 24000L;
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            boolean bl;
            block7: {
                ClientLevel clientLevel;
                long l = i ^ 0x25232A612CA5L;
                int[] nArray = uQ.b();
                try {
                    clientLevel = uQ.l.level;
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
                    if (clientLevel == null) break block7;
                }
                ClientLevel clientLevel2 = uQ.l.level;
                try {
                    if (!clientLevel2.isBrightOutside()) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            boolean bl;
            block7: {
                ClientLevel clientLevel;
                long l = i ^ 0x757352212CECL;
                int[] nArray = uQ.b();
                try {
                    clientLevel = uQ.l.level;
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
                    if (clientLevel == null) break block7;
                }
                ClientLevel clientLevel2 = uQ.l.level;
                try {
                    if (!clientLevel2.isDarkOutside()) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            boolean bl;
            block7: {
                ClientLevel clientLevel;
                long l = i ^ 0x58FE85999C15L;
                int[] nArray = uQ.b();
                try {
                    clientLevel = uQ.l.level;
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
                    if (clientLevel == null) break block7;
                }
                ClientLevel clientLevel2 = uQ.l.level;
                try {
                    if (!clientLevel2.isRaining()) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            boolean bl;
            block7: {
                ClientLevel clientLevel;
                long l = i ^ 0x4CB18910C938L;
                int[] nArray = uQ.b();
                try {
                    clientLevel = uQ.l.level;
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
                    if (clientLevel == null) break block7;
                }
                ClientLevel clientLevel2 = uQ.l.level;
                try {
                    if (!clientLevel2.isThundering()) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            String string;
            block5: {
                ClientLevel clientLevel;
                long l = i ^ 0x5EB0C91D8E91L;
                int[] nArray = uQ.b();
                try {
                    clientLevel = uQ.l.level;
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
                    if (clientLevel != null) break block5;
                }
                string = "";
                return Value.string(string);
            }
            string = uQ.l.level.getDifficulty().getSerializedName();
            return Value.string(string);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", uQ::h).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            double d;
            block5: {
                ClientLevel clientLevel;
                long l = i ^ 0x299156645D53L;
                int[] nArray = uQ.b();
                try {
                    clientLevel = uQ.l.level;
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
                    if (clientLevel != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.level.players().size();
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", uQ::i).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.g>", () -> {
            double d;
            long l = i ^ 0x645FA5F2EC53L;
            try {
                d = l.getConnection() == null ? 0.0 : (double)vc_.a(new Object[0]);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return Value.number(d);
        }));
    }

    private static Value h() {
        long l = i ^ 0x2581C35DDBB3L;
        int[] nArray = uQ.b();
        try {
            if (uQ.l.level == null) {
                return Value.number(0.0);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        int n = 0;
        for (Entity entity : uQ.l.level.entitiesForRendering()) {
            ++n;
        }
        return Value.number(n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value i() {
        UUID uUID;
        LocalPlayer localPlayer;
        block18: {
            Minecraft minecraft;
            long l = i ^ 0x143CFD852059L;
            int[] nArray = uQ.b();
            try {
                minecraft = uQ.l;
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
                if (minecraft.level != null) break block18;
                return Value.number(0.0);
            }
        }
        try {
            localPlayer = uQ.l.player;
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
            uUID = localPlayer == null ? null : uQ.l.player.getUUID();
        }
        int n = 0;
        Iterator<AbstractClientPlayer> iterator = uQ.l.level.players().iterator();
        while (iterator.hasNext()) {
            block19: {
                AbstractClientPlayer abstractClientPlayer = iterator.next();
                try {
                    try {
                        if (uUID == null) break block19;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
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
                    if (uUID.equals(abstractClientPlayer.getUUID())) continue;
                }
            }
            ++n;
        }
        return Value.number(n);
    }

    private static void h(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> {
            long l = i ^ 0x7504B859F3D7L;
            long l10 = l ^ 0x473C7B4EC647L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            return Value.string(uQ.c(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> {
            long l = i ^ 0x270181884C30L;
            long l10 = l ^ 0x1539429F79A0L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            return Value.string(uQ.c(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> {
            String string;
            block10: {
                block9: {
                    ServerData serverData;
                    long l = i ^ 0x18103A97A54FL;
                    int[] nArray = uQ.b();
                    try {
                        serverData = l.getCurrentServer();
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
                        if (serverData != null) break block9;
                    }
                    string = "";
                    return Value.string(string);
                }
                try {
                    try {
                        if (uQ.l.getCurrentServer().name != null) break block10;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    string = "";
                    return Value.string(string);
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            string = uQ.l.getCurrentServer().name;
            return Value.string(string);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> Value.bool(l.isLocalServer())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> {
            long l = i ^ 0x57558B2F60E0L;
            long l10 = l ^ 0x544D3158391BL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = (double)uY.a(objectArray);
            return Value.number(uQ.c(objectArray2));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> Value.number(ug_.a.b)).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.h>", () -> {
            double d;
            block5: {
                ClientPacketListener clientPacketListener;
                long l = i ^ 0x488555A2C598L;
                int[] nArray = uQ.b();
                try {
                    clientPacketListener = l.getConnection();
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
                    if (clientPacketListener != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = l.getConnection().getOnlinePlayers().size();
            return Value.number(d);
        }));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    private static void i(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.i>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.i>", () -> {
            long l = i ^ 0x5862A78A9ACFL;
            return Value.number(((ArrayList)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)-1045319298464817006L, (long)l))).size());
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.i>", uQ::h).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.i>", uQ::j).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.i>", uQ::k).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.i>", uQ::l));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value h(Starscript starscript, int n) {
        long l;
        long l10;
        block5: {
            int n10;
            l10 = i ^ 0x186F300125AEL;
            l = l10 ^ 0x121AD68C4AACL;
            int[] nArray = uQ.b();
            try {
                n10 = n;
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
                if (n10 == 1) break block5;
            }
            starscript.error("friends.is_friend() requires 1 argument, got %d.", n);
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = starscript.popString("Argument to friends.is_friend() must be a string.");
        return Value.bool((boolean)StringDecryptor.a("r", (Object)objectArray, (long)5332097361244696951L, (long)l10));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value j() {
        long l = i ^ 0x46451AAB26F3L;
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = true;
        Iterator iterator = ((ArrayList)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)5567110518608845998L, (long)l))).iterator();
        int[] nArray = uQ.b();
        while (true) {
            uT uT2;
            block7: {
                boolean bl2;
                if (!iterator.hasNext()) {
                    return Value.string(stringBuilder.toString());
                }
                uT2 = (uT)iterator.next();
                try {
                    bl2 = bl;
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
                    if (bl2) break block7;
                }
                stringBuilder.append(", ");
            }
            stringBuilder.append(uT2.a());
            bl = false;
        }
    }

    private static Value k() {
        long l = i ^ 0x38389FB4E709L;
        long l10 = l ^ 0x324D7939880BL;
        int[] nArray = uQ.b();
        try {
            if (uQ.l.level == null) {
                return Value.number(0.0);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        int n = 0;
        for (AbstractClientPlayer abstractClientPlayer : uQ.l.level.players()) {
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = l10;
                objectArray[0] = abstractClientPlayer.getName().getString();
                if (StringDecryptor.a("r", (Object)objectArray, (long)-8405887224469752880L, (long)l) == false) continue;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            ++n;
        }
        return Value.number(n);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value l() {
        long l = i ^ 0x38D2AB4D3E5BL;
        long l10 = l ^ 0x32A74DC05159L;
        int[] nArray = uQ.b();
        try {
            if (uQ.l.level == null) {
                return Value.string("");
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        StringBuilder stringBuilder = new StringBuilder();
        boolean bl = true;
        Iterator<AbstractClientPlayer> iterator = uQ.l.level.players().iterator();
        while (true) {
            String string;
            block14: {
                String string2;
                if (!iterator.hasNext()) {
                    return Value.string(stringBuilder.toString());
                }
                AbstractClientPlayer abstractClientPlayer = iterator.next();
                string = abstractClientPlayer.getName().getString();
                try {
                    string2 = string;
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
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l10;
                    objectArray[0] = string2;
                    if (StringDecryptor.a("r", (Object)objectArray, (long)5911619860890495618L, (long)l) == false) continue;
                }
                try {
                    try {
                        if (bl) break block14;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    stringBuilder.append(", ");
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            stringBuilder.append(string);
            bl = false;
        }
    }

    private static void j(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x321BCD23FF22L;
            long l10 = l ^ 0x2181B758BB8FL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            return Value.number(uQ.a(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x7891430780D3L;
            long l10 = l ^ 0x4CA0802A264BL;
            int n = (int)(l10 >>> 32);
            int n10 = (int)(l10 << 32 >>> 48);
            int n11 = (int)(l10 << 48 >>> 48);
            Object[] objectArray = new Object[3];
            objectArray[2] = (int)((short)n11);
            objectArray[1] = (int)((short)n10);
            objectArray[0] = n;
            return Value.number(uQ.b(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x1A2F41294BD4L;
            long l10 = l ^ 0x31B9277F5825L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            return Value.number(uQ.c(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", uQ::i).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", uQ::j).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", uQ::k).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", uQ::l).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", uQ::m).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x1742E01E231DL;
            long l10 = l ^ 0x6903CD6F3AC5L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = false;
            objectArray[0] = Items.TOTEM_OF_UNDYING;
            return Value.number(uQ.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0xDF4E7255BD5L;
            long l10 = l ^ 0x73B5CA54420DL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = false;
            objectArray[0] = Items.ENCHANTED_GOLDEN_APPLE;
            return Value.number(uQ.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x104D14A7AA29L;
            long l10 = l ^ 0x6E0C39D6B3F1L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = false;
            objectArray[0] = Items.GOLDEN_APPLE;
            return Value.number(uQ.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x9A2B5535596L;
            long l10 = l ^ 0x77E398224C4EL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = false;
            objectArray[0] = Items.END_CRYSTAL;
            return Value.number(uQ.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x1D295CA56C15L;
            long l10 = l ^ 0x636871D475CDL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = false;
            objectArray[0] = Items.EXPERIENCE_BOTTLE;
            return Value.number(uQ.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x3E4D636905F1L;
            long l10 = l ^ 0x400C4E181C29L;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = false;
            objectArray[0] = Items.ENDER_PEARL;
            return Value.number(uQ.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x37293DA0AB3L;
            long l10 = l ^ 0x7D33BEAB136BL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = false;
            objectArray[0] = Items.OBSIDIAN;
            return Value.number(uQ.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", () -> {
            long l = i ^ 0x743E2137EA63L;
            long l10 = l ^ 0xA7F0C46F3BBL;
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = false;
            objectArray[0] = Items.GLASS_BOTTLE;
            return Value.number(uQ.d(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.j>", uQ::m));
    }

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    private static Value i(Starscript starscript, int n) {
        long l;
        long l10 = l = i ^ 0x52B82D78792FL;
        long l11 = l10 ^ 0x2CF9000960F7L;
        long l12 = l10 ^ 0x3A6385BDDCE1L;
        try {
            if (n != 1) {
                starscript.error("inv.count() requires 1 argument, got %d.", n);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = "Argument to inv.count() must be an item id string.";
        objectArray[1] = l12;
        objectArray[0] = starscript;
        Item item = uQ.a(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l11;
        objectArray2[1] = false;
        objectArray2[0] = item;
        return Value.number(uQ.d(objectArray2));
    }

    private static Value j(Starscript starscript, int n) {
        long l;
        long l10 = l = i ^ 0x3101AED7148FL;
        long l11 = l10 ^ 0x3CE98D200F03L;
        long l12 = l10 ^ 0x59DA0612B141L;
        try {
            if (n != 1) {
                starscript.error("inv.count_main() requires 1 argument, got %d.", n);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = "Argument to inv.count_main() must be an item id string.";
        objectArray[1] = l12;
        objectArray[0] = starscript;
        Item item = uQ.a(objectArray);
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l11;
        objectArray2[0] = item;
        return Value.number(uQ.e(objectArray2));
    }

    private static Value k(Starscript starscript, int n) {
        long l;
        long l10 = l = i ^ 0x16D7339BB57AL;
        long l11 = l10 ^ 0x68961EEAACA2L;
        long l12 = l10 ^ 0x7E0C9B5E10B4L;
        try {
            if (n != 1) {
                starscript.error("inv.count_hotbar() requires 1 argument, got %d.", n);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = "Argument to inv.count_hotbar() must be an item id string.";
        objectArray[1] = l12;
        objectArray[0] = starscript;
        Item item = uQ.a(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l11;
        objectArray2[1] = true;
        objectArray2[0] = item;
        return Value.number(uQ.d(objectArray2));
    }

    private static Value l(Starscript starscript, int n) {
        boolean bl;
        block6: {
            block5: {
                long l;
                long l10 = l = i ^ 0x3066F787014FL;
                long l11 = l10 ^ 0x4E27DAF61897L;
                long l12 = l10 ^ 0x58BD5F42A481L;
                int[] nArray = uQ.b();
                try {
                    if (n != 1) {
                        starscript.error("inv.has() requires 1 argument, got %d.", n);
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = "Argument to inv.has() must be an item id string.";
                objectArray[1] = l12;
                objectArray[0] = starscript;
                Item item = uQ.a(objectArray);
                try {
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l11;
                    objectArray2[1] = false;
                    objectArray2[0] = item;
                    if (uQ.d(objectArray2) <= 0) break block5;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block6;
            }
            bl = false;
        }
        return Value.bool(bl);
    }

    private static Value m(Starscript starscript, int n) {
        long l = i ^ 0x624FCE2255F2L;
        long l10 = l ^ 0xA9466E7F03CL;
        int[] nArray = uQ.b();
        try {
            if (n != 1) {
                starscript.error("inv.find_slot() requires 1 argument, got %d.", n);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = "Argument to inv.find_slot() must be an item id string.";
        objectArray[1] = l10;
        objectArray[0] = starscript;
        Item item = uQ.a(objectArray);
        try {
            if (uQ.l.player == null) {
                return Value.number(-1.0);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        for (int i = 0; i < uQ.l.player.getInventory().getContainerSize(); ++i) {
            try {
                if (uQ.l.player.getInventory().getItem(i).getItem() != item) continue;
                return Value.number(i);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        return Value.number(-1.0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value m() {
        long l = i ^ 0x5EBAAFC202E1L;
        int[] nArray = uQ.b();
        try {
            if (uQ.l.player == null) {
                return Value.number(0.0);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        int n = 0;
        int n10 = 0;
        while (true) {
            block20: {
                boolean bl;
                boolean bl2;
                if (n10 >= uQ.l.player.getInventory().getContainerSize()) {
                    return Value.number(n);
                }
                ItemStack itemStack = uQ.l.player.getInventory().getItem(n10);
                try {
                    try {
                        bl2 = itemStack.isEmpty();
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
                        try {
                            throw new RuntimeException(matchException2);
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
                }
                {
                    if (bl2) break block20;
                    bl = itemStack.isDamageableItem();
                }
                if (bl) {
                    if (itemStack.getDamageValue() > 0) {
                        ++n;
                    }
                }
            }
            ++n10;
        }
    }

    private static void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", () -> {
            long l;
            long l10 = l = i ^ 0x42A0B207DB09L;
            long l11 = l10 ^ 0x78C94C576847L;
            long l12 = l10 ^ 0xD94DA51BEBBL;
            Object[] objectArray = new Object[2];
            objectArray[1] = EquipmentSlot.HEAD;
            objectArray[0] = l11;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = uQ.a(objectArray);
            objectArray2[0] = l12;
            return uQ.g(objectArray2);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", () -> {
            long l;
            long l10 = l = i ^ 0x555A47E700F0L;
            long l11 = l10 ^ 0x6F33B9B7B3BEL;
            long l12 = l10 ^ 0x1A6E2FB16542L;
            Object[] objectArray = new Object[2];
            objectArray[1] = EquipmentSlot.CHEST;
            objectArray[0] = l11;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = uQ.a(objectArray);
            objectArray2[0] = l12;
            return uQ.g(objectArray2);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", () -> {
            long l;
            long l10 = l = i ^ 0x6B56305368ECL;
            long l11 = l10 ^ 0x513FCE03DBA2L;
            long l12 = l10 ^ 0x246258050D5EL;
            Object[] objectArray = new Object[2];
            objectArray[1] = EquipmentSlot.LEGS;
            objectArray[0] = l11;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = uQ.a(objectArray);
            objectArray2[0] = l12;
            return uQ.g(objectArray2);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", () -> {
            long l;
            long l10 = l = i ^ 0x4B7BFFA51037L;
            long l11 = l10 ^ 0x711201F5A379L;
            long l12 = l10 ^ 0x44F97F37585L;
            Object[] objectArray = new Object[2];
            objectArray[1] = EquipmentSlot.FEET;
            objectArray[0] = l11;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = uQ.a(objectArray);
            objectArray2[0] = l12;
            return uQ.g(objectArray2);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", uQ::n).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", uQ::o).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", uQ::p).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.k>", uQ::q));
    }

    /*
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
    private static Value n() {
        long l = i ^ 0x16B4A08766E8L;
        long l10 = l ^ 0x2CDD5ED7D5A6L;
        int n = 0;
        EquipmentSlot[] equipmentSlotArray = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        int n10 = equipmentSlotArray.length;
        int n11 = 0;
        int[] nArray = uQ.b();
        while (true) {
            block16: {
                boolean bl;
                boolean bl2;
                if (n11 >= n10) {
                    return Value.number(n);
                }
                EquipmentSlot equipmentSlot = equipmentSlotArray[n11];
                Object[] objectArray = new Object[2];
                objectArray[1] = equipmentSlot;
                objectArray[0] = l10;
                ItemStack itemStack = uQ.a(objectArray);
                try {
                    try {
                        bl2 = itemStack.isEmpty();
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
                        try {
                            throw new RuntimeException(matchException2);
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
                }
                {
                    if (bl2) break block16;
                    bl = itemStack.isDamageableItem();
                }
                if (bl) {
                    n = n + (itemStack.getMaxDamage() - itemStack.getDamageValue());
                }
            }
            ++n11;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value o() {
        double d;
        block19: {
            long l = i ^ 0x18F04F6CA81BL;
            long l10 = l ^ 0x2299B13C1B55L;
            int n = Integer.MAX_VALUE;
            boolean bl = false;
            EquipmentSlot[] equipmentSlotArray = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
            int n10 = equipmentSlotArray.length;
            int[] nArray = uQ.b();
            for (int i = 0; i < n10; ++i) {
                block18: {
                    boolean bl2;
                    boolean bl3;
                    EquipmentSlot equipmentSlot = equipmentSlotArray[i];
                    Object[] objectArray = new Object[2];
                    objectArray[1] = equipmentSlot;
                    objectArray[0] = l10;
                    ItemStack itemStack = uQ.a(objectArray);
                    try {
                        try {
                            bl3 = itemStack.isEmpty();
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
                            try {
                                throw new RuntimeException(matchException2);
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
                    }
                    {
                        if (bl3) continue;
                        bl2 = itemStack.isDamageableItem();
                    }
                    if (!bl2) continue;
                    int n11 = itemStack.getMaxDamage() - itemStack.getDamageValue();
                    try {
                        if (n11 >= n) break block18;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    n = n11;
                }
                bl = true;
            }
            try {
                if (!bl) break block19;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            d = n;
            return Value.number(d);
        }
        d = 0.0;
        return Value.number(d);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value p() {
        double d;
        long l = i ^ 0x683BE97AE37FL;
        long l10 = l ^ 0x5252172A5031L;
        double d9 = 1.0;
        boolean bl = false;
        EquipmentSlot[] equipmentSlotArray = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        int[] nArray = uQ.b();
        for (EquipmentSlot equipmentSlot : equipmentSlotArray) {
            block23: {
                int n;
                boolean bl2;
                boolean bl3;
                Object[] objectArray = new Object[2];
                objectArray[1] = equipmentSlot;
                objectArray[0] = l10;
                ItemStack itemStack = uQ.a(objectArray);
                try {
                    try {
                        bl3 = itemStack.isEmpty();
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
                        try {
                            throw new RuntimeException(matchException2);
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
                }
                {
                    if (bl3) continue;
                    bl2 = itemStack.isDamageableItem();
                }
                if (!bl2) continue;
                try {
                    try {
                        if (itemStack.getMaxDamage() <= 0) continue;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    n = itemStack.getMaxDamage() - itemStack.getDamageValue();
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                double d10 = (double)n / (double)itemStack.getMaxDamage();
                try {
                    if (!(d10 < d9)) break block23;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                d9 = d10;
            }
            bl = true;
        }
        try {
            if (bl) {
                d = d9;
                return Value.number(d);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        d = 0.0;
        return Value.number(d);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Value q() {
        long l = i ^ 0x585A4A12B050L;
        long l10 = l ^ 0x6233B442031EL;
        EquipmentSlot[] equipmentSlotArray = new EquipmentSlot[]{EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
        int n = equipmentSlotArray.length;
        int[] nArray = uQ.b();
        for (int i = 0; i < n; ++i) {
            boolean bl;
            EquipmentSlot equipmentSlot = equipmentSlotArray[i];
            try {
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = equipmentSlot;
                    objectArray[0] = l10;
                    bl = uQ.a(objectArray).isEmpty();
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
            if (!bl) continue;
            return Value.bool(false);
        }
        return Value.bool(true);
    }

    private static void l(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", uQ::n).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", uQ::o).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", () -> {
            long l = i ^ 0x12A273F65D5L;
            long l10 = l ^ 0x52F3545B27BBL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = Items.TOTEM_OF_UNDYING;
            return Value.number(uQ.f(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", () -> {
            long l = i ^ 0x6D0CAB2CF651L;
            long l10 = l ^ 0x3ED5D848B43FL;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = Items.ENCHANTED_GOLDEN_APPLE;
            return Value.number(uQ.f(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", () -> {
            long l = i ^ 0x933094D29DEL;
            long l10 = l ^ 0x5AEA7A296BB0L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = Items.END_CRYSTAL;
            return Value.number(uQ.f(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.l>", () -> {
            long l = i ^ 0x7B8146CA92D7L;
            long l10 = l ^ 0x285835AED0B9L;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = Items.OBSIDIAN;
            return Value.number(uQ.f(objectArray));
        }));
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value n(Starscript starscript, int n) {
        long l;
        long l10;
        block5: {
            int n10;
            long l11;
            long l12 = l11 = i ^ 0x37120975E8F0L;
            l10 = l12 ^ 0x5FC9A1B04D3EL;
            l = l12 ^ 0x64CB7A11AA9EL;
            int[] nArray = uQ.b();
            try {
                n10 = n;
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
                if (n10 == 1) break block5;
            }
            starscript.error("ender.count() requires 1 argument, got %d.", n);
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = "Argument to ender.count() must be an item id string.";
        objectArray[1] = l10;
        objectArray[0] = starscript;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = uQ.a(objectArray);
        return Value.number(uQ.f(objectArray2));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value o(Starscript starscript, int n) {
        boolean bl;
        block8: {
            long l;
            long l10;
            block7: {
                int n10;
                long l11;
                long l12 = l11 = i ^ 0x1314B6050A36L;
                l10 = l12 ^ 0x7BCF1EC0AFF8L;
                l = l12 ^ 0x40CDC5614858L;
                int[] nArray = uQ.b();
                try {
                    n10 = n;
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
                    if (n10 == 1) break block7;
                }
                starscript.error("ender.has() requires 1 argument, got %d.", n);
            }
            Object[] objectArray = new Object[3];
            objectArray[2] = "Argument to ender.has() must be an item id string.";
            objectArray[1] = l10;
            objectArray[0] = starscript;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = uQ.a(objectArray);
            try {
                if (uQ.f(objectArray2) <= 0) break block8;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            bl = true;
            return Value.bool(bl);
        }
        bl = false;
        return Value.bool(bl);
    }

    private static void m(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.m>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.m>", uQ::r).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.m>", uQ::s).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.m>", uQ::t).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.m>", uQ::u).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.m>", uQ::p));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value r() {
        Value value;
        Player player;
        long l;
        block5: {
            Player player2;
            long l10;
            long l11 = l10 = i ^ 0x298B0C501CD0L;
            long l12 = l11 ^ 0x26AC0ABD152FL;
            l = l11 ^ 0x19E7553C2A25L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            player = uW.a(objectArray);
            int[] nArray = uQ.b();
            try {
                player2 = player;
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
                if (player2 != null) break block5;
            }
            value = Value.null_();
            return value;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = player;
        value = uQ.i(objectArray);
        return value;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value s() {
        Player player;
        block8: {
            long l = i ^ 0xA6206896360L;
            long l10 = l ^ 0x54500646A9FL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            player = uW.a(objectArray);
            int[] nArray = uQ.b();
            try {
                if (player == null) return Value.number(0.0);
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw new RuntimeException(matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            {
                if (uQ.l.player != null) break block8;
                return Value.number(0.0);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)uQ.l.player.distanceTo(player);
        return Value.number(uQ.c(objectArray));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Value t() {
        Player player;
        block5: {
            Player player2;
            long l = i ^ 0x37184791C5F1L;
            long l10 = l ^ 0x383F417CCC0EL;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            player = uW.a(objectArray);
            int[] nArray = uQ.b();
            try {
                player2 = player;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (player2 != null) break block5;
            return Value.number(0.0);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)(player.getHealth() + player.getAbsorptionAmount());
        return Value.number(uQ.b(objectArray));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value u() {
        String string;
        Player player;
        block5: {
            Player player2;
            long l = i ^ 0x3559FBF81666L;
            long l10 = l ^ 0x3A7EFD151F99L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            player = uW.a(objectArray);
            int[] nArray = uQ.b();
            try {
                player2 = player;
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
                if (player2 != null) break block5;
            }
            string = "";
            return Value.string(string);
        }
        string = player.getName().getString();
        return Value.string(string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value p(Starscript starscript, int n) {
        double d;
        Integer n10;
        block8: {
            Integer n11;
            long l = i ^ 0x1739322DC27FL;
            int[] nArray = uQ.b();
            try {
                if (n != 1) {
                    starscript.error("combat.pops() requires 1 argument, got %d.", n);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            String string = starscript.popString("Argument to combat.pops() must be a string.");
            n10 = (Integer)uW.b.get(string);
            try {
                n11 = n10;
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
                if (n11 != null) break block8;
            }
            d = 0.0;
            return Value.number(d);
        }
        d = n10.intValue();
        return Value.number(d);
    }

    private static void n(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.n>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.n>", () -> {
            boolean bl;
            block7: {
                MultiPlayerGameMode multiPlayerGameMode;
                long l = i ^ 0x63309C2D14DBL;
                int[] nArray = uQ.b();
                try {
                    multiPlayerGameMode = uQ.l.gameMode;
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
                    if (multiPlayerGameMode == null) break block7;
                }
                MultiPlayerGameMode multiPlayerGameMode2 = uQ.l.gameMode;
                try {
                    if (!((ClientPlayerInteractionManagerAccessor)((Object)multiPlayerGameMode2)).isIsDestroying()) break block7;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                return Value.bool(bl);
            }
            bl = false;
            return Value.bool(bl);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.n>", () -> {
            double d;
            block5: {
                MultiPlayerGameMode multiPlayerGameMode;
                long l = i ^ 0x4991C85D3CEDL;
                int[] nArray = uQ.b();
                try {
                    multiPlayerGameMode = uQ.l.gameMode;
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
                    if (multiPlayerGameMode != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = (double)((ClientPlayerInteractionManagerAccessor)((Object)uQ.l.gameMode)).getDestroyProgress();
            d = uQ.d(objectArray);
            return Value.number(d);
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.n>", uQ::v));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value v() {
        BlockPos blockPos;
        long l;
        block22: {
            BlockPos blockPos2;
            ClientPlayerInteractionManagerAccessor clientPlayerInteractionManagerAccessor;
            block21: {
                ClientPlayerInteractionManagerAccessor clientPlayerInteractionManagerAccessor2;
                Minecraft minecraft;
                long l10 = i ^ 0x68BB6098CFE0L;
                l = l10 ^ 0x3C7B05116CC6L;
                int[] nArray = uQ.b();
                try {
                    minecraft = uQ.l;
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
                    if (minecraft.gameMode == null) return Value.null_();
                }
                try {
                    try {
                        if (uQ.l.level == null) {
                            return Value.null_();
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                clientPlayerInteractionManagerAccessor = (ClientPlayerInteractionManagerAccessor)((Object)uQ.l.gameMode);
                try {
                    clientPlayerInteractionManagerAccessor2 = clientPlayerInteractionManagerAccessor;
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
                    if (clientPlayerInteractionManagerAccessor2.isIsDestroying()) break block21;
                    return Value.null_();
                }
            }
            blockPos = clientPlayerInteractionManagerAccessor.getDestroyBlockPos();
            try {
                blockPos2 = blockPos;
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
                if (blockPos2 != null) break block22;
                return Value.null_();
            }
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = uQ.l.level.getBlockState(blockPos);
        objectArray[1] = blockPos;
        objectArray[0] = l;
        return uQ.h(objectArray);
    }

    private static void o(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.string(LocalTime.now().withNano(0).format(DateTimeFormatter.ofPattern("HH:mm")))).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.string(LocalTime.now().withNano(0).format(DateTimeFormatter.ofPattern("HH:mm:ss")))).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.number(LocalTime.now().getHour())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.number(LocalTime.now().getMinute())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.number(LocalTime.now().getSecond())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", uQ::w).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.number(LocalDate.now().getDayOfMonth())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.number(LocalDate.now().getMonthValue())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.number(LocalDate.now().getYear())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> Value.string(Long.toString(System.currentTimeMillis() / 1000L))).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.o>", () -> {
            Object[] objectArray = new Object[1];
            objectArray[0] = (double)ManagementFactory.getRuntimeMXBean().getUptime() / 1000.0;
            return Value.number(uQ.b(objectArray));
        }));
    }

    private static Value w() {
        DayOfWeek dayOfWeek = LocalDate.now().getDayOfWeek();
        String string = dayOfWeek.name().toLowerCase();
        return Value.string(Character.toUpperCase(string.charAt(0)) + string.substring(1));
    }

    private static void p(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.p>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.p>", () -> {
            double d;
            block5: {
                ClientLevel clientLevel;
                long l = i ^ 0xB034998004DL;
                int[] nArray = uQ.b();
                try {
                    clientLevel = uQ.l.level;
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
                    if (clientLevel != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.level.getChunkSource().getLoadedChunksCount();
            return Value.number(d);
        }).set("x", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x1732E28157D1L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.player.chunkPosition().x;
            return Value.number(d);
        }).set("z", () -> {
            double d;
            block5: {
                LocalPlayer localPlayer;
                long l = i ^ 0x57ACDDD18AC5L;
                int[] nArray = uQ.b();
                try {
                    localPlayer = uQ.l.player;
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
                    if (localPlayer != null) break block5;
                }
                d = 0.0;
                return Value.number(d);
            }
            d = uQ.l.player.chunkPosition().z;
            return Value.number(d);
        }));
    }

    private static void q(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", Value.string(System.getProperty("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", "<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>"))).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", Value.string(System.getProperty("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", "<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>"))).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", uQ::x).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", uQ::y).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.q>", uQ::z));
    }

    private static Value x() {
        Runtime runtime = Runtime.getRuntime();
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)(runtime.totalMemory() - runtime.freeMemory()) / 1024.0 / 1024.0;
        return Value.number(uQ.b(objectArray));
    }

    private static Value y() {
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)Runtime.getRuntime().maxMemory() / 1024.0 / 1024.0;
        return Value.number(uQ.b(objectArray));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static Value z() {
        long l;
        Runtime runtime;
        block5: {
            long l10;
            long l11;
            long l12 = i ^ 0xAB2ADABE0B8L;
            runtime = Runtime.getRuntime();
            int[] nArray = uQ.b();
            l = runtime.maxMemory();
            try {
                l11 = l;
                l10 = 0L;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (l11 > l10) break block5;
            return Value.number(0.0);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = (double)(runtime.totalMemory() - runtime.freeMemory()) / (double)l * 100.0;
        return Value.number(uQ.b(objectArray));
    }

    private static void r(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.r>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.r>", uQ::q).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.r>", uQ::r).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.r>", (starscript, n) -> Value.bool(g.nextBoolean())).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.r>", uQ::s).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.r>", () -> Value.string(UUID.randomUUID().toString())));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value q(Starscript starscript, int n) {
        int n10;
        int n11;
        block8: {
            block7: {
                int n12;
                long l = i ^ 0x52F9141F2C3BL;
                int[] nArray = uQ.b();
                try {
                    n12 = n;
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
                    if (n12 == 2) break block7;
                }
                starscript.error("random.int() requires 2 arguments (min, max), got %d.", n);
            }
            n11 = (int)starscript.popNumber("Second argument to random.int() must be a number.");
            n10 = (int)starscript.popNumber("First argument to random.int() must be a number.");
            try {
                if (n11 >= n10) break block8;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            int n13 = n11;
            n11 = n10;
            n10 = n13;
        }
        return Value.number(ThreadLocalRandom.current().nextInt(n10, n11 + 1));
    }

    private static Value r(Starscript starscript, int n) {
        double d;
        double d9;
        block5: {
            long l = i ^ 0x2F2E69AA3979L;
            int[] nArray = uQ.b();
            try {
                if (n != 2) {
                    starscript.error("random.double() requires 2 arguments (min, max), got %d.", n);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            d9 = starscript.popNumber("Second argument to random.double() must be a number.");
            d = starscript.popNumber("First argument to random.double() must be a number.");
            try {
                if (!(d9 < d)) break block5;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            double d10 = d9;
            d9 = d;
            d = d10;
        }
        return Value.number(d + ThreadLocalRandom.current().nextDouble() * (d9 - d));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Value s(Starscript starscript, int n) {
        block9: {
            int n10;
            long l = i ^ 0x3B441B1464B9L;
            int[] nArray = uQ.b();
            try {
                n10 = n;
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
                if (n10 >= 1) break block9;
            }
            starscript.error("random.choice() requires at least 1 argument.", new Object[0]);
        }
        String[] stringArray = new String[n];
        int n11 = n - 1;
        while (n11 >= 0) {
            try {
                stringArray[n11] = starscript.popString("All arguments to random.choice() must be strings.");
                --n11;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        return Value.string(stringArray[g.nextInt(n)]);
    }

    private static void s(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.s>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.s>", () -> Value.string(c)).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.s>", () -> Value.string(d)).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.s>", () -> Value.number(e)));
    }

    private static void t(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = i ^ l) ^ 0x2A7D7659561BL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        uQ.u(objectArray2);
        a.set("event", f);
    }

    private static void u(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        f.set("name", Value.string(""));
        f.set("uuid", Value.string(""));
        f.set("pops", Value.number(0.0));
        f.set("block", Value.null_());
        f.set("target", Value.null_());
        f.set("blocks_walked", Value.number(0.0));
        f.set("block_count", Value.number(0.0));
        f.set("pos", Value.map(new ValueMap().set("_toString", Value.string("")).set("x", Value.number(0.0)).set("y", Value.number(0.0)).set("z", Value.number(0.0))));
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    private static void v(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        a.set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.v>", new ValueMap().set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.v>", () -> {
            long l = i ^ 0x68BE055C6741L;
            long l10 = l ^ 0x6244F32333C8L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            return Value.bool(sH.b(objectArray));
        }).set("<UNRESOLVED_ZKM_STRING:dev/boze/client/uQ.v>", () -> {
            long l = i ^ 0x754840559D94L;
            long l10 = l ^ 0x302C97FFD7C9L;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            return Value.bool(sH.c(objectArray));
        }));
    }

    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void w(Object[] objectArray) {
        Error error = (Error)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = i ^ l;
        long l11 = l10 ^ 0x1100CA98AF17L;
        long l12 = l10 ^ 0x3B2018F39CD0L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        String string = uQ.k(objectArray2);
        CallSite callSite = StringDecryptor.a("r", (long)3011315449185051594L, (long)l);
        String string2 = string;
        if (callSite == null) {
            block7: {
                try {
                    if (string2 == null) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = new Object[]{error.character, Character.valueOf(error.ch), error.message, string};
                objectArray3[2] = "%d '%c': %s (from %s)";
                objectArray3[1] = "Starscript";
                objectArray3[0] = l12;
                ChatUtility.i(objectArray3);
                return;
            }
            string2 = "Starscript";
        }
        Object[] objectArray4 = new Object[]{error.character, Character.valueOf(error.ch), error.message};
        String string3 = "%d '%c': %s";
        String string4 = string2;
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = objectArray4;
        objectArray5[2] = string3;
        objectArray5[1] = string4;
        objectArray5[0] = l12;
        ChatUtility.i(objectArray5);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void x(Object[] objectArray) {
        StarscriptError starscriptError = (StarscriptError)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = i ^ l;
        long l11 = l10 ^ 0x3DA32C0FC3C4L;
        long l12 = l10 ^ 0x1783FE64F003L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        String string = uQ.k(objectArray2);
        CallSite callSite = StringDecryptor.a("r", (long)4979147003327237913L, (long)l);
        String string2 = string;
        if (callSite == null) {
            block7: {
                try {
                    if (string2 == null) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = new Object[]{starscriptError.getMessage(), string};
                objectArray3[2] = "%s (from %s)";
                objectArray3[1] = "Starscript";
                objectArray3[0] = l12;
                ChatUtility.i(objectArray3);
                return;
            }
            string2 = "Starscript";
        }
        Object[] objectArray4 = new Object[]{starscriptError.getMessage()};
        String string3 = "%s";
        String string4 = string2;
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = objectArray4;
        objectArray5[2] = string3;
        objectArray5[1] = string4;
        objectArray5[0] = l12;
        ChatUtility.i(objectArray5);
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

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
    // removed duplicate method

    /*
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
     * Unable to fully structure code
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
    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    static {
        i = 103003874422713L;
        long l = i ^ 0x622B503659BEL;
        m = new HashMap(13);
        uQ.b(null);
        a = new Starscript();
        b = new BlockPos.MutableBlockPos();
        c = "";
        d = "";
        e = 0;
        f = new ValueMap();
        g = new Random();
    }

    public static void b(int[] nArray) {
        h = nArray;
    }

    // removed duplicate method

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

