/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.b8;
import dev.boze.client.gH;
import dev.boze.client.t3;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.inventory.HorseInventoryScreen;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.camel.Camel;
import net.minecraft.world.entity.animal.equine.AbstractHorse;
import net.minecraft.world.entity.animal.equine.Donkey;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.equine.Mule;
import net.minecraft.world.entity.animal.equine.SkeletonHorse;
import net.minecraft.world.entity.animal.equine.ZombieHorse;
import net.minecraft.world.entity.animal.happyghast.HappyGhast;
import net.minecraft.world.entity.animal.nautilus.AbstractNautilus;
import net.minecraft.world.entity.animal.pig.Pig;
import net.minecraft.world.entity.monster.Strider;
import net.minecraft.world.entity.vehicle.boat.AbstractChestBoat;
import net.minecraft.world.entity.vehicle.boat.Boat;
import net.minecraft.world.entity.vehicle.minecart.Minecart;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mm_
extends Module {
    public static final mm_ x;
    private final ModeOption y;
    private final BooleanOption z;
    private final FloatOption A;
    private final FloatOption B;
    private final BooleanOption C;
    private final BooleanOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private final BooleanOption K;
    private final BooleanOption L;
    private final BooleanOption M;
    private final BooleanOption N;
    private final BooleanOption O;
    private final BooleanOption P;
    private Timer Q;
    private Entity R;
    private static final long S;
    private static final Map V;

    public mm_() {
        long l = S ^ 0x59AA1C10AE1EL;
        long l10 = l ^ 0x112AE469E74L;
        super("AutoMount", "Automatically mounts entities", ModuleCategory.Misc, l10);
        this.y = new ModeOption("Mode", RotationMode.Grim, "The anti-cheat mode to use\n - Grim: For 2b2t, grim cc, etc.\n - NCP: For cc, 6b6t, etc.");
        this.z = new BooleanOption("Rotate", true, "Rotate towards the entity before mounting");
        this.A = new FloatOption("Range", 4.0f, 1.0f, 6.0f, 0.1f, "Entity range", () -> {
            boolean bl;
            long l = S ^ 0x72EB816A00CDL;
            try {
                bl = this.y.a() == RotationMode.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.B = new FloatOption("Delay", 1.0f, 0.0f, 10.0f, 0.1f, "Mount delay");
        this.C = new BooleanOption("Boats", false, "Mount boats");
        this.D = new BooleanOption("ChestBoats", false, "Mount chest boats");
        this.E = new BooleanOption("Minecarts", false, "Mount minecarts");
        this.F = new BooleanOption("Horses", false, "Mount tamed horses");
        this.G = new BooleanOption("SkeletonHorses", false, "Mount tamed skeleton horses");
        this.H = new BooleanOption("ZombieHorses", false, "Mount tamed zombie horses");
        this.I = new BooleanOption("Donkeys", true, "Mount tamed donkeys");
        this.J = new BooleanOption("Mules", false, "Mount tamed mules");
        this.K = new BooleanOption("Camels", false, "Mount tamed camels");
        this.L = new BooleanOption("Pigs", false, "Mount saddled cops");
        this.M = new BooleanOption("Striders", false, "Mount saddled striders");
        this.N = new BooleanOption("HappyGhasts", false, "Mount harnessed happy ghasts");
        this.O = new BooleanOption("Nautiluses", false, "Mount tamed nautiluses");
        this.P = new BooleanOption("Llamas", false, "Mount llamas");
        this.Q = new Timer();
    }

    @Override
    @EventHandler
    public void l() {
        this.R = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PostPlayerTickEvent var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        var2_2 = mm_.S ^ 123551783002703L;
        var4_3 = b8.b();
        try {
            if (mm_.l.player == null) {
                return;
            }
        }
        catch (MatchException v0) {
            throw new RuntimeException(v0);
        }
        try {
            try {
                if (mm_.l.player.isHandsBusy()) { /* pseudo: GOTO lbl23 */ }
            }
            catch (MatchException v1) {
                throw new RuntimeException(v1);
            }
        }
        catch (MatchException v2) {
            try {
                throw new RuntimeException(v2);
            }
            catch (MatchException v3) {
                throw new RuntimeException(v3);
            }
        }
        {
            if (mm_.l.player.getVehicle() != null) { /* pseudo: GOTO lbl23 */ }
        }
        try {
            if (mm_.l.gui.screen() instanceof HorseInventoryScreen == false) return;
lbl23:
            // 3 sources

            this.Q.a(new Object[0]);
            return;
        }
        catch (MatchException v4) {
            throw new RuntimeException(v4);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        mm_ mm_2;
        boolean bl;
        long l;
        long l10;
        long l11;
        block34: {
            block33: {
                boolean bl2;
                boolean bl3;
                long l12;
                long l13 = l12 = S ^ 0x384D76113198L;
                long l14 = l13 ^ 0x382EF75B4188L;
                l11 = l13 ^ 0xC39286445B1L;
                l10 = l13 ^ 0x8E20563965BL;
                l = l13 ^ 0x2EC063D5E094L;
                String string = b8.b();
                try {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = (boolean)this.z.a();
                    objectArray[1] = l14;
                    objectArray[0] = (RotationMode)this.y.a();
                    if (rotationEvent.b(objectArray)) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    bl3 = mm_.l.player.isHandsBusy();
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (bl3) break block33;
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
                    if (mm_.l.player.getVehicle() != null) break block33;
                }
                try {
                    bl2 = mm_.l.gui.screen() instanceof HorseInventoryScreen;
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
                    if (!bl2) break block34;
                }
            }
            this.Q.a(new Object[0]);
            return;
        }
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = (double)(this.B.a(new Object[0]).floatValue() * 1000.0f);
            objectArray[0] = l10;
            bl = this.Q.a(objectArray);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (!bl) {
            return;
        }
        this.Q.a(new Object[0]);
        ArrayList<Entity> arrayList = new ArrayList<Entity>();
        for (Entity entity2 : mm_.l.level.entitiesForRendering()) {
            boolean bl4;
            try {
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = entity2;
                    objectArray[0] = l11;
                    bl4 = this.a(objectArray);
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
                if (!bl4) continue;
            }
            arrayList.add(entity2);
        }
        try {
            this.R = arrayList.stream().min(Comparator.comparing(entity -> Float.valueOf(mm_.l.player.distanceTo((Entity)entity)))).orElse(null);
            mm_2 = this;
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
            if (mm_2.R == null) return;
        }
        try {
            if (this.z.a() == false) return;
            Object[] objectArray = new Object[2];
            objectArray[1] = this.a(new Object[]{this.R});
            objectArray[0] = l;
            rotationEvent.c(objectArray);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH gH2) {
        block10: {
            mm_ mm_2;
            a__ a__2;
            gH gH3;
            long l = S ^ 0x2F7E4DEB4AAL;
            long l10 = l ^ 0x484D07911A24L;
            String string = b8.b();
            try {
                gH3 = gH2;
                a__2 = this.y.a() == RotationMode.NCP ? a__.Sequential : a__.Vanilla;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = (boolean)this.z.a();
                objectArray[1] = a__2;
                objectArray[0] = l10;
                if (gH3.b(objectArray)) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                mm_2 = this;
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
                if (mm_2.R == null) break block10;
            }
            mm_.l.player.connection.send(new ServerboundInteractPacket(this.R.getId(), InteractionHand.MAIN_HAND, Vec3.ZERO, false));
            gH2.a(new Object[0]);
            this.R = null;
        }
    }

    private Vec3 a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        return entity.position().add(0.0, Mth.clamp((double)entity.getBbHeight() * 0.5, 0.2, 1.6), 0.0);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        S = 52226281042342L;
        V = new HashMap(13);
        x = new mm_();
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

