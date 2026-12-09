/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.c7;
import dev.boze.client.c8;
import dev.boze.client.di_;
import dev.boze.client.j_;
import dev.boze.client.nJ;
import dev.boze.client.qq_;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.rx_;
import dev.boze.client.uU;
import dev.boze.client.uW;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nF
extends Module
implements j_ {
    public static final nF x;
    public static boolean y;
    public final ModeOption z;
    public final IntOption A;
    public final BooleanOption B;
    private final BooleanOption C;
    private final FloatOption D;
    private final FloatOption E;
    public final BooleanOption F;
    public final FloatOption G;
    public final BooleanOption H;
    public final BooleanOption I;
    public final BooleanOption J;
    public final BooleanOption K;
    public final BooleanOption L;
    public final BooleanOption M;
    public final BooleanOption N;
    public final BooleanOption O;
    public final BooleanOption P;
    public final BooleanOption Q;
    public final BooleanOption R;
    public final ModeOption S;
    public final rx_ T;
    public final rt_ U;
    public final rt_ V;
    public final rt_ W;
    public final rt_ X;
    public final rt_ Y;
    public final rt_ Z;
    public final rt_ aa;
    public final rt_ ab;
    public final rt_ ac;
    public final rt_ ad;
    private static final long bb;
    private static final Map fb;

    private nF() {
        long l;
        long l10 = l = bb ^ 0x3119B0B95018L;
        long l11 = l10 ^ 0x79E988675822L;
        int n = (int)(l11 >>> 32);
        int n10 = (int)(l11 << 32 >>> 48);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x1966835C5F79L;
        super("Chams", "Render entities with shaders and through walls", ModuleCategory.Render, l12);
        this.z = new ModeOption("Mode", c8.Shader, "Mode for Chams\n - Normal: Render entities through walls\n - Shader: Render entities with shaders\n - Both: Do both\n");
        this.A = new IntOption("Range", 250, 10, 500, 10, "Range for chams");
        this.B = new BooleanOption("Textured", true, "Show entity textures through chams", () -> {
            boolean bl;
            long l = bb ^ 0x36AEAF4E9056L;
            try {
                bl = this.z.a() == c8.Shader;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.C = new BooleanOption("Glint", false, "Render enchantment glint overlay on Chams entities", () -> {
            boolean bl;
            long l = bb ^ 0x3DF38ED6C0E4L;
            try {
                bl = this.z.a() != c8.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.D = new FloatOption("Scale", 0.25f, 0.01f, 1.0f, n, 0.01f, "Glint texture tiling scale", (short)n10, this.C, n11);
        this.E = new FloatOption("Speed", 1.0f, 0.1f, 5.0f, n, 0.1f, "Glint scroll speed multiplier", (short)n10, this.C, n11);
        this.F = new BooleanOption("Pulse", false, "Brighten/darken entity color when damaged\nOnly works on static/changing colors\nWon't apply to entities with gradient colors\n", () -> {
            boolean bl;
            long l = bb ^ 0x2D0A48ACA5A3L;
            try {
                bl = this.z.a() != c8.Normal;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.G = new FloatOption("Intensity", 0.5f, -1.0f, 1.0f, n, 0.05f, "Positive brightens toward white, negative darkens toward black", (short)n10, this.F, n11);
        this.H = new BooleanOption("Custom", false, "Manually pick which entities to apply Chams to by type instead of the group toggles\n'.set chams entities add <entity>' - Add an entity\n'.set chams entities del <entity>' - Remove an entity\n'.set chams entities list' - List entities\n'.set chams entities clear' - Clear entities\n");
        this.I = new BooleanOption("Players", true, "Apply Chams to players", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x24338E55FB12L;
                    int n = di_.c();
                    try {
                        bl = this.H.a();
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
        });
        this.J = new BooleanOption("Friends", true, "Apply Chams to friends", () -> {
            boolean bl;
            long l = bb ^ 0x612FEA51127BL;
            long l10 = l ^ 0x169DD9A76FF8L;
            int n = di_.c();
            try {
                bl = this.H.a();
                if (n == 0) return bl;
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
                if (!this.d(objectArray)) return false;
            }
            return true;
        });
        this.K = new BooleanOption("Targets", true, "Apply Chams to targets", () -> {
            boolean bl;
            long l = bb ^ 0xC6AB05057BFL;
            long l10 = l ^ 0x7BD883A62A3CL;
            int n = di_.c();
            try {
                bl = this.H.a();
                if (n == 0) return bl;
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
                if (!this.d(objectArray)) return false;
            }
            return true;
        });
        this.L = new BooleanOption("Animals", true, "Apply Chams to animals", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x96CB4C8EE93L;
                    int n = di_.c();
                    try {
                        bl = this.H.a();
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
        });
        this.M = new BooleanOption("Monsters", true, "Apply Chams to monsters", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x430FB38225F8L;
                    int n = di_.c();
                    try {
                        bl = this.H.a();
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
        });
        this.N = new BooleanOption("Crystals", true, "Apply Chams to crystals", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x3F01FE5B9A9CL;
                    int n = di_.c();
                    try {
                        bl = this.H.a();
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
        });
        this.O = new BooleanOption("Items", false, "Apply Chams to dropped items", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x40E4C8BC3C9BL;
                    int n = di_.c();
                    try {
                        bl = this.H.a();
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
        });
        this.P = new BooleanOption("ArmorStands", false, "Apply Chams to armor stands", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x12BD60C8D373L;
                    int n = di_.c();
                    try {
                        bl = this.H.a();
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
        });
        this.Q = new BooleanOption("ItemFrames", false, "Apply Chams to item frames", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x58033E3B5901L;
                    int n = di_.b();
                    try {
                        bl = this.H.a();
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
        this.R = new BooleanOption("Invisibles", true, "Apply Chams to invisible entities");
        this.S = new ModeOption("Hands", c7.Off, "Apply Chams shader to first-person hands");
        this.T = new rx_("Entities", "Entities to apply Chams to").a(new Object[]{nF::a});
        this.U = new rt_("Player", qx_.r, "Color for players", () -> this.I.a());
        this.V = new rt_("Friend", qx_.s, "Color for friends", () -> this.J.a());
        this.W = new rt_("Target", qx_.t, "Color for targets", () -> this.K.a());
        this.X = new rt_("Animal", qx_.u, "Color for animals", () -> this.L.a());
        this.Y = new rt_("Monster", qx_.t, "Color for monsters", () -> this.M.a());
        this.Z = new rt_("Crystal", qx_.v, "Color for crystals", () -> this.N.a());
        this.aa = new rt_("Item", qx_.i, "Color for items", () -> this.O.a());
        this.ab = new rt_("ArmorStand", qx_.i, "Color for armor stands", () -> this.P.a());
        this.ac = new rt_("ItemFrame", qx_.i, "Color for item frames", () -> this.Q.a());
        this.ad = new rt_("Hand", qx_.r, "Color for hands", () -> {
            boolean bl;
            long l = bb ^ 0x57C3B4D0605DL;
            try {
                bl = this.S.a() != c7.Off;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.U.o = true;
        this.V.o = true;
        this.W.o = true;
        this.X.o = true;
        this.Y.o = true;
        this.Z.o = true;
        this.aa.o = true;
        this.ab.o = true;
        this.ac.o = true;
        this.ad.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean c(Object[] objectArray) {
        nF nF2;
        block10: {
            long l = (Long)objectArray[0];
            l = bb ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)7114610665849317671L, (long)l);
            Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)7106546011787971330L, (long)l);
            if (callSite != false) {
                try {
                    if (object == false) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nF2 = this;
                if (l <= 0L) break block10;
                object = nF2.C.a();
            }
            if (object == false) return false;
            nF2 = this;
        }
        if (nF2.z.a() == c8.Normal) return false;
        return true;
    }

    public float a(Object[] objectArray) {
        return this.D.a(new Object[0]).floatValue();
    }

    public float b(Object[] objectArray) {
        return this.E.a(new Object[0]).floatValue();
    }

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
        block40: {
            block39: {
                block38: {
                    block37: {
                        block36: {
                            long l11;
                            long l12 = l11 = bb ^ 0x598B4F271ACFL;
                            l10 = l12 ^ 0x2E2070B4164BL;
                            l = l12 ^ 0x58391DA7D97CL;
                            n = di_.b();
                            try {
                                entityType3 = entityType;
                                entityType2 = EntityTypes.PLAYER;
                                if (n != 0) break block36;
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
                                if (entityType3 == entityType2) return true;
                            }
                            entityType3 = entityType;
                            entityType2 = EntityTypes.END_CRYSTAL;
                        }
                        try {
                            if (n != 0) break block37;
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
                            if (entityType3 == entityType2) return true;
                        }
                        entityType3 = entityType;
                        entityType2 = EntityTypes.ITEM;
                    }
                    try {
                        if (n != 0) break block38;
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
                        if (entityType3 == entityType2) return true;
                    }
                    entityType3 = entityType;
                    entityType2 = EntityTypes.ARMOR_STAND;
                }
                try {
                    if (n != 0) break block39;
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
                    if (entityType3 == entityType2) return true;
                }
                entityType3 = entityType;
                entityType2 = EntityTypes.ITEM_FRAME;
            }
            try {
                if (n != 0) break block40;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException6) {
                    try {
                        throw new RuntimeException(matchException6);
                    }
                    catch (MatchException matchException7) {
                        throw new RuntimeException(matchException7);
                    }
                }
            }
            {
                if (entityType3 == entityType2) return true;
                entityType3 = entityType;
            }
            entityType2 = EntityTypes.GLOW_ITEM_FRAME;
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
            catch (MatchException matchException8) {
                try {
                    throw new RuntimeException(matchException8);
                }
                catch (MatchException matchException9) {
                    throw new RuntimeException(matchException9);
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

    private boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x2D5B91C6011DL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.T.i(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean e(Object[] objectArray) {
        Enum enum_;
        block13: {
            block14: {
                Object object;
                block12: {
                    long l = (Long)objectArray[0];
                    l = bb ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)-9105354856733832648L, (long)l);
                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9115037951893395427L, (long)l);
                    if (callSite == false) return (boolean)object;
                    try {
                        if (object == false) break block12;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    enum_ = this.z.a();
                    if (l <= 0L) break block13;
                    if (enum_ != c8.Normal) break block14;
                }
                object = false;
                return (boolean)object;
            }
            enum_ = this.S.a();
        }
        if (enum_ == c7.Off) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean f(Object[] objectArray) {
        Enum enum_;
        block13: {
            block14: {
                Object object;
                block12: {
                    long l = (Long)objectArray[0];
                    l = bb ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)6047521902433228918L, (long)l);
                    object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)6038962507851070035L, (long)l);
                    if (callSite == false) return (boolean)object;
                    try {
                        if (object == false) break block12;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    enum_ = this.z.a();
                    if (l <= 0L) break block13;
                    if (enum_ != c8.Normal) break block14;
                }
                object = false;
                return (boolean)object;
            }
            enum_ = this.S.a();
        }
        if (enum_ != c7.On) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l10 = (l = bb ^ l) ^ 0x19A4C229A1BEL;
            CallSite callSite = StringDecryptor.a("r", (long)-1247481580642376405L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-1371824295253533141L, (long)l);
            if (callSite != false) {
                try {
                    if (object == false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.ad.a((Object[])new Object[0]).b instanceof qs_;
            }
            if (callSite == false) return (boolean)object;
            if (object == false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l10 = (l = bb ^ l) ^ 0x17C5FF0F2544L;
            CallSite callSite = StringDecryptor.a("r", (long)7658934655798829521L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)7497441642577599185L, (long)l);
            if (callSite != false) {
                try {
                    if (object == false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.ad.a((Object[])new Object[0]).b instanceof qs_;
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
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
    public boolean i(Object[] objectArray) {
        Object object;
        long l;
        Entity entity;
        long l10;
        block27: {
            l10 = (Long)objectArray[0];
            entity = (Entity)objectArray[1];
            l = (l10 = bb ^ l10) ^ 0x4FAD3EA6C8E3L;
            CallSite callSite = StringDecryptor.a("r", (long)984795077825876470L, (long)l10);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)1093488548401981105L, (long)l10);
            if (callSite == false) {
                try {
                    if (object == false) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                float f = entity.distanceTo(nF.l.player) - (float)this.A.a(new Object[0]).intValue();
                object = f == 0.0f ? 0 : (f > 0.0f ? 1 : -1);
            }
            CallSite callSite2 = callSite;
            if (l10 >= 0L) {
                if (callSite2 == false) {
                    try {
                        if (object > 0) {
                            return false;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = this.R.a();
                }
                callSite2 = callSite;
            }
            if (callSite2 != false) return (boolean)object;
            try {
                if (object != false) break block27;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = entity.isInvisible();
            if (callSite != false) return (boolean)object;
            if (object != false) {
                return false;
            }
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = entity;
        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)881137406398928899L, (long)l10);
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean j(Object[] objectArray) {
        Object object;
        long l;
        Entity entity;
        long l10;
        block34: {
            l10 = (Long)objectArray[0];
            entity = (Entity)objectArray[1];
            l = (l10 = bb ^ l10) ^ 0x1499E1291626L;
            CallSite callSite = StringDecryptor.a("r", (long)-3211089817168081101L, (long)l10);
            nF nF2 = x;
            if (callSite == false) {
                try {
                    if (StringDecryptor.a("\u00fd", (Object)nF2, (Object)new Object[0], (long)-3320981145528895372L, (long)l10) == false) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nF2 = this;
            }
            if (l10 > 0L && callSite == false) {
                try {
                    if (nF2.z.a() != c8.Shader) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nF2 = this;
            }
            object = nF2.B.a();
            CallSite callSite2 = callSite;
            if (l10 >= 0L) {
                if (callSite2 == false) {
                    try {
                        if (object) {
                            return false;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = this.R.a();
                }
                callSite2 = callSite;
            }
            if (callSite2 != false) return object;
            try {
                if (object) break block34;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = entity.isInvisible();
            if (callSite != false) return object;
            if (object) {
                return false;
            }
        }
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l;
        objectArray2[0] = entity;
        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-3242812760836782394L, (long)l10);
        return object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean k(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = bb ^ l;
        long l11 = l10 ^ 0xA42B5918D02L;
        long l12 = l10 ^ 0x3D132668DBCAL;
        long l13 = l10 ^ 0x34DD97E7271EL;
        long l14 = l10 ^ 0x542F7C941FC1L;
        long l15 = l10 ^ 0x75D33ED17363L;
        CallSite callSite = StringDecryptor.a("r", (long)856987892170708920L, (long)l);
        boolean bl = this.H.a();
        if (callSite == false) {
            block142: {
                CallSite callSite2;
                Object object;
                block144: {
                    block145: {
                        Player player;
                        block143: {
                            try {
                                if (!bl) break block142;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            boolean bl2 = entity instanceof Player;
                            if (!bl2) {
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = l15;
                                objectArray2[0] = entity.getType();
                                return this.T.i(objectArray2);
                            }
                            player = (Player)entity;
                            if (entity == nF.l.player) {
                                CallSite callSite3;
                                try {
                                    callSite3 = StringDecryptor.a("\u00fd", (Object)nJ.x, (Object)new Object[0], (long)676325132084257023L, (long)l);
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (callSite3 != false) break block143;
                                object = nF.l.options.getCameraType().isFirstPerson();
                                callSite2 = callSite;
                                if (l < 0L) break block144;
                                if (callSite2 != false) break block145;
                                if (object) {
                                    return false;
                                }
                            }
                        }
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l11;
                        objectArray3[0] = player;
                        object = StringDecryptor.a("r", (Object)objectArray3, (long)824309095054140063L, (long)l);
                    }
                    callSite2 = callSite;
                }
                if (l > 0L) {
                    if (callSite2 == false) {
                        try {
                            if (object) {
                                return false;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = l15;
                        objectArray4[0] = EntityTypes.PLAYER;
                        object = this.T.i(objectArray4);
                    }
                    callSite2 = callSite;
                }
                if (l >= 0L) {
                    if (callSite2 == false) {
                        try {
                            if (!object) {
                                return false;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = l13;
                        objectArray5[0] = entity;
                        object = StringDecryptor.a("r", (Object)objectArray5, (long)817593288454832125L, (long)l);
                    }
                    callSite2 = callSite;
                }
                if (l >= 0L) {
                    if (callSite2 == false) {
                        try {
                            if (object) {
                                return this.J.a();
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        object = uW.a(new Object[]{entity});
                    }
                    callSite2 = callSite;
                }
                if (callSite2 != false) return object;
                try {
                    if (!object) return true;
                    return this.K.a();
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
            }
            bl = entity instanceof EndCrystal;
        }
        CallSite callSite4 = callSite;
        if (l > 0L) {
            if (callSite4 == false) {
                try {
                    if (bl) {
                        return this.N.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = entity instanceof ItemEntity;
            }
            callSite4 = callSite;
        }
        if (l > 0L) {
            if (callSite4 == false) {
                try {
                    if (bl) {
                        return this.O.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = entity instanceof ArmorStand;
            }
            callSite4 = callSite;
        }
        if (l >= 0L) {
            if (callSite4 == false) {
                try {
                    if (bl) {
                        return this.P.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = entity instanceof ItemFrame;
            }
            callSite4 = callSite;
        }
        if (l > 0L) {
            if (callSite4 == false) {
                try {
                    if (bl) {
                        return this.Q.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = entity instanceof Player;
            }
            callSite4 = callSite;
        }
        if (l >= 0L) {
            if (callSite4 == false) {
                if (bl) {
                    CallSite callSite5;
                    Object object;
                    block148: {
                        block146: {
                            Player player;
                            block147: {
                                player = (Player)entity;
                                if (entity == nF.l.player) {
                                    try {
                                        object = StringDecryptor.a("\u00fd", (Object)nJ.x, (Object)new Object[0], (long)676325132084257023L, (long)l);
                                        if (callSite != false) break block146;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (object != false) break block147;
                                    object = nF.l.options.getCameraType().isFirstPerson();
                                    callSite5 = callSite;
                                    if (l <= 0L) break block148;
                                    if (callSite5 != false) break block146;
                                    if (object != false) {
                                        return false;
                                    }
                                }
                            }
                            Object[] objectArray6 = new Object[2];
                            objectArray6[1] = l11;
                            objectArray6[0] = player;
                            object = StringDecryptor.a("r", (Object)objectArray6, (long)824309095054140063L, (long)l);
                        }
                        callSite5 = callSite;
                    }
                    if (l >= 0L) {
                        if (callSite5 == false) {
                            try {
                                if (object != false) {
                                    return false;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray7 = new Object[2];
                            objectArray7[1] = l13;
                            objectArray7[0] = entity;
                            object = StringDecryptor.a("r", (Object)objectArray7, (long)817593288454832125L, (long)l);
                        }
                        callSite5 = callSite;
                    }
                    if (l > 0L) {
                        if (callSite5 == false) {
                            try {
                                if (object != false) {
                                    return this.J.a();
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            object = uW.a(new Object[]{entity});
                        }
                        callSite5 = callSite;
                    }
                    if (callSite5 != false) return (boolean)object;
                    try {
                        if (object != false) {
                            return this.K.a();
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = this.I.a();
                    return (boolean)object;
                }
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = l14;
                objectArray8[0] = entity;
                bl = uU.a(objectArray8);
            }
            callSite4 = callSite;
        }
        if (l > 0L) {
            if (callSite4 == false) {
                try {
                    if (bl) {
                        return this.L.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = l12;
                objectArray9[0] = entity;
                bl = uU.b(objectArray9);
            }
            callSite4 = callSite;
        }
        if (callSite4 != false) return bl;
        try {
            if (!bl) return false;
            return this.M.a();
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

    static {
        bb = 105245512224429L;
        fb = new HashMap(13);
        x = new nF();
        y = false;
    }

    private static String b(byte[] byArray) {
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

