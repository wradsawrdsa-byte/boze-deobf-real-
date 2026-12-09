/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.bn_;
import dev.boze.client.fV;
import dev.boze.client.fY;
import dev.boze.client.gF;
import dev.boze.client.lc_;
import dev.boze.client.nL;
import dev.boze.client.r1;
import dev.boze.client.rE;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.phys.HitResult;

public class l2
extends Module {
    public static final l2 x;
    private final DoubleOption y;
    private final rE z;
    private final ModeOption A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final BooleanOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private static final long G;
    private static final Map J;

    private l2() {
        long l = G ^ 0x460DB65DB8B1L;
        long l10 = l ^ 0x54F418F2BBF3L;
        super("JumpReset", "Jumps when hit to minimize velocity", ModuleCategory.Legit, l10);
        this.y = new DoubleOption("Chance", 1.0, 0.01, 1.0, 0.01, "Chance to jump");
        this.z = new rE("Delay", new int[]{1, 4}, 0, 10, 1, "Tick delay for jump");
        this.A = new ModeOption("Entities", bn_.On, "Jump reset from player/mob attacks");
        this.B = new BooleanOption("Explosions", false, "Jump reset from explosions (crystals, TNT, beds, anchors)");
        this.C = new BooleanOption("Projectiles", false, "Jump reset from projectiles (arrows, tridents)");
        this.D = new BooleanOption("OnlyOnce", false, "Disable after jumping once");
        this.E = new BooleanOption("DisableOnDeath", false, "Disable on death");
        this.F = new BooleanOption("DisableOnTP", false, "Disable when you teleport/chorus");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        HitResult hitResult;
        block48: {
            bn_ bn_2;
            Enum enum_;
            long l;
            block47: {
                DamageSource damageSource;
                block49: {
                    boolean bl;
                    DamageSource damageSource2;
                    block45: {
                        block46: {
                            boolean bl2;
                            block44: {
                                l = (Long)objectArray[0];
                                damageSource2 = (DamageSource)objectArray[1];
                                l = G ^ l;
                                CallSite callSite = StringDecryptor.a("r", (long)2535663182869156128L, (long)l);
                                DamageSource damageSource3 = damageSource2;
                                if (callSite != false) {
                                    try {
                                        if (damageSource3 == null) {
                                            return false;
                                        }
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    damageSource3 = damageSource2;
                                }
                                bl2 = damageSource3.is(DamageTypeTags.IS_EXPLOSION);
                                if (callSite == false) return bl2;
                                try {
                                    if (bl2) break block44;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                bl = damageSource2.is(DamageTypes.BAD_RESPAWN_POINT);
                                if (l <= 0L) break block45;
                                if (!bl) break block46;
                            }
                            bl2 = this.B.a();
                            return bl2;
                        }
                        damageSource = damageSource2;
                        if (l < 0L) break block49;
                        bl = damageSource.is(DamageTypeTags.IS_PROJECTILE);
                    }
                    if (l < 0L) return bl;
                    if (bl) {
                        bl = this.C.a();
                        return bl;
                    }
                    damageSource = damageSource2;
                }
                if (damageSource.getEntity() == null) return false;
                try {
                    enum_ = this.A.a();
                    bn_2 = bn_.Off;
                    if (l <= 0L) break block47;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (enum_ == bn_2) {
                    return false;
                }
                enum_ = this.A.a();
                bn_2 = bn_.OnlyFacing;
            }
            if (enum_ != bn_2) return true;
            try {
                hitResult = l2.l.hitResult;
                if (l <= 0L) break block48;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (hitResult == null) return false;
            hitResult = l2.l.hitResult;
        }
        if (hitResult.getType() == HitResult.Type.ENTITY) return true;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gF gF2) {
        int n;
        block39: {
            boolean bl;
            int n10;
            long l;
            block38: {
                int n11;
                int n12;
                long l10;
                block37: {
                    block36: {
                        block35: {
                            long l11;
                            long l12 = l11 = G ^ 0x1F8AD21094F8L;
                            l = l12 ^ 0x63B163FB5713L;
                            l10 = l12 ^ 0x67B1A496B282L;
                            n10 = nL.m();
                            try {
                                n12 = l2.l.player.onGround();
                                if (n10 == 0) break block35;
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
                                if (n12 == 0) return;
                            }
                            n12 = gF2.f;
                        }
                        try {
                            if (n10 == 0) break block36;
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
                            if (n12 != 0) return;
                        }
                        n12 = l2.l.player.hurtTime;
                    }
                    try {
                        n11 = 11;
                        if (n10 == 0) break block37;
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
                        if (n12 >= n11) return;
                        n12 = l2.l.player.hurtTime;
                    }
                    n11 = this.z.f(new Object[0]);
                }
                try {
                    if (n12 <= n11) return;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l2.l.player.getLastDamageSource();
                    objectArray[0] = l10;
                    n = this.a(objectArray);
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                try {
                    if (n10 == 0) break block38;
                    if (n == 0) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                double d = Math.random() - this.y.a(new Object[0]);
                n = d == 0.0 ? 0 : (d < 0.0 ? -1 : 1);
            }
            try {
                if (n10 == 0) return;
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
                        try {
                            throw new RuntimeException(matchException7);
                        }
                        catch (MatchException matchException8) {
                            throw new RuntimeException(matchException8);
                        }
                    }
                }
            }
            {
                if (n > 0) break block39;
                gF2.f = true;
                bl = this.D.a();
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                this.m(objectArray);
            }
        }
        n = this.z.g(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fY fY2) {
        block10: {
            boolean bl;
            long l;
            block9: {
                long l10 = G ^ 0x50E3E16249AL;
                l = l10 ^ 0x79358FFDE771L;
                int n = nL.m();
                try {
                    bl = fY2.d instanceof DeathScreen;
                    if (n == 0) break block9;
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
                    if (!bl) break block10;
                    bl = this.E.a();
                }
            }
            if (bl) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                this.m(objectArray);
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        int n;
        long l;
        block25: {
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
            int n10;
            block24: {
                block23: {
                    Packet packet;
                    long l10;
                    block22: {
                        long l11;
                        long l12 = l11 = G ^ 0x28172A1935FAL;
                        l = l12 ^ 0x542C9BF2F611L;
                        l10 = l12 ^ 0x1164D6833B6CL;
                        Packet packet2 = fV2.c;
                        n10 = nL.m();
                        try {
                            packet = packet2;
                            if (n10 == 0) break block22;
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
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    try {
                        n = this.F.a().booleanValue();
                        if (n10 == 0) break block23;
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
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    n = r1.a(objectArray) ? 1 : 0;
                }
                try {
                    if (n10 == 0) break block24;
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
                    if (n == 0) return;
                }
                n = clientboundPlayerPositionPacket.relatives().contains((Object)Relative.X) ? 1 : 0;
            }
            try {
                if (n10 == 0) break block25;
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
                if (n == 0) return;
            }
            double d = l2.l.player.position().distanceTo(clientboundPlayerPositionPacket.change().position()) - lc_.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        try {
            if (n <= 0) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            this.m(objectArray);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    static {
        G = 111321191596686L;
        J = new HashMap(13);
        x = new l2();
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

