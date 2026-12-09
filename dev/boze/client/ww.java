/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.authlib.GameProfile;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.s9;
import java.lang.invoke.CallSite;
import java.util.UUID;
import net.minecraft.client.player.RemotePlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;

public class ww
extends RemotePlayer
implements MinecraftAccess {
    public boolean a;
    private static final long k = 10769613212647L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public ww(int n, Player player, int n10, String string, float f, char c, boolean bl) {
        block10: {
            block9: {
                block8: {
                    long l = ((long)n << 32 | (long)n10 << 48 >>> 32 | (long)c << 48 >>> 48) ^ k;
                    long l10 = l ^ 0x29A41D04BCA1L;
                    CallSite callSite = StringDecryptor.a("r", (long)5654671382883227522L, (long)l);
                    super(ww.l.level, new GameProfile(UUID.randomUUID(), string));
                    CallSite callSite2 = callSite;
                    this.a = false;
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    this.setId(s9.a(objectArray));
                    super.copyPosition(player);
                    this.yRotO = this.getYRot();
                    this.xRotO = this.getXRot();
                    this.yHeadRotO = this.yHeadRot = player.yHeadRot;
                    this.yBodyRotO = this.yBodyRot = player.yBodyRot;
                    this.getAttributes().assignAllValues(player.getAttributes());
                    this.setPose(player.getPose());
                    this.swimAmount = player.swimAmount;
                    this.swimAmountO = player.swimAmountO;
                    if (callSite2 == false) break block9;
                    try {
                        if (!(f <= 20.0f)) break block8;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    this.setHealth(f);
                    break block10;
                }
                this.setHealth(f);
            }
            this.setAbsorptionAmount(f - 20.0f);
        }
        if (!bl) return;
        this.getInventory().replaceWith(player.getInventory());
    }

    public void a(Object[] objectArray) {
        Player player = (Player)objectArray[0];
        super.copyPosition(player);
        this.yRotO = this.getYRot();
        this.xRotO = this.getXRot();
        this.yHeadRotO = this.yHeadRot = player.yHeadRot;
        this.yBodyRotO = this.yBodyRot = player.yBodyRot;
    }

    public void b(Object[] objectArray) {
        Player player = (Player)objectArray[0];
        this.setYRot(player.getYRot());
        this.setXRot(player.getXRot());
        this.yRotO = player.yRotO;
        this.xRotO = player.xRotO;
        this.yHeadRot = player.yHeadRot;
        this.yHeadRotO = player.yHeadRotO;
        this.yBodyRot = player.yBodyRot;
        this.yBodyRotO = player.yBodyRotO;
    }

    public void c(Object[] objectArray) {
        this.unsetRemoved();
        ww.l.level.addEntity(this);
    }

    public void d() {
        ww.l.level.removeEntity(this.getId(), Entity.RemovalReason.DISCARDED);
        this.setRemoved(Entity.RemovalReason.DISCARDED);
    }

    static {
        long l = k ^ 0x499AE8450B07L;
        if (StringDecryptor.a("r", (long)4945868170826702168L, (long)l) == false) {
            StringDecryptor.a("r", (boolean)true, (long)5077456955584265141L, (long)l);
        }
    }
}

