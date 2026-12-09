/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.j3;
import dev.boze.client.rP;
import dev.boze.client.rx_;
import dev.boze.client.s6;
import dev.boze.client.uU;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BooleanSupplier;
import java.util.function.Predicate;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.creaking.Creaking;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uX
implements MinecraftAccess,
j3 {
    private final boolean a;
    private boolean b;
    public final rP c;
    public final BooleanOption d;
    private final BooleanOption e;
    public final BooleanOption f;
    private final BooleanOption g;
    private final BooleanOption h;
    private final BooleanOption i;
    private final BooleanOption j;
    private final BooleanOption k;
    private final BooleanOption m;
    public final rx_ n;
    private final Option[] o;
    private static final long q = 31662700239658L;
    private static final Map t;

    public uX() {
        long l;
        long l10 = l = q ^ 0x47297A04226L;
        long l11 = l10 ^ 0x2D3CEB2843D0L;
        long l12 = l10 ^ 0x194BD0167435L;
        this.b = true;
        this.c = new rP("Targets", "Target selection");
        this.d = new BooleanOption("Custom", false, l11, "Manually pick target entities by type instead of the group toggles\n'.set <module> entities add <entity>' - Add an entity\n'.set <module> entities del <entity>' - Remove an entity\n'.set <module> entities list' - List entities\n'.set <module> entities clear' - Clear entities\n", (Option)this.c);
        this.e = new BooleanOption("Players", true, "Target players", l12, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x7FA18EEEF2BAL;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.f = new BooleanOption("Self", false, "Target yourself", l12, () -> false, this.c);
        this.g = new BooleanOption("Friends", false, "Target friends", l12, () -> {
            boolean bl;
            long l = q ^ 0x29D1AE11247CL;
            long l10 = l ^ 0x11413DBCDBE8L;
            String[] stringArray = uX.b();
            try {
                bl = this.d.a();
                if (stringArray != null) return bl;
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
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (!this.a(objectArray)) return false;
            }
            return true;
        }, this.c);
        this.h = new BooleanOption("Villagers", false, "Target villagers", l12, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x43D1F53CB6B8L;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.i = new BooleanOption("Animals", false, "Target animals", l12, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x48DE02885662L;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.j = new BooleanOption("Monsters", false, "Target monsters", l12, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x2357713EA544L;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.k = new BooleanOption("Neutrals", false, "Attack neutral mobs regardless of aggression state\nWhen off, only attacks neutral mobs that are aggroed\nApplies to pigmen, endermen, iron golems, and wolves\nRequires the corresponding target option (Animals/Monsters) to be enabled\n", l12, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x77B1CB82250EL;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.m = new BooleanOption("Invisible", true, l11, "Target invisible entities\nApplies to all target types\n", (Option)this.c);
        this.n = new rx_("Entities", "Entities to target").a(new Object[]{uX::a});
        this.o = new Option[]{this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n};
        this.a = false;
    }

    public uX(long l, boolean bl, byte by) {
        long l10;
        long l11 = l10 = (l << 8 | (long)by << 56 >>> 56) ^ q;
        long l12 = l11 ^ 0x1D7506FF329L;
        long l13 = l11 ^ 0x35A06B51C4CCL;
        this.b = true;
        this.c = new rP("Targets", "Target selection");
        this.d = new BooleanOption("Custom", false, l12, "Manually pick target entities by type instead of the group toggles\n'.set <module> entities add <entity>' - Add an entity\n'.set <module> entities del <entity>' - Remove an entity\n'.set <module> entities list' - List entities\n'.set <module> entities clear' - Clear entities\n", (Option)this.c);
        this.e = new BooleanOption("Players", true, "Target players", l13, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x7FA18EEEF2BAL;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.f = new BooleanOption("Self", false, "Target yourself", l13, () -> false, this.c);
        this.g = new BooleanOption("Friends", false, "Target friends", l13, () -> {
            boolean bl;
            long l = q ^ 0x29D1AE11247CL;
            long l10 = l ^ 0x11413DBCDBE8L;
            String[] stringArray = uX.b();
            try {
                bl = this.d.a();
                if (stringArray != null) return bl;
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
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (!this.a(objectArray)) return false;
            }
            return true;
        }, this.c);
        this.h = new BooleanOption("Villagers", false, "Target villagers", l13, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x43D1F53CB6B8L;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.i = new BooleanOption("Animals", false, "Target animals", l13, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x48DE02885662L;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.j = new BooleanOption("Monsters", false, "Target monsters", l13, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x2357713EA544L;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.k = new BooleanOption("Neutrals", false, "Attack neutral mobs regardless of aggression state\nWhen off, only attacks neutral mobs that are aggroed\nApplies to pigmen, endermen, iron golems, and wolves\nRequires the corresponding target option (Animals/Monsters) to be enabled\n", l13, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x77B1CB82250EL;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.m = new BooleanOption("Invisible", true, l12, "Target invisible entities\nApplies to all target types\n", (Option)this.c);
        this.n = new rx_("Entities", "Entities to target").a(new Object[]{uX::a});
        this.o = new Option[]{this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n};
        this.a = bl;
    }

    public uX(BooleanSupplier booleanSupplier, long l) {
        long l10 = l = q ^ l;
        long l11 = l10 ^ 0x36C76BD95E4BL;
        long l12 = l10 ^ 0x2B050E769AEL;
        this.b = true;
        this.c = new rP("Targets", "Target selection");
        this.d = new BooleanOption("Custom", false, l11, "Manually pick target entities by type instead of the group toggles\n'.set <module> entities add <entity>' - Add an entity\n'.set <module> entities del <entity>' - Remove an entity\n'.set <module> entities list' - List entities\n'.set <module> entities clear' - Clear entities\n", (Option)this.c);
        this.e = new BooleanOption("Players", true, "Target players", l12, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x7FA18EEEF2BAL;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.f = new BooleanOption("Self", false, "Target yourself", l12, () -> false, this.c);
        this.g = new BooleanOption("Friends", false, "Target friends", l12, () -> {
            boolean bl;
            long l = q ^ 0x29D1AE11247CL;
            long l10 = l ^ 0x11413DBCDBE8L;
            String[] stringArray = uX.b();
            try {
                bl = this.d.a();
                if (stringArray != null) return bl;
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
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (!this.a(objectArray)) return false;
            }
            return true;
        }, this.c);
        this.h = new BooleanOption("Villagers", false, "Target villagers", l12, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x43D1F53CB6B8L;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.i = new BooleanOption("Animals", false, "Target animals", l12, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x48DE02885662L;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.j = new BooleanOption("Monsters", false, "Target monsters", l12, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x2357713EA544L;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.k = new BooleanOption("Neutrals", false, "Attack neutral mobs regardless of aggression state\nWhen off, only attacks neutral mobs that are aggroed\nApplies to pigmen, endermen, iron golems, and wolves\nRequires the corresponding target option (Animals/Monsters) to be enabled\n", l12, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = q ^ 0x77B1CB82250EL;
                    String[] stringArray = uX.b();
                    try {
                        bl = this.d.a();
                        if (stringArray != null) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        }, this.c);
        this.m = new BooleanOption("Invisible", true, l11, "Target invisible entities\nApplies to all target types\n", (Option)this.c);
        this.n = new rx_("Entities", "Entities to target").a(new Object[]{uX::a});
        this.o = new Option[]{this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n};
        this.a = false;
        this.c.d(new Object[]{booleanSupplier});
    }

    public uX a(Object[] objectArray) {
        this.b = false;
        return this;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(EntityType entityType) {
        boolean bl;
        EntityType<LivingEntity> entityType2;
        EntityType entityType3;
        String[] stringArray;
        long l;
        long l10;
        block16: {
            long l11;
            long l12 = l11 = q ^ 0x3C776AE0E084L;
            l10 = l12 ^ 0x8A8382D3987L;
            l = l12 ^ 0x7EB1553EF6B0L;
            stringArray = uX.b();
            try {
                entityType3 = entityType;
                entityType2 = EntityTypes.PLAYER;
                if (stringArray != null) break block16;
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
                if (entityType3 == entityType2) return true;
                entityType3 = entityType;
            }
            entityType2 = EntityTypes.VILLAGER;
        }
        if (entityType3 == entityType2) return true;
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = entityType;
            bl = uU.c(objectArray);
            if (stringArray != null) return bl;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException4) {
                try {
                    throw new RuntimeException(matchException4);
                }
                catch (MatchException matchException5) {
                    throw new RuntimeException(matchException5);
                }
            }
        }
        {
            if (bl) return true;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = entityType;
            if (!uU.d(objectArray)) return false;
        }
        return true;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v26 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object[] v31 = new Object[0];
        Object[] v32 = new Object[0];
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object[] v38 = new Object[0];
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object[] v41 = new Object[0];
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object[] v47 = new Object[0];
        Object v48 = null;
        Object v49 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object[] v53 = new Object[0];
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var11_7 = 0L;
        long var13_8 = 0L;
        long var15_9 = 0L;
        long var17_10 = 0L;
        long var19_11 = 0L;
        Object var21_12 = null;
        Object var22_13 = null;
        Object var2_3 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block156: {
            block155: {
                block150: {
                    block149: {
                        var3_2 = (Long)var1_1[0];
                        var2_3 = (Entity)var1_1[1];
                        v0 = var3_2 = uX.q ^ var3_2;
                        var5_4 = v0 ^ 127937415458667L;
                        var7_5 = v0 ^ 126293702747559L;
                        var9_6 = v0 ^ 135324668123507L;
                        var11_7 = v0 ^ 111641394504841L;
                        var13_8 = v0 ^ 30654552531372L;
                        var15_9 = v0 ^ 104964437244249L;
                        var17_10 = v0 ^ 11989882516185L;
                        var19_11 = v0 ^ 13722253497126L;
                        var21_12 = StringDecryptor.a("r", (long)-773378571794523832L, (long)var3_2);
                        v1 = this.m.a();
                        if (var21_12 == null) {
                            block147: {
                                try {
                                    if (v1) break block147;
                                }
                                catch (MatchException v2) {
                                    throw v2;
                                }
                                catch (MatchException v3) {
                                    throw v3;
                                }
                                v4 = var2_3.isInvisibleTo(uX.l.player);
                                if (v4) {
                                    return false;
                                }
                            }
                            v1 = this.a;
                        }
                        if (var21_12 == null) {
                            block148: {
                                try {
                                    if (v1) break block148;
                                }
                                catch (MatchException v7) {
                                    throw v7;
                                }
                                catch (MatchException v8) {
                                    throw v8;
                                }
                                v9 = new Object[2];
                                v9[1] = var2_3;
                                v9[0] = var5_4;
                                v10 = StringDecryptor.a("r", (Object)v9, (long)-666460161194989196L, (long)var3_2);
                                if (v10 == false) {
                                    return false;
                                }
                            }
                            v1 = this.a;
                        }
                        if (var21_12 != null) { /* pseudo: GOTO lbl85 */ }
                        try {
                            if (v1) break block149;
                        }
                        catch (MatchException v13) {
                            throw v13;
                        }
                        catch (MatchException v14) {
                            throw v14;
                        }
                        v15 = this.b;
                        if (!v15) break block149;
                        if (var2_3 instanceof Creaking) break block150;
                    }
                    while (true) {
                        block154: {
                            v1 = this.d.a();
lbl85:
                            // 2 sources

                            if (var21_12 == null) {
                                block151: {
                                    try {
                                        if (!v1) break block151;
                                    }
                                    catch (MatchException v18) {
                                        throw v18;
                                    }
                                    catch (MatchException v19) {
                                        throw v19;
                                    }
                                    v20 = new Object[2];
                                    v20[1] = var11_7;
                                    v20[0] = var2_3;
                                    return this.c(v20);
                                }
                                v1 = var2_3 instanceof Player;
                            }
                            if (var21_12 == null) {
                                block152: {
                                    block153: {
                                        try {
                                            if (!v1) break block152;
                                        }
                                        catch (MatchException v21) {
                                            throw v21;
                                        }
                                        catch (MatchException v22) {
                                            throw v22;
                                        }
                                        v23 = var2_3;
                                        if (v23 != uX.l.player) break block153;
                                        v26 = this.f.a();
                                        if (v26 == false) return false;
                                        if (this.f.e(new Object[0]) == false) return false;
                                        return true;
                                    }
                                    try {
                                        if (var2_3 instanceof ww) {
                                            return false;
                                        }
                                    }
                                    catch (MatchException v29) {
                                        throw v29;
                                    }
                                    catch (MatchException v30) {
                                        throw v30;
                                    }
                                    v31 = new Object[2];
                                    v31[1] = var9_6;
                                    v31[0] = var2_3;
                                    if (StringDecryptor.a("r", (Object)v31, (long)-777465712654089840L, (long)var3_2) != false) {
                                        return this.g.a();
                                    }
                                    v32 = new Object[2];
                                    v32[1] = var2_3;
                                    v32[0] = var15_9;
                                    if (StringDecryptor.a("r", (Object)v32, (long)-679736401680055245L, (long)var3_2) == false) return this.e.a();
                                    return false;
                                }
                                v1 = var2_3 instanceof Villager;
                            }
                            if (var21_12 == null) {
                                try {
                                    if (v1) {
                                        return this.h.a();
                                    }
                                }
                                catch (MatchException v33) {
                                    throw v33;
                                }
                                catch (MatchException v34) {
                                    throw v34;
                                }
                                v1 = this.k.a();
                            }
                            if (var21_12 != null) { /* pseudo: GOTO lbl181 */ }
                            try {
                                if (v1) break block154;
                            }
                            catch (MatchException v35) {
                                throw v35;
                            }
                            catch (MatchException v36) {
                                throw v36;
                            }
                            v37 = var2_3 instanceof ZombifiedPiglin;
                            break block155;
                        }
lbl175:
                        // 3 sources

                        while (true) {
                            v38 = new Object[2];
                            v38[1] = var13_8;
                            v38[0] = var2_3;
                            v1 = uU.a(v38);
lbl181:
                            // 2 sources

                            if (var21_12 == null) {
                                try {
                                    if (v1) {
                                        return this.i.a();
                                    }
                                }
                                catch (MatchException v39) {
                                    throw v39;
                                }
                                catch (MatchException v40) {
                                    throw v40;
                                }
                                v41 = new Object[2];
                                v41[1] = var7_5;
                                v41[0] = var2_3;
                                v1 = uU.b(v41);
                            }
                            if (var21_12 != null) return v1;
                            try {
                                if (v1 == false) return false;
                                return this.j.a();
                            }
                            catch (MatchException v42) {
                                throw v42;
                            }
                            catch (MatchException v43) {
                                throw v43;
                            }
                            break;
                        }
                        break;
                    }
                }
                var22_13 = (Creaking)var2_3;
                try {
                    if (!var22_13.isHeartBound()) { /* pseudo: continue */ }
                    return false;
                }
                catch (MatchException v44) {
                    throw v44;
                }
                catch (MatchException v45) {
                    throw v45;
                }
                catch (MatchException v46) {
                    throw v46;
                }
            }
            if (v37) {
                var22_13 = (ZombifiedPiglin)var2_3;
                v47 = new Object[2];
                v47[1] = var17_10;
                v47[0] = var22_13;
                try {
                    if (!s6.b(v47)) {
                        return false;
                    }
                    break block156;
                }
                catch (MatchException v48) {
                    throw v48;
                }
                catch (MatchException v49) {
                    throw v49;
                }
            }
            break block156;
            if (true) { // pseudo catch (MatchException v50)
                throw v50;
            }
        }
        if (var2_3 instanceof EnderMan) {
            var22_13 = (EnderMan)var2_3;
            try {
                if (!s6.a(new Object[]{var22_13})) {
                    return false;
                }
            }
            catch (MatchException v51) {
                throw v51;
            }
            catch (MatchException v52) {
                throw v52;
            }
        }
        if (var2_3 instanceof IronGolem) {
            var22_13 = (IronGolem)var2_3;
            v53 = new Object[2];
            v53[1] = var22_13;
            v53[0] = var19_11;
            try {
                if (!s6.c(v53)) {
                    return false;
                }
            }
            catch (MatchException v54) {
                throw v54;
            }
            catch (MatchException v55) {
                throw v55;
            }
        }
        if (var2_3 instanceof Wolf) {
            var22_13 = (Wolf)var2_3;
            try {
                if (!s6.d(new Object[]{var22_13})) {
                    return false;
                }
            }
            catch (MatchException v56) {
                throw v56;
            }
            catch (MatchException v57) {
                throw v57;
            }
        }
        if (!(var2_3 instanceof Llama)) { /* pseudo: GOTO lbl175 */ }
        var22_13 = (Llama)var2_3;
        try {
            if (!var22_13.isAggressive()) { /* pseudo: break */ }
            // pseudo: continue;
            return false;
        }
        catch (MatchException v58) {
            throw v58;
        }
        catch (MatchException v59) {
            throw v59;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        boolean bl;
        long l;
        Entity entity;
        block32: {
            long l10;
            long l11;
            long l12;
            block33: {
                entity = (Entity)objectArray[0];
                l12 = (Long)objectArray[1];
                long l13 = l12 = q ^ l12;
                l11 = l13 ^ 0x2563F6CA6D0L;
                l10 = l13 ^ 0x26336A5786FAL;
                l = l13 ^ 0x4358965AF2ADL;
                CallSite callSite = StringDecryptor.a("r", (long)-8437756630080117013L, (long)l12);
                bl = entity instanceof Player;
                if (callSite != null) return bl;
                try {
                    if (!bl) break block32;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Entity entity2 = entity;
                if (entity2 != uX.l.player) break block33;
                boolean bl2 = this.f.a();
                if (!bl2) return false;
                if (!this.f.e(new Object[0])) return false;
                return true;
            }
            try {
                if (entity instanceof ww) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l;
            objectArray2[0] = EntityTypes.PLAYER;
            if (!this.n.i(objectArray2)) {
                return false;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l11;
            objectArray3[0] = entity;
            if (StringDecryptor.a("r", (Object)objectArray3, (long)-8460405215108235725L, (long)l12) != false) {
                return this.g.a();
            }
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = entity;
            objectArray4[0] = l10;
            if (StringDecryptor.a("r", (Object)objectArray4, (long)-8560658868406043760L, (long)l12) == false) return true;
            return false;
        }
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = l;
        objectArray5[0] = entity.getType();
        bl = this.n.i(objectArray5);
        return bl;
    }

    // removed duplicate method
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    static {
        long l = q ^ 0x11C0F3092BCEL;
        t = new HashMap(13);
        uX.b(null);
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

