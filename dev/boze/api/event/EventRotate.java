/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.event;

import dev.boze.api.event.CancellableEvent;
import dev.boze.api.utility.MathHelper;
import dev.boze.api.utility.interaction.InteractionMode;
import dev.boze.client.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class EventRotate
extends CancellableEvent {
    private static final EventRotate INSTANCE;
    public float yaw;
    public float pitch;
    public boolean clientRotating;
    private InteractionMode mode;
    private static final long a;

    public static EventRotate get(InteractionMode interactionMode, float f, float f5, boolean bl) {
        EventRotate.INSTANCE.mode = interactionMode;
        EventRotate.INSTANCE.yaw = f;
        EventRotate.INSTANCE.pitch = f5;
        EventRotate.INSTANCE.clientRotating = bl;
        INSTANCE.setCancelled(false);
        return INSTANCE;
    }

    public InteractionMode getMode() {
        return this.mode;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean isFree() {
        boolean bl;
        Module[] moduleArray;
        block7: {
            long l = a ^ 0x3F4A7B38B494L;
            moduleArray = CancellableEvent.b();
            try {
                bl = this.isCancelled();
                if (moduleArray == null) break block7;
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
                if (bl) return false;
            }
            bl = this.clientRotating;
        }
        try {
            if (moduleArray == null) return bl;
            if (bl) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    public void rotate(Vec3 vec3, Vec3 vec32) {
        float[] fArray = MathHelper.calculateRotation(vec3, vec32);
        this.yaw = fArray[0];
        this.pitch = fArray[1];
    }

    public void rotate(Vec3 vec3) {
        Minecraft minecraft = Minecraft.getInstance();
        Vec3 vec32 = minecraft.player.getEyePosition();
        this.rotate(vec32, vec3);
    }

    static {
        a = 51272101940592L;
        INSTANCE = new EventRotate();
    }
}

