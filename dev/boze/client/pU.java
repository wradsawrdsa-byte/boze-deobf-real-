/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.IntOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dq_;
import dev.boze.client.j3;
import dev.boze.client.mixin.LimbAnimatorAccessor;
import dev.boze.client.rP;
import dev.boze.client.rY;
import dev.boze.client.rx_;
import dev.boze.client.uU;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pU
implements j3,
MinecraftAccess {
    public final BooleanOption a;
    public final BooleanOption b;
    private final IntOption c;
    public final BooleanOption d;
    public final ModeOption e;
    private final BooleanOption f;
    public final BooleanOption g;
    private final rP h;
    private final BooleanOption i;
    private final BooleanOption j;
    private final BooleanOption k;
    private final BooleanOption m;
    public final BooleanOption n;
    public final BooleanOption o;
    private final BooleanOption p;
    public final IntOption q;
    private final rP r;
    private final BooleanOption s;
    private final BooleanOption t;
    private final BooleanOption u;
    private final BooleanOption v;
    private final BooleanOption w;
    private final rx_ x;
    private final rY y;
    public final ConcurrentHashMap z;
    private static final long A = 41211064202463L;
    private static final Map D = new HashMap(13);

    public pU() {
        long l;
        long l10 = l = A ^ 0x648FCCB29A48L;
        long l11 = l10 ^ 0x6BE6FE5558B8L;
        long l12 = l10 ^ 0xF5473416F4L;
        long l13 = l10 ^ 0x74768EED344BL;
        long l14 = l10 ^ 0x4001B5D303AEL;
        this.a = new BooleanOption("Wardens", false, "Don't render wardens");
        this.b = new BooleanOption("CancelPackets", false, l13, "Cancel packets for warden spawns\nNote: This will cancel all warden spawns, not just rendering, you'll need to re-join the game with this off to see wardens again", (Option)this.a);
        this.c = new IntOption("MaxDistance", 0, 0, 100, 1, "Max distance to render wardens", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = A ^ 0x7696FCCFC257L;
                    int n = dq_.c();
                    try {
                        bl = this.b.a();
                        if (n != 0) break block2;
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
        }, this.a, l11);
        this.d = new BooleanOption("Dying", false, "Don't render dying entities");
        this.e = new ModeOption("InsideEntities", dq_.Off, "Don't render entities inside camera");
        this.f = new BooleanOption("NoLimbInterp", false, "Don't interpolate limbs");
        this.g = new BooleanOption("ForceSneak", false, "Make all players sneak");
        this.h = new rP("Armor", "Options for not rendering armor pieces");
        this.i = new BooleanOption("Head", false, l13, "Don't render head armor", (Option)this.h);
        this.j = new BooleanOption("Chest", false, l13, "Don't render chest armor", (Option)this.h);
        this.k = new BooleanOption("Legs", false, l13, "Don't render leg armor", (Option)this.h);
        this.m = new BooleanOption("Feet", false, l13, "Don't render foot armor", (Option)this.h);
        this.n = new BooleanOption("Trim", false, l13, "Don't render armor trims", (Option)this.h);
        this.o = new BooleanOption("TrueSight", false, "Show invisible entities");
        this.p = new BooleanOption("DroppedItems", false, "Don't render dropped items");
        this.q = new IntOption("DroppedDelay", 0, 0, 100, 1, "Delay dropped item death by this many ticks", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = A ^ 0x69D74C7112FCL;
                    int n = dq_.c();
                    try {
                        bl = this.p.a();
                        if (n != 0) break block2;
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
        });
        this.r = new rP("NoTexture", "Don't render the textures for selected entities");
        this.s = new BooleanOption("Custom", false, l13, "Manually pick which entities to hide textures for by type instead of the group toggles\n'.set norender notextureentities add <entity>' - Add an entity\n'.set norender notextureentities del <entity>' - Remove an entity\n'.set norender notextureentities list' - List entities\n'.set norender notextureentities clear' - Clear entities\n", (Option)this.r);
        this.t = new BooleanOption("Players", false, "Don't render the textures for players", l14, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = A ^ 0x3B14565AA057L;
                    int n = dq_.b();
                    try {
                        bl = this.s.a();
                        if (n == 0) break block2;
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
        }, this.r);
        this.u = new BooleanOption("Animals", false, "Don't render the textures for animals", l14, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = A ^ 0x15EBE024464CL;
                    int n = dq_.c();
                    try {
                        bl = this.s.a();
                        if (n != 0) break block2;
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
        }, this.r);
        this.v = new BooleanOption("Monsters", false, "Don't render the textures for monsters", l14, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = A ^ 0x3005BE730AFBL;
                    int n = dq_.c();
                    try {
                        bl = this.s.a();
                        if (n != 0) break block2;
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
        }, this.r);
        this.w = new BooleanOption("Crystals", false, "Don't render the textures for crystals", l14, () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = A ^ 0x2D09F31E64ADL;
                    int n = dq_.b();
                    try {
                        bl = this.s.a();
                        if (n == 0) break block2;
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
        }, this.r);
        this.x = new rx_("NoTextureEntities", "Entities to hide textures for").a(new Object[]{pU::a});
        this.y = new rY("Entities", "Entity rendering settings", new Option[]{this.a, this.b, this.c, this.d, this.e, this.o, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, this.x}, l12);
        this.z = new ConcurrentHashMap();
    }

    @Override
    public Option[] a(Object[] objectArray) {
        return this.y.a(new Object[0]);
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
    private static boolean a(EntityType entityType) {
        boolean bl;
        EntityType<Entity> entityType2;
        EntityType entityType3;
        int n;
        long l;
        long l10;
        block16: {
            long l11;
            long l12 = l11 = A ^ 0x341822952C0FL;
            l10 = l12 ^ 0x39704E8F5AF9L;
            l = l12 ^ 0x4F69239C95CEL;
            n = dq_.c();
            try {
                entityType3 = entityType;
                entityType2 = EntityTypes.PLAYER;
                if (n != 0) break block16;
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
            entityType2 = EntityTypes.END_CRYSTAL;
        }
        if (entityType3 == entityType2) return true;
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = entityType;
            bl = uU.c(objectArray);
            if (n != 0) return bl;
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

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = A ^ l;
        long l11 = l10 ^ 0x34C2F082C5CL;
        long l12 = l10 ^ 0x6A7075F4E857L;
        long l13 = l10 ^ 0x4B8C37B184F5L;
        CallSite callSite = StringDecryptor.a("r", (long)-39444438474980072L, (long)l);
        boolean bl = this.s.a();
        if (callSite == false) {
            block35: {
                try {
                    if (!bl) break block35;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l13;
                objectArray2[0] = entity.getType();
                return this.x.i(objectArray2);
            }
            bl = entity instanceof Player;
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 == false) {
                try {
                    if (bl) {
                        return this.t.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = entity instanceof EndCrystal;
            }
            callSite2 = callSite;
        }
        if (l >= 0L) {
            if (callSite2 == false) {
                try {
                    if (bl) {
                        return this.w.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = entity;
                bl = uU.a(objectArray3);
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 == false) {
                try {
                    if (bl) {
                        return this.u.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = l11;
                objectArray4[0] = entity;
                bl = uU.b(objectArray4);
            }
            callSite2 = callSite;
        }
        if (callSite2 != false) return bl;
        try {
            if (!bl) return false;
            return this.v.a();
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        boolean bl;
        EquipmentSlot equipmentSlot;
        EquipmentSlot equipmentSlot2;
        CallSite callSite;
        block47: {
            CallSite callSite2;
            EquipmentSlot equipmentSlot3;
            block46: {
                long l = (Long)objectArray[0];
                equipmentSlot3 = (EquipmentSlot)objectArray[1];
                l = A ^ l;
                callSite = StringDecryptor.a("r", (long)-3629970042129936047L, (long)l);
                equipmentSlot2 = equipmentSlot3;
                equipmentSlot = EquipmentSlot.HEAD;
                if (callSite != false) {
                    block43: {
                        try {
                            if (equipmentSlot2 != equipmentSlot) break block43;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        boolean bl2 = this.i.a();
                        if (bl2) return true;
                    }
                    equipmentSlot2 = equipmentSlot3;
                    equipmentSlot = EquipmentSlot.CHEST;
                }
                callSite2 = callSite;
                if (l < 0L) break block46;
                if (callSite2 != false) {
                    block44: {
                        try {
                            if (equipmentSlot2 != equipmentSlot) break block44;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = this.j.a();
                        if (callSite == false) return bl;
                        if (bl) return true;
                    }
                    equipmentSlot2 = equipmentSlot3;
                    equipmentSlot = EquipmentSlot.LEGS;
                }
                if (l < 0L) break block47;
                callSite2 = callSite;
            }
            if (callSite2 != false) {
                block45: {
                    try {
                        if (equipmentSlot2 != equipmentSlot) break block45;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = this.k.a();
                    if (callSite == false) return bl;
                    if (bl) return true;
                }
                equipmentSlot2 = equipmentSlot3;
                equipmentSlot = EquipmentSlot.FEET;
            }
        }
        if (equipmentSlot2 != equipmentSlot) return false;
        try {
            bl = this.m.a();
            if (callSite == false) return bl;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (!bl) return false;
        return true;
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

