/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kd_;
import dev.boze.client.mixin.InputAccessor;
import dev.boze.client.mixininterfaces.IClientPlayerEntity;
import dev.boze.client.mixininterfaces.IParticleManager;
import dev.boze.client.mixininterfaces.ISoundSystem;
import dev.boze.client.s9;
import dev.boze.client.wq;
import dev.boze.client.ws;
import dev.boze.client.wt;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.SharedConstants;
import net.minecraft.client.ClientRecipeBook;
import net.minecraft.client.multiplayer.chat.ChatAbilities;
import net.minecraft.client.player.ClientInput;
import net.minecraft.stats.StatsCounter;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class t4
implements MinecraftAccess {
    private static final List a;
    private static final long b;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static Pair a(Object[] objectArray) {
        ArrayList<Vec3> arrayList;
        wt wt2;
        boolean bl;
        ISoundSystem iSoundSystem;
        block23: {
            Vec3 vec3;
            Vec3 vec32;
            Player player;
            int n;
            block22: {
                n = (Integer)objectArray[0];
                player = (Player)objectArray[1];
                long l = (Long)objectArray[2];
                long l10 = l = b ^ l;
                long l11 = l10 ^ 0x3B0F4D64EDE0L;
                long l12 = l10 ^ 0x741DDE5E7F3EL;
                long l13 = l10 ^ 0x68C03F016F12L;
                vec32 = new Vec3(player.getDeltaMovement().x, player.getDeltaMovement().y, player.getDeltaMovement().z);
                CallSite callSite = StringDecryptor.a("r", (long)-7013122381112326722L, (long)l);
                vec3 = t4.l.player != null ? new Vec3(t4.l.player.getDeltaMovement().x, t4.l.player.getDeltaMovement().y, t4.l.player.getDeltaMovement().z) : Vec3.ZERO;
                boolean bl2 = SharedConstants.IS_RUNNING_IN_IDE;
                SharedConstants.IS_RUNNING_IN_IDE = true;
                iSoundSystem = (ISoundSystem)((Object)t4.l.getSoundManager().soundEngine);
                bl = iSoundSystem.isPaused();
                iSoundSystem.setPaused(true);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                wt2 = new wt(t4.l, t4.l.level, wq.a(objectArray2), new StatsCounter(), new ClientRecipeBook(), new Input(false, false, false, false, false, false, false), false, ChatAbilities.NO_RESTRICTIONS);
                SharedConstants.IS_RUNNING_IN_IDE = bl2;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l13;
                wt2.setId(s9.a(objectArray3));
                Object[] objectArray4 = new Object[2];
                objectArray4[1] = player;
                objectArray4[0] = l12;
                ClientInput clientInput = t4.a(objectArray4);
                wt2.input = new ws();
                ((InputAccessor)((Object)wt2.input)).setMoveVector(clientInput.getMoveVector());
                wt2.input.keyPresses = new Input(clientInput.keyPresses.forward(), clientInput.keyPresses.backward(), clientInput.keyPresses.left(), clientInput.keyPresses.right(), clientInput.keyPresses.jump(), clientInput.keyPresses.shift(), clientInput.keyPresses.sprint());
                wt2.resetPos();
                wt2.copyPosition(player);
                wt2.restoreFrom(player);
                try {
                    if (wt2 != t4.l.player) break block22;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (kd_.x.O == null) break block22;
                wt2.setYRot(kd_.x.O.a(new Object[0]));
                wt2.setXRot(kd_.x.O.b(new Object[0]));
            }
            wt2.setOnGround(player.onGround());
            wt2.setDeltaMovement(player.getDeltaMovement());
            wt2.setPose(player.getPose());
            wt2.noJumpDelay = player.noJumpDelay;
            wt2.wasEyeInWater = player.wasEyeInWater;
            wt2.wasTouchingWater = player.wasTouchingWater;
            wt2.setSwimming(player.isSwimming());
            wt2.autoJumpEnabled = player == t4.l.player ? t4.l.player.autoJumpEnabled : false;
            arrayList = new ArrayList<Vec3>();
            boolean bl3 = ((IParticleManager)((Object)t4.l.particleEngine)).isPaused();
            ((IParticleManager)((Object)t4.l.particleEngine)).setPaused(true);
            for (int i = 0; i < n; ++wt2.tickCount, ++i) {
                wt2.setOldPosAndRot();
                ((IClientPlayerEntity)((Object)wt2)).boze_tick();
                arrayList.add(wt2.position());
            }
            ((IParticleManager)((Object)t4.l.particleEngine)).setPaused(bl3);
            player.setDeltaMovement(vec32);
            if (t4.l.player != null) {
                try {
                    if (player != t4.l.player) break block23;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                t4.l.player.setDeltaMovement(vec3);
            }
        }
        iSoundSystem.setPaused(bl);
        return Pair.of(wt2, arrayList);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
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

    private static ClientInput b(Object[] objectArray) {
        Input input;
        long l = (Long)objectArray[0];
        float f = ((Float)objectArray[1]).floatValue();
        float f5 = ((Float)objectArray[2]).floatValue();
        l = b ^ l;
        ClientInput clientInput = new ClientInput();
        ClientInput clientInput2 = clientInput;
        Input input2 = input;
        Input input3 = input;
        boolean bl = f > 0.0f;
        input2(bl, f < 0.0f, f5 > 0.0f, f5 < 0.0f, false, false, false);
        clientInput2.keyPresses = input3;
        ((InputAccessor)((Object)clientInput)).setMoveVector(new Vec2(f5, f));
        return clientInput;
    }

    private static ClientInput c(Object[] objectArray) {
        ClientInput clientInput = (ClientInput)objectArray[0];
        boolean bl = (Boolean)objectArray[1];
        boolean bl2 = (Boolean)objectArray[2];
        ClientInput clientInput2 = new ClientInput();
        clientInput2.keyPresses = new Input(clientInput.keyPresses.forward(), clientInput.keyPresses.backward(), clientInput.keyPresses.left(), clientInput.keyPresses.right(), bl, bl2, false);
        ((InputAccessor)((Object)clientInput2)).setMoveVector(clientInput.getMoveVector());
        return clientInput2;
    }

    static {
        b = 43105864041479L;
        long l = b ^ 0x7903745E7E5DL;
        long l10 = l ^ 0x4DC78EF7A1FFL;
        a = new ArrayList();
        for (int i = -1; i <= 1; ++i) {
            for (int j = -1; j <= 1; ++j) {
                Object[] objectArray = new Object[3];
                objectArray[2] = Float.valueOf(j);
                objectArray[1] = Float.valueOf(i);
                objectArray[0] = l10;
                a.add(t4.b(objectArray));
            }
            continue;
        }
    }
}

