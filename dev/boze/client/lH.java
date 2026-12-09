/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.gc_;
import dev.boze.client.t6;
import dev.boze.client.uX;
import dev.boze.client.v__;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.boss.enderdragon.EnderDragonPart;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.AttackRange;
import net.minecraft.world.item.component.KineticWeapon;
import net.minecraft.world.item.component.PiercingWeapon;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lH
extends Module {
    public static final lH x;
    public static boolean y;
    private final DoubleOption z;
    private final IntOption A;
    private final BooleanOption B;
    private final DoubleOption C;
    private final DoubleOption D;
    private final DoubleOption E;
    private final uX F;
    private Entity G;
    private float[] H;
    private Vec3 I;
    private boolean J;
    private boolean K;
    private static final long L;
    private static final Map O;

    private lH() {
        long l = L ^ 0x7CC0FF85DFA4L;
        long l10 = l ^ 0x38FE85BC7792L;
        super("SpearLunge", "Automatically lunges at enemies with a spear", ModuleCategory.Combat, l10);
        this.z = new DoubleOption("Range", 12.0, 0.0, 64.0, 1.0, "How far in blocks a target can be selected from");
        this.A = new IntOption("FOV", 180, 1, 180, 1, "Only target entities within this FOV of your camera");
        this.B = new BooleanOption("AutoCharge", true, "Hold use to charge the spear automatically when a target is present");
        this.C = new DoubleOption("Strength", 4.0, 0.0, 10.0, 0.1, "Lunge speed toward the target, in blocks per tick");
        this.D = new DoubleOption("MinDistance", 2.0, 0.0, 10.0, 0.1, "Only start a lunge when the horizontal gap to the target hitbox is at least this\nOnce a lunge starts it ignores this and goes all the way to the target\n");
        this.E = new DoubleOption("ReadyDelay", 100.0, 0.0, 100.0, 1.0, "Wait this % of the spear's charge time before lunging");
        this.F = new uX();
        this.J = false;
        this.K = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = L ^ l;
            if (!y) return;
            if (lH.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/lH.a>" + lH.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/lH.a>" + string);
    }

    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-498228464040923949L, (long)l);
    }

    @Override
    public void l() {
        long l = L ^ 0x47780DF2687AL;
        long l10 = l ^ 0x4FD6BD91B4ADL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        this.d(objectArray);
        this.b(new Object[0]);
    }

    private void b(Object[] objectArray) {
        this.G = null;
        this.H = null;
        this.I = null;
        this.J = false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    @EventHandler
    public void a(PrePlayerTickEvent prePlayerTickEvent) {
        LocalPlayer localPlayer;
        boolean bl;
        Entity entity;
        long l;
        long l10 = l = L ^ 0x240AE80C404BL;
        long l11 = l10 ^ 0x11A6FB5061C3L;
        long l12 = l10 ^ 0x67C76D1FCBBL;
        int[] nArray = v__.b();
        try {
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        try {
            entity = this.G;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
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
                        try {
                            throw new RuntimeException(matchException5);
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
                }
            }
        }
        try {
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
                    try {
                        throw new RuntimeException(matchException9);
                    }
                    catch (MatchException matchException10) {
                        throw new RuntimeException(matchException10);
                    }
                }
            }
        }
        if (entity == null) {
            return;
        }
        try {
            bl = this.J;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException11) {
                try {
                    throw new RuntimeException(matchException11);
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
        }
        if (!bl) {
            return;
        }
        Vec3 vec3 = lH.l.player.getEyePosition();
        Vec3 vec32 = this.b(new Object[]{this.G});
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = l11;
            objectArray[1] = vec32;
            objectArray[0] = vec3;
            this.H = t6.b(objectArray);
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
                    try {
                        throw new RuntimeException(matchException15);
                    }
                    catch (MatchException matchException16) {
                        throw new RuntimeException(matchException16);
                    }
                }
            }
        }
        try {
            localPlayer = lH.l.player;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException17) {
                throw new RuntimeException(matchException17);
            }
        }
        AttackRange attackRange = localPlayer.getAttackRangeWith(lH.l.player.getUseItem());
        double d = attackRange.effectiveMinRange(lH.l.player);
        double d9 = attackRange.effectiveMaxRange(lH.l.player);
        double d10 = Math.min(d + 0.3, d9 - 0.25);
        double d11 = vec3.y - vec32.y;
        double d12 = Math.sqrt(Math.max(0.04, d10 * d10 - d11 * d11));
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        double d13 = Math.max(0.0, this.b(objectArray) - d12);
        double d14 = Math.min(this.C.a(new Object[0]), d13);
        try {
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException18) {
                throw new RuntimeException(matchException18);
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(gc_ gc_2) {
        gc_ gc_3;
        long l = L ^ 0x3D526AD6F1C5L;
        int[] nArray = v__.b();
        try {
            if (this.I == null) return;
            gc_3 = gc_2;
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
        try {
            if (gc_3.d != MoverType.SELF) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Vec3 vec3 = this.I;
        this.I = null;
        gc_2.e = new Vec3(vec3.x, gc_2.e.y, vec3.z);
        gc_2.f = true;
        lH.l.player.setDeltaMovement(vec3.x, lH.l.player.getDeltaMovement().y, vec3.z);
    }

    @EventHandler(priority=20)
    private void a(RotationEvent rotationEvent) {
        long l = L ^ 0x40864E56BDL;
        long l10 = l ^ 0x1CA5CF6BBEF1L;
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = true;
            objectArray[1] = l10;
            objectArray[0] = RotationMode.NCP;
            if (rotationEvent.b(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (this.H == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        rotationEvent.e = this.H[0];
        rotationEvent.f = this.H[1];
        rotationEvent.b(new Object[]{true});
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        long l;
        long l10;
        block15: {
            block14: {
                l10 = (Long)objectArray[0];
                l = (l10 = L ^ l10) ^ 0x1715FF747760L;
                CallSite callSite = StringDecryptor.a("r", (long)-4097803857466888847L, (long)l10);
                try {
                    if (this.B.a().booleanValue()) break block14;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-4113679442419510562L, (long)l10);
                return;
            }
            boolean bl = lH.l.player.getMainHandItem().has(DataComponents.KINETIC_WEAPON);
            try {
                if (this.G == null) break block15;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!bl) break block15;
            lH.l.options.keyUse.setDown(true);
            this.K = true;
            return;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-4113679442419510562L, (long)l10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void d(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            l = L ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-2757458654570220565L, (long)l);
            lH lH2 = this;
            if (callSite == null) {
                try {
                    if (!lH2.K) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                lH.l.options.keyUse.setDown(false);
                lH2 = this;
            }
            lH2.K = false;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    static {
        L = 57145219508730L;
        O = new HashMap(13);
        x = new lH();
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

