/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.ElytraFly;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.ct_;
import dev.boze.client.fV;
import dev.boze.client.r1;
import java.lang.invoke.CallSite;
import java.util.Objects;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.util.Mth;

public class ElytraFlyHandler {
    private final Timer a;
    public boolean b;
    public final ElytraFly c;
    private static final long d = 31566016204535L;

    public ElytraFlyHandler(ElytraFly elytraFly) {
        ElytraFly elytraFly2 = elytraFly;
        Objects.requireNonNull(elytraFly2);
        this.c = elytraFly2;
        this.a = new Timer();
        this.b = false;
    }

    public void a(Object[] objectArray) {
        block7: {
            boolean bl;
            block5: {
                long l;
                block6: {
                    l = (Long)objectArray[0];
                    long l10 = (l = d ^ l) ^ 0x496B699EE4EBL;
                    CallSite callSite = StringDecryptor.a("r", (long)3359005096763343213L, (long)l);
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    bl = r1.a(objectArray2);
                    if (callSite == null) break block5;
                    if (bl) break block6;
                    return;
                }
                if (l < 0L) break block7;
                bl = this.b;
            }
            if (bl) {
                return;
            }
            Boze.d.subscribe(this.c.I);
            this.b = true;
        }
    }

    public void b(Object[] objectArray) {
        Boze.d.unsubscribe(this.c.I);
        this.b = false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        block7: {
            long l = (Long)objectArray[0];
            long l10 = (l = d ^ l) ^ 0x57B14FB367DAL;
            CallSite callSite = StringDecryptor.a("r", (long)4022215917599610913L, (long)l);
            double d = Math.pow(MinecraftAccess.l.player.getDeltaMovement().x(), 2.0) + Math.pow(MinecraftAccess.l.player.getDeltaMovement().z(), 2.0) - Math.pow(this.c.D.a(new Object[0]), 2.0);
            double d9 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
            if (callSite != null) {
                try {
                    if (d9 > 0) break block7;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = 1000.0;
                objectArray2[0] = l10;
                d9 = (double)this.a.a(objectArray2);
            }
            if (d9 != false) {
                float f = (float)Math.toRadians(MinecraftAccess.l.player.getYRot());
                MinecraftAccess.l.player.push((double)Mth.sin(f) * -(this.c.C.a(new Object[0]) * 0.02), 0.0, (double)Mth.cos(f) * (this.c.C.a(new Object[0]) * 0.02));
                return;
            }
        }
    }

    @EventHandler(priority=50)
    public void a(fV fV2) {
        block5: {
            long l = d ^ 0x369D28FD3F87L;
            long l10 = l ^ 0x7665A15D3D68L;
            String string = ct_.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (r1.a(objectArray)) break block5;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return;
        }
        try {
            if (fV2.c instanceof ClientboundPlayerPositionPacket) {
                this.a.a(new Object[0]);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }
}

