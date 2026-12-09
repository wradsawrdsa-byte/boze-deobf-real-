/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.gT;
import dev.boze.client.lv_;
import dev.boze.client.nJ;
import dev.boze.client.nY;
import dev.boze.client.pO;
import dev.boze.client.pP;
import dev.boze.client.qV;
import dev.boze.client.qX;
import dev.boze.client.qk_;
import dev.boze.client.qr_;
import dev.boze.client.qx_;
import dev.boze.client.r1;
import dev.boze.client.rt_;
import dev.boze.client.t5;
import dev.boze.client.tP;
import dev.boze.client.t_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.entity.projectile.arrow.Arrow;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.entity.projectile.hurtingprojectile.DragonFireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.LargeFireball;
import net.minecraft.world.entity.projectile.hurtingprojectile.WitherSkull;
import net.minecraft.world.entity.projectile.throwableitemprojectile.AbstractThrownPotion;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEgg;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownExperienceBottle;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.EggItem;
import net.minecraft.world.item.EnderpearlItem;
import net.minecraft.world.item.ExperienceBottleItem;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SnowballItem;
import net.minecraft.world.item.SplashPotionItem;
import net.minecraft.world.item.TridentItem;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class n3
extends Module {
    public static final n3 x;
    private final BooleanOption y;
    private final rt_ z;
    private final rt_ A;
    private final rt_ B;
    public final rt_ C;
    public final BooleanOption D;
    private final FloatOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    public final BooleanOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    public final FloatOption K;
    public final BooleanOption L;
    private final BooleanOption M;
    private final BooleanOption N;
    private final BooleanOption O;
    private final BooleanOption P;
    private final BooleanOption Q;
    private final BooleanOption R;
    private final BooleanOption S;
    private final BooleanOption T;
    private final BooleanOption U;
    private final BooleanOption V;
    private static final double W;
    public final t5 X;
    public final qV Y;
    private final List Z;
    private final List aa;
    private final Map ab;
    public qk_ ac;
    public qk_ ad;
    private Vec3 ae;
    private static final long bb;
    private static final Map fb;

    public n3() {
        long l;
        long l10 = l = bb ^ 0x1F851ABB6C44L;
        long l11 = l10 ^ 0x7740CB856723L;
        int n = (int)(l11 >>> 32);
        int n10 = (int)(l11 << 32 >>> 48);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x558AE28DBB68L;
        long l13 = l10 ^ 0x17CFC0BE6078L;
        super("Trajectories", "Predicts projectile trajectories", ModuleCategory.Render, l13);
        this.y = new BooleanOption("Shader", false, "Apply line bloom effect\nThickness in Shader module controls bloom strength\n");
        this.z = new rt_("HeldColor", qx_.j, "Color for held item trajectories");
        this.A = new rt_("ThrownColor", qx_.j, "Color for thrown item trajectories");
        this.B = new rt_("TrailColor", qx_.j, "Color for trails");
        this.C = new rt_("HitsColor", qx_.j, "Color for block/entity hits");
        this.D = new BooleanOption("MapColors", false, "Map changing colors to line progress not time\nOnly applies to changing colors\n", () -> {
            boolean bl;
            long l = bb ^ 0x52DA0A2192EEL;
            int n = di_.b();
            try {
                bl = this.z.a((Object[])new Object[0]).b instanceof qr_;
                if (n != 0) return bl;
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
                            try {
                                throw new RuntimeException(matchException4);
                            }
                            catch (MatchException matchException5) {
                                throw new RuntimeException(matchException5);
                            }
                        }
                    }
                }
            }
            {
                if (bl) return true;
                if (this.A.a((Object[])new Object[0]).b instanceof qr_) return true;
            }
            if (!(this.B.a((Object[])new Object[0]).b instanceof qr_)) return false;
            return true;
        });
        this.E = new FloatOption("TrailLinger", 0.0f, 0.0f, 5.0f, 0.05f, "Trail linger time in seconds");
        this.F = new BooleanOption("AllPlayers", true, "Predict trajectories for all players");
        this.G = new BooleanOption("Held", true, "Predict arrow trajectories");
        this.H = new BooleanOption("ModZoom", false, l12, "Center the camera on the predicted hit point while Zoom is active\n", (Option)this.G);
        this.I = new BooleanOption("Thrown", true, "Predict arrow trajectories");
        this.J = new BooleanOption("Trails", true, "Draw trails behind projectiles");
        this.K = new FloatOption("Duration", 0.5f, 0.1f, 60.0f, n, 0.1f, "Trail duration", (short)n10, this.J, n11);
        this.L = new BooleanOption("Fade", true, l12, "Fade trails", (Option)this.J);
        this.M = new BooleanOption("Arrows", true, "Predict arrow trajectories");
        this.N = new BooleanOption("Pearls", true, "Predict pearl trajectories");
        this.O = new BooleanOption("Tridents", true, "Predict trident trajectories");
        this.P = new BooleanOption("Xp", false, "Predict xp trajectories");
        this.Q = new BooleanOption("Potions", false, "Predict potion trajectories");
        this.R = new BooleanOption("Eggs", false, "Predict egg trajectories");
        this.S = new BooleanOption("Snowball", false, "Predict snowball trajectories");
        this.T = new BooleanOption("FishingRods", false, "Predict fishing rod trajectories");
        this.U = new BooleanOption("Fireballs", false, "Predict fireball trajectories");
        this.V = new BooleanOption("WitherSkulls", false, "Predict wither skull trajectories");
        this.X = new t5();
        this.Y = new qV(Vector3d::new);
        this.Z = new ArrayList();
        this.aa = new ArrayList();
        this.ab = new HashMap();
        this.ae = null;
        this.z.o = true;
        this.A.o = true;
        this.B.o = true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gT gT2) {
        long l;
        block108: {
            boolean bl;
            boolean bl2;
            long l10;
            long l11;
            block107: {
                Entity entity;
                double d;
                long l12;
                long l13;
                block105: {
                    long l14;
                    long l15;
                    block104: {
                        long l16;
                        long l17;
                        long l18;
                        block103: {
                            block102: {
                                long l19;
                                long l20;
                                block101: {
                                    n3 n32;
                                    long l21;
                                    long l22 = l21 = bb ^ 0x3F53B2D5F85L;
                                    l13 = l22 ^ 0x300975428E5AL;
                                    long l23 = l22 ^ 0xC155DFCE3D8L;
                                    l18 = l22 ^ 0x2C1DC0CA9892L;
                                    l = l22 ^ 0x288087F34AFEL;
                                    l20 = l22 ^ 0x67D4B763D73AL;
                                    l17 = l22 ^ 0x1B5824493674L;
                                    l15 = l22 ^ 0x1703A20FCD59L;
                                    l19 = l22 ^ 0x7692F0816C5EL;
                                    l16 = l22 ^ 0x63A8200CC410L;
                                    long l24 = l22 ^ 0x2035B31D5E6DL;
                                    l11 = l22 ^ 0x43D6A112D1C4L;
                                    l10 = l22 ^ 0x4657FEC46EC8L;
                                    l12 = l22 ^ 0x76C13FA55C62L;
                                    l14 = l22 ^ 0x16D128D5E598L;
                                    int n = di_.b();
                                    try {
                                        try {
                                            Object[] objectArray = new Object[1];
                                            objectArray[0] = l24;
                                            if (!r1.a(objectArray)) {
                                                return;
                                            }
                                        }
                                        catch (MatchException matchException) {
                                            throw new RuntimeException(matchException);
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    this.ae = null;
                                    try {
                                        n32 = this;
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
                                        if (n32.ac != null) break block101;
                                    }
                                    this.ac = new qk_(false, l23, false);
                                }
                                try {
                                    try {
                                        if (!this.y.a().booleanValue()) break block102;
                                    }
                                    catch (MatchException matchException) {
                                        throw new RuntimeException(matchException);
                                    }
                                    Object[] objectArray = new Object[2];
                                    objectArray[1] = l19;
                                    objectArray[0] = (int)nY.x.I.a(new Object[0]);
                                    qX.e(objectArray);
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l20;
                                    this.ad = qX.a(objectArray2);
                                    break block103;
                                }
                                catch (MatchException matchException) {
                                    try {
                                        throw new RuntimeException(matchException);
                                    }
                                    catch (MatchException matchException3) {
                                        throw new RuntimeException(matchException3);
                                    }
                                }
                            }
                            this.ad = null;
                        }
                        try {
                            this.ab.entrySet().removeIf(entry -> {
                                boolean bl;
                                long l = bb ^ 0x6C4FEB17CED7L;
                                try {
                                    bl = n3.l.level.getEntity((Integer)entry.getKey()) == null;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                                return bl;
                            });
                            if (!this.J.a().booleanValue()) break block104;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        for (pO pO2 : this.aa) {
                            pO pO3;
                            Entity entity2;
                            try {
                                entity2 = n3.l.level.getEntity(pO2.g);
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
                                        try {
                                            throw new RuntimeException(matchException5);
                                        }
                                        catch (MatchException matchException6) {
                                            throw new RuntimeException(matchException6);
                                        }
                                    }
                                }
                            }
                            {
                                if (entity2 != null) continue;
                                pO3 = pO2;
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = (double)(this.E.a(new Object[0]).floatValue() * 1000.0f);
                            objectArray[0] = l16;
                            if (!pO3.d.a(objectArray)) continue;
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l18;
                            pO2.a(objectArray3);
                        }
                        for (Entity entity3 : n3.l.level.entitiesForRendering()) {
                            Entity entity4;
                            n3 n33;
                            Entity entity5;
                            n3 n34;
                            int n;
                            try {
                                try {
                                    n = entity3.tickCount;
                                }
                                catch (MatchException matchException) {
                                    throw new RuntimeException(matchException);
                                }
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException7) {
                                    try {
                                        throw new RuntimeException(matchException7);
                                    }
                                    catch (MatchException matchException8) {
                                        throw new RuntimeException(matchException8);
                                    }
                                }
                            }
                            {
                                if (n <= 1) continue;
                                n34 = this;
                                entity5 = entity3;
                            }
                            Object[] objectArray = new Object[2];
                            objectArray[1] = l13;
                            objectArray[0] = entity5;
                            boolean bl3 = n34.b(objectArray);
                            try {
                                if (!bl3) continue;
                                n33 = this;
                                entity4 = entity3;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            d = gT2.e;
                            entity = entity4;
                            Object[] objectArray4 = new Object[3];
                            objectArray4[2] = d;
                            objectArray4[1] = entity;
                            objectArray4[0] = l17;
                            n33.b(objectArray4);
                        }
                        for (pO pO4 : this.aa) {
                            try {
                                Object[] objectArray = new Object[3];
                                objectArray[2] = this.B.a(new Object[0]);
                                objectArray[1] = gT2;
                                objectArray[0] = l10;
                                pO4.f(objectArray);
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                        }
                    }
                    try {
                        if (!this.G.a().booleanValue()) break block105;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    for (Player player : n3.l.level.players()) {
                        LocalPlayer localPlayer;
                        Player player2;
                        block106: {
                            n3 n35;
                            try {
                                n35 = this;
                            }
                            catch (MatchException matchException) {
                                try {
                                    throw new RuntimeException(matchException);
                                }
                                catch (MatchException matchException9) {
                                    try {
                                        throw new RuntimeException(matchException9);
                                    }
                                    catch (MatchException matchException10) {
                                        try {
                                            throw new RuntimeException(matchException10);
                                        }
                                        catch (MatchException matchException11) {
                                            throw new RuntimeException(matchException11);
                                        }
                                    }
                                }
                            }
                            {
                                if (n35.F.a().booleanValue()) break block106;
                            }
                            if (player != n3.l.player) continue;
                        }
                        try {
                            Object[] objectArray = new Object[3];
                            objectArray[2] = (double)gT2.e;
                            objectArray[1] = player;
                            objectArray[0] = l14;
                            this.c(objectArray);
                            player2 = player;
                            localPlayer = n3.l.player;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        try {
                            if (player2 == localPlayer) {
                                Object[] objectArray = new Object[1];
                                objectArray[0] = l15;
                                this.a(objectArray);
                            }
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        for (pO pO5 : this.Z) {
                            Object[] objectArray = new Object[3];
                            objectArray[2] = this.z.a(new Object[0]);
                            objectArray[1] = gT2;
                            objectArray[0] = l10;
                            pO5.f(objectArray);
                        }
                    }
                }
                try {
                    if (!this.I.a().booleanValue()) break block107;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                for (Entity entity6 : n3.l.level.entitiesForRendering()) {
                    Entity entity7;
                    n3 n36;
                    Entity entity8;
                    n3 n37;
                    boolean bl4;
                    try {
                        try {
                            bl4 = entity6 instanceof Projectile;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException12) {
                            try {
                                throw new RuntimeException(matchException12);
                            }
                            catch (MatchException matchException13) {
                                throw new RuntimeException(matchException13);
                            }
                        }
                    }
                    {
                        if (!bl4) continue;
                        n37 = this;
                        entity8 = entity6;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l13;
                    objectArray[0] = entity8;
                    boolean bl5 = n37.b(objectArray);
                    try {
                        if (!bl5) continue;
                        n36 = this;
                        entity7 = entity6;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    d = gT2.e;
                    entity = entity7;
                    Object[] objectArray5 = new Object[3];
                    objectArray5[2] = d;
                    objectArray5[1] = entity;
                    objectArray5[0] = l12;
                    n36.e(objectArray5);
                    for (pO pO5 : this.Z) {
                        Object[] objectArray6 = new Object[3];
                        objectArray6[2] = this.A.a(new Object[0]);
                        objectArray6[1] = gT2;
                        objectArray6[0] = l10;
                        pO5.f(objectArray6);
                    }
                }
            }
            try {
                bl2 = this.G.a();
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                if (!bl2) break block108;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException14) {
                    try {
                        throw new RuntimeException(matchException14);
                    }
                    catch (MatchException matchException15) {
                        throw new RuntimeException(matchException15);
                    }
                }
            }
            {
                boolean bl6 = lv_.x.m(new Object[0]);
                if (!bl6) break block108;
            }
            boolean bl7 = lv_.x.G.a();
            try {
                try {
                    if (!bl7) break block108;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = lv_.x.G.e(new Object[0]);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            if (bl) {
                Object[] objectArray = new Object[3];
                objectArray[2] = l11;
                objectArray[1] = (double)gT2.e;
                objectArray[0] = n3.l.player;
                this.d(objectArray);
                for (pO pO6 : this.Z) {
                    try {
                        Object[] objectArray7 = new Object[3];
                        objectArray7[2] = this.z.a(new Object[0]);
                        objectArray7[1] = gT2;
                        objectArray7[0] = l10;
                        pO6.f(objectArray7);
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = gT2.b;
        this.ac.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        CallSite callSite;
        boolean bl;
        CallSite callSite2;
        long l;
        Item item;
        block65: {
            block66: {
                block67: {
                    boolean bl2;
                    block64: {
                        item = (Item)objectArray[0];
                        l = (Long)objectArray[1];
                        l = bb ^ l;
                        callSite2 = StringDecryptor.a("r", (long)-4596638279970010194L, (long)l);
                        bl2 = item instanceof BowItem;
                        if (callSite2 == false) return bl2;
                        try {
                            if (bl2) break block64;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = item instanceof CrossbowItem;
                        callSite = callSite2;
                        if (l < 0L) break block65;
                        if (callSite == false) break block66;
                        if (!bl) break block67;
                    }
                    bl2 = this.M.a();
                    return bl2;
                }
                bl = item instanceof EnderpearlItem;
            }
            callSite = callSite2;
        }
        if (l > 0L) {
            if (callSite != false) {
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
                bl = item instanceof TridentItem;
            }
            callSite = callSite2;
        }
        if (l >= 0L) {
            if (callSite != false) {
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
                bl = item instanceof ExperienceBottleItem;
            }
            callSite = callSite2;
        }
        if (l > 0L) {
            if (callSite != false) {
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
                bl = item instanceof SplashPotionItem;
            }
            callSite = callSite2;
        }
        if (l > 0L) {
            if (callSite != false) {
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
                bl = item instanceof EggItem;
            }
            callSite = callSite2;
        }
        if (l >= 0L) {
            if (callSite != false) {
                try {
                    if (bl) {
                        return this.R.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = item instanceof SnowballItem;
            }
            callSite = callSite2;
        }
        if (l >= 0L) {
            if (callSite != false) {
                try {
                    if (bl) {
                        return this.S.a();
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = item instanceof FishingRodItem;
            }
            callSite = callSite2;
        }
        if (callSite == false) return bl;
        try {
            if (!bl) return false;
            return this.T.a();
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
    private boolean b(Object[] objectArray) {
        CallSite callSite;
        boolean bl;
        block101: {
            CallSite callSite2;
            block102: {
                Entity entity;
                block103: {
                    boolean bl2;
                    block100: {
                        entity = (Entity)objectArray[0];
                        long l = (Long)objectArray[1];
                        long l10 = (l = bb ^ l) ^ 0x42BFE06B9D7DL;
                        callSite2 = StringDecryptor.a("r", (long)-3042536465676662374L, (long)l);
                        bl2 = entity instanceof Arrow;
                        if (callSite2 == false) {
                            try {
                                if (bl2) {
                                    return this.M.a();
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            bl2 = entity instanceof ThrownEnderpearl;
                        }
                        CallSite callSite3 = callSite2;
                        if (l >= 0L) {
                            if (callSite3 == false) {
                                block97: {
                                    Boolean bl3;
                                    block98: {
                                        try {
                                            if (!bl2) break block97;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        bl3 = this.N.a();
                                        if (callSite2 != false) break block98;
                                        if (!bl3.booleanValue()) {
                                            return false;
                                        }
                                        bl3 = this.ab.get(entity.getId());
                                    }
                                    pP pP2 = (pP)((Object)bl3);
                                    Vector3d vector3d = new Vector3d(entity.getX(), entity.getY(), entity.getZ());
                                    pP pP3 = pP2;
                                    if (l >= 0L && callSite2 == false) {
                                        block99: {
                                            try {
                                                if (pP3 != null) break block99;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            this.ab.put(entity.getId(), new pP(entity.getId(), vector3d));
                                            return true;
                                        }
                                        pP3 = pP2;
                                    }
                                    Object[] objectArray2 = new Object[2];
                                    objectArray2[1] = vector3d;
                                    objectArray2[0] = l10;
                                    Object object = StringDecryptor.a("\u00fd", (Object)pP3, (Object)objectArray2, (long)-2944475058702414923L, (long)l);
                                    if (callSite2 != false) return (boolean)object;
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
                                    object = true;
                                    return (boolean)object;
                                }
                                bl2 = entity instanceof ThrownTrident;
                            }
                            callSite3 = callSite2;
                        }
                        if (l > 0L) {
                            if (callSite3 == false) {
                                try {
                                    if (bl2) {
                                        return this.O.a();
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl2 = entity instanceof ThrownExperienceBottle;
                            }
                            callSite3 = callSite2;
                        }
                        if (l > 0L) {
                            if (callSite3 == false) {
                                try {
                                    if (bl2) {
                                        return this.P.a();
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl2 = entity instanceof AbstractThrownPotion;
                            }
                            callSite3 = callSite2;
                        }
                        if (l > 0L) {
                            if (callSite3 == false) {
                                try {
                                    if (bl2) {
                                        return this.Q.a();
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl2 = entity instanceof ThrownEgg;
                            }
                            callSite3 = callSite2;
                        }
                        if (l >= 0L) {
                            if (callSite3 == false) {
                                try {
                                    if (bl2) {
                                        return this.R.a();
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl2 = entity instanceof Snowball;
                            }
                            callSite3 = callSite2;
                        }
                        if (l > 0L) {
                            if (callSite3 == false) {
                                try {
                                    if (bl2) {
                                        return this.S.a();
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl2 = entity instanceof FishingHook;
                            }
                            callSite3 = callSite2;
                        }
                        if (l >= 0L) {
                            if (callSite3 == false) {
                                try {
                                    if (bl2) {
                                        return this.T.a();
                                    }
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl2 = entity instanceof LargeFireball;
                            }
                            callSite3 = callSite2;
                        }
                        if (callSite3 != false) return bl2;
                        try {
                            if (bl2) break block100;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = entity instanceof DragonFireball;
                        callSite = callSite2;
                        if (l <= 0L) break block101;
                        if (callSite != false) break block102;
                        if (!bl) break block103;
                    }
                    bl2 = this.U.a();
                    return bl2;
                }
                bl = entity instanceof WitherSkull;
            }
            callSite = callSite2;
        }
        if (callSite != false) return bl;
        try {
            if (!bl) return false;
            return this.V.a();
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

    // removed duplicate method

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
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        Object object;
        CallSite callSite;
        long l;
        long l10;
        block71: {
            block80: {
                Object object2;
                CallSite callSite2;
                CallSite callSite3;
                Object object3;
                long l11;
                long l12;
                double d;
                Player player;
                block70: {
                    block79: {
                        n3 n32;
                        block69: {
                            int n;
                            block78: {
                                CallSite callSite4;
                                block76: {
                                    block77: {
                                        Object object4;
                                        CallSite callSite5;
                                        long l13;
                                        block68: {
                                            block75: {
                                                n3 n33;
                                                block74: {
                                                    Object object5;
                                                    block73: {
                                                        long l14;
                                                        block67: {
                                                            Object object6;
                                                            block72: {
                                                                block66: {
                                                                    Object object7;
                                                                    l10 = (Long)objectArray[0];
                                                                    player = (Player)objectArray[1];
                                                                    d = (Double)objectArray[2];
                                                                    long l15 = l10 = bb ^ l10;
                                                                    l14 = l15 ^ 0x531CCDF6B164L;
                                                                    l13 = l15 ^ 0x7750602FBA46L;
                                                                    l = l15 ^ 0x80ECB57E096L;
                                                                    l12 = l15 ^ 0x50EAB886DF66L;
                                                                    long l16 = l15 ^ 0x454160A1B0FAL;
                                                                    l11 = l15 ^ 0xE1A690D5142L;
                                                                    object3 = this.Z.iterator();
                                                                    callSite3 = StringDecryptor.a("r", (long)-4754503868568772008L, (long)l10);
                                                                    block44: while (object3.hasNext()) {
                                                                        object7 = object3.next();
                                                                        do {
                                                                            pO pO2 = (pO)object7;
                                                                            Object[] objectArray2 = new Object[1];
                                                                            objectArray2[0] = l16;
                                                                            StringDecryptor.a("\u00fd", (Object)pO2, (Object)objectArray2, (long)-4735990829627246605L, (long)l10);
                                                                            if (callSite3 == false) continue block44;
                                                                            object7 = player.getMainHandItem();
                                                                        } while (l10 < 0L);
                                                                    }
                                                                    object6 = object3 = object7;
                                                                    if (callSite3 != false) break block72;
                                                                    if (object6 == null) break block66;
                                                                    if (l10 > 0L) {
                                                                        Object[] objectArray3 = new Object[2];
                                                                        objectArray3[1] = l14;
                                                                        objectArray3[0] = ((ItemStack)object3).getItem();
                                                                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-4871446347352119389L, (long)l10) == false) {
                                                                        }
                                                                    }
                                                                    break block67;
                                                                }
                                                                object6 = player.getOffhandItem();
                                                                break block72;
                                                                if (true) { // pseudo catch (MatchException matchException)
                                                                    throw matchException;
                                                                }
                                                            }
                                                            object3 = object6;
                                                        }
                                                        if (l10 >= 0L && object3 == null) {
                                                            return;
                                                        }
                                                        Object[] objectArray4 = new Object[2];
                                                        objectArray4[1] = l14;
                                                        objectArray4[0] = ((ItemStack)object3).getItem();
                                                        object5 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-4871446347352119389L, (long)l10);
                                                        if (callSite3 != false) break block73;
                                                        if (object5 == false) {
                                                            return;
                                                        }
                                                        n33 = this;
                                                        if (l10 <= 0L) break block74;
                                                        Object[] objectArray5 = new Object[5];
                                                        objectArray5[4] = d;
                                                        objectArray5[3] = 0.0;
                                                        objectArray5[2] = object3;
                                                        objectArray5[1] = l11;
                                                        objectArray5[0] = player;
                                                        object5 = n33.X.a(objectArray5);
                                                    }
                                                    if (object5 == false) {
                                                        return;
                                                    }
                                                    n33 = this;
                                                }
                                                Object[] objectArray6 = new Object[1];
                                                objectArray6[0] = l12;
                                                callSite5 = StringDecryptor.a("\u00fd", (Object)n33, (Object)objectArray6, (long)-4629062076591529533L, (long)l10);
                                                if (player != n3.l.player) break block75;
                                                object4 = StringDecryptor.a("\u00fd", (Object)nJ.x, (Object)new Object[0], (long)-4863060758951062241L, (long)l10);
                                                if (callSite3 == false) {
                                                }
                                                break block68;
                                                if (object4) break block75;
                                                object4 = 1;
                                                break block68;
                                                if (true) { // pseudo catch (MatchException matchException)
                                                    throw matchException;
                                                }
                                            }
                                            object4 = false;
                                        }
                                        Object[] objectArray7 = new Object[2];
                                        objectArray7[1] = object4;
                                        objectArray7[0] = l;
                                        StringDecryptor.a("\u00fd", (Object)callSite5, (Object)objectArray7, (long)-4875126018597202860L, (long)l10);
                                        n = ((ItemStack)object3).getItem() instanceof CrossbowItem;
                                        callSite4 = callSite3;
                                        if (l10 < 0L) break block76;
                                        if (callSite4 == false) {
                                            if (n == 0) return;
                                            Object[] objectArray8 = new Object[3];
                                            objectArray8[2] = l13;
                                            objectArray8[1] = Enchantments.MULTISHOT;
                                            objectArray8[0] = object3;
                                            n = tP.a(objectArray8);
                                            break block77;
                                            if (true) { // pseudo catch (MatchException matchException)
                                                throw matchException;
                                            }
                                        }
                                    }
                                    callSite4 = callSite3;
                                }
                                if (callSite4 == false) {
                                    if (n <= 0) return;
                                    n32 = this;
                                    if (l10 > 0L && callSite3 == false) {
                                    }
                                    break block69;
                                    Object[] objectArray9 = new Object[5];
                                    objectArray9[4] = d;
                                    objectArray9[3] = -W;
                                    objectArray9[2] = object3;
                                    objectArray9[1] = l11;
                                    objectArray9[0] = player;
                                    n = n32.X.a(objectArray9) ? 1 : 0;
                                    break block78;
                                    if (true) { // pseudo catch (MatchException matchException)
                                        throw matchException;
                                    }
                                }
                            }
                            if (n == 0) {
                                return;
                            }
                            n32 = this;
                        }
                        Object[] objectArray10 = new Object[1];
                        objectArray10[0] = l12;
                        callSite2 = StringDecryptor.a("\u00fd", (Object)n32, (Object)objectArray10, (long)-4629062076591529533L, (long)l10);
                        if (player != n3.l.player) break block79;
                        object2 = StringDecryptor.a("\u00fd", (Object)nJ.x, (Object)new Object[0], (long)-4863060758951062241L, (long)l10);
                        if (callSite3 == false) {
                        }
                        break block70;
                        if (object2) break block79;
                        object2 = 1;
                        break block70;
                        if (true) { // pseudo catch (MatchException matchException)
                            throw matchException;
                        }
                    }
                    object2 = false;
                }
                Object[] objectArray11 = new Object[2];
                objectArray11[1] = object2;
                objectArray11[0] = l;
                StringDecryptor.a("\u00fd", (Object)callSite2, (Object)objectArray11, (long)-4875126018597202860L, (long)l10);
                n3 n34 = this;
                if (l10 >= 0L && callSite3 == false) {
                    try {
                        Object[] objectArray12 = new Object[5];
                        objectArray12[4] = d;
                        objectArray12[3] = W;
                        objectArray12[2] = object3;
                        objectArray12[1] = l11;
                        objectArray12[0] = player;
                        if (!n34.X.a(objectArray12)) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    n34 = this;
                }
                Object[] objectArray13 = new Object[1];
                objectArray13[0] = l12;
                callSite = StringDecryptor.a("\u00fd", (Object)n34, (Object)objectArray13, (long)-4629062076591529533L, (long)l10);
                if (player != n3.l.player) break block80;
                object = StringDecryptor.a("\u00fd", (Object)nJ.x, (Object)new Object[0], (long)-4863060758951062241L, (long)l10);
                if (callSite3 == false) {
                }
                break block71;
                if (object) break block80;
                object = 1;
                break block71;
                if (true) { // pseudo catch (MatchException matchException)
                    throw matchException;
                }
            }
            object = false;
        }
        Object[] objectArray14 = new Object[2];
        objectArray14[1] = object;
        objectArray14[0] = l;
        StringDecryptor.a("\u00fd", (Object)callSite, (Object)objectArray14, (long)-4875126018597202860L, (long)l10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        boolean v15 = false;
        Object[] v16 = new Object[0];
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object[] v23 = new Object[0];
        Object[] v24 = new Object[0];
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        boolean v29 = false;
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object[] v31 = new Object[0];
        Object v32 = null;
        Object v33 = null;
        Object[] v34 = new Object[0];
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        boolean v39 = false;
        Object[] v4 = new Object[0];
        Object[] v40 = new Object[0];
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var11_7 = 0L;
        long var13_8 = 0L;
        long var15_9 = 0L;
        long var17_10 = 0L;
        long var19_11 = 0L;
        Object var21_13 = null;
        Object var22_12 = null;
        Object var23_14 = null;
        Object var23_15 = null;
        Object var24_16 = null;
        Object var2_2 = null;
        double var3_3 = 0.0;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block62: {
            block61: {
                var2_2 = (Player)var1_1[0];
                var3_3 = (Double)var1_1[1];
                var5_4 = (Long)var1_1[2];
                v0 = var5_4 = n3.bb ^ var5_4;
                var7_5 = v0 ^ 6714177979704L;
                var9_6 = v0 ^ 37760981831194L;
                var11_7 = v0 ^ 102294352876746L;
                var13_8 = v0 ^ 6516291791674L;
                var15_9 = v0 ^ 17896749565094L;
                var17_10 = v0 ^ 100183883539742L;
                var19_11 = v0 ^ 81114507669700L;
                var22_12 = this.Z.iterator();
                var21_13 = StringDecryptor.a("r", (long)-8575684644582489242L, (long)var5_4);
                while (var22_12.hasNext()) {
                    var23_14 = (pO)var22_12.next();
                    v1 = new Object[1];
                    v1[0] = var15_9;
                    StringDecryptor.a("\u00fd", (Object)var23_14, (Object)v1, (long)-8495420120342445137L, (long)var5_4);
                }
                var22_12 = var2_2.getMainHandItem();
                try {
                    if (var22_12 == null) break block61;
                }
                catch (MatchException v2) {
                    throw v2;
                }
                catch (MatchException v3) {
                    throw v3;
                }
                v4 = new Object[2];
                v4[1] = var7_5;
                v4[0] = var22_12.getItem();
                if (StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)-8630743666640235521L, (long)var5_4) != false) break block62;
            }
            var22_12 = var2_2.getOffhandItem();
        }
        if (var22_12 == null) {
            return;
        }
        v6 = new Object[2];
        v6[1] = var7_5;
        v6[0] = var22_12.getItem();
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)v6, (long)-8630743666640235521L, (long)var5_4) == false) {
            return;
        }
        var23_15 = Math.round(n3.l.player.getYRot() / 90.0f) * 90;
        var24_16 = Math.round(n3.l.player.getYRot() / 45.0f) * 45;
        try {
            if (Math.abs(var23_15 - var24_16) < 10.0f) return;
        }
        catch (MatchException v7) {
            throw v7;
        }
        catch (MatchException v8) {
            throw v8;
        }
        if (Math.abs(n3.l.player.getYRot() - var24_16) < 1.0f) {
            return;
        }
        v9 = new Object[6];
        v9[5] = var3_3;
        v9[4] = 0.0;
        v9[3] = var22_12;
        v9[2] = (double)var24_16;
        v9[1] = var19_11;
        v9[0] = var2_2;
        if (!this.X.b(v9)) {
            return;
        }
        v10 = new Object[1];
        v10[0] = var13_8;
        v11 = StringDecryptor.a("\u00fd", (Object)this, (Object)v10, (long)-8386246117083277921L, (long)var5_4);
        if (var2_2 != n3.l.player) { /* pseudo: GOTO lbl_1000 */ }
        try {
            v12 = StringDecryptor.a("\u00fd", (Object)nJ.x, (Object)new Object[0], (long)-8584242390970949309L, (long)var5_4);
        }
        catch (MatchException v13) {
            throw v13;
        }
        catch (MatchException v14) {
            throw v14;
        }
        if (v12 == false) {
            v15 = true;
        } else lbl_1000:
        // 2 sources

        {
            v15 = false;
        }
        v16 = new Object[2];
        v16[1] = v15;
        v16[0] = var11_7;
        StringDecryptor.a("\u00fd", (Object)v11, (Object)v16, (long)-8645706560251043832L, (long)var5_4);
        if (var22_12.getItem() instanceof CrossbowItem == false) return;
        v18 = new Object[3];
        v18[2] = var9_6;
        v18[1] = Enchantments.MULTISHOT;
        v18[0] = var22_12;
        if (tP.a(v18) <= 0) return;
        try {
            v19 = this;
        }
        catch (MatchException v20) {
            throw v20;
        }
        catch (MatchException v21) {
            throw v21;
        }
        catch (MatchException v22) {
            throw v22;
        }
        v23 = new Object[5];
        v23[4] = var3_3;
        v23[3] = -n3.W;
        v23[2] = var22_12;
        v23[1] = var17_10;
        v23[0] = var2_2;
        if (!v19.X.a(v23)) {
            return;
        }
        v24 = new Object[1];
        v24[0] = var13_8;
        v25 = StringDecryptor.a("\u00fd", (Object)this, (Object)v24, (long)-8386246117083277921L, (long)var5_4);
        if (var2_2 != n3.l.player) { /* pseudo: GOTO lbl_1000 */ }
        try {
            v26 = StringDecryptor.a("\u00fd", (Object)nJ.x, (Object)new Object[0], (long)-8584242390970949309L, (long)var5_4);
        }
        catch (MatchException v27) {
            throw v27;
        }
        catch (MatchException v28) {
            throw v28;
        }
        if (v26 == false) {
            v29 = true;
        } else lbl_1000:
        // 2 sources

        {
            v29 = false;
        }
        v30 = new Object[2];
        v30[1] = v29;
        v30[0] = var11_7;
        StringDecryptor.a("\u00fd", (Object)v25, (Object)v30, (long)-8645706560251043832L, (long)var5_4);
        try {
            v31 = new Object[5];
            v31[4] = var3_3;
            v31[3] = n3.W;
            v31[2] = var22_12;
            v31[1] = var17_10;
            v31[0] = var2_2;
            if (!this.X.a(v31)) {
                return;
            }
        }
        catch (MatchException v32) {
            throw v32;
        }
        catch (MatchException v33) {
            throw v33;
        }
        v34 = new Object[1];
        v34[0] = var13_8;
        v35 = StringDecryptor.a("\u00fd", (Object)this, (Object)v34, (long)-8386246117083277921L, (long)var5_4);
        if (var2_2 != n3.l.player) { /* pseudo: GOTO lbl_1000 */ }
        try {
            v36 = StringDecryptor.a("\u00fd", (Object)nJ.x, (Object)new Object[0], (long)-8584242390970949309L, (long)var5_4);
        }
        catch (MatchException v37) {
            throw v37;
        }
        catch (MatchException v38) {
            throw v38;
        }
        if (v36 == false) {
            v39 = true;
        } else lbl_1000:
        // 2 sources

        {
            v39 = false;
        }
        v40 = new Object[2];
        v40[1] = v39;
        v40[0] = var11_7;
        StringDecryptor.a("\u00fd", (Object)v35, (Object)v40, (long)-8645706560251043832L, (long)var5_4);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void e(Object[] objectArray) {
        n3 n32;
        long l;
        long l10;
        long l11;
        block10: {
            block11: {
                l11 = (Long)objectArray[0];
                Entity entity = (Entity)objectArray[1];
                double d = (Double)objectArray[2];
                long l12 = l11 = bb ^ l11;
                long l13 = l12 ^ 0x343542EF6467L;
                l10 = l12 ^ 0x681EDC27596CL;
                l = l12 ^ 0x30FAAFF6669CL;
                long l14 = l12 ^ 0x255177D10900L;
                Iterator iterator = this.Z.iterator();
                CallSite callSite = StringDecryptor.a("r", (long)576174862398938018L, (long)l11);
                block7: while (iterator.hasNext()) {
                    pO pO2 = (pO)iterator.next();
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l14;
                    StringDecryptor.a("\u00fd", (Object)pO2, (Object)objectArray2, (long)557322098255580681L, (long)l11);
                    do {
                        CallSite callSite2 = callSite;
                        if (l11 >= 0L) {
                            if (callSite2 != false) return;
                            callSite2 = callSite;
                        }
                        if (callSite2 == false) continue block7;
                    } while (l11 <= 0L);
                    break;
                }
                if (l11 < 0L) return;
                n32 = this;
                if (callSite != false) break block10;
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = d;
                objectArray3[1] = entity;
                objectArray3[0] = l13;
                if (n32.X.c(objectArray3)) break block11;
                return;
            }
            n32 = this;
        }
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = false;
        objectArray5[0] = l10;
        StringDecryptor.a("\u00fd", (Object)StringDecryptor.a("\u00fd", (Object)n32, (Object)objectArray4, (long)448148300046473273L, (long)l11), (Object)objectArray5, (long)406012978627833262L, (long)l11);
    }

    static {
        bb = 140245861322224L;
        fb = new HashMap(13);
        x = new n3();
        W = Math.toRadians(10.0);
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

