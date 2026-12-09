/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.api.utility.interaction;

import dev.boze.api.utility.interaction.InteractionMode;
import dev.boze.client.Module;

public class Interaction {
    private final Runnable action;
    private final boolean rotate;
    private final float yaw;
    private final float pitch;
    private static final long a = 84128923902535L;

    public Interaction(Runnable runnable) {
        this.action = runnable;
        this.rotate = false;
        this.yaw = 0.0f;
        this.pitch = 0.0f;
    }

    public Interaction(Runnable runnable, float f, float f5) {
        long l = a ^ 0x4DA2CC2BB437L;
        this.action = runnable;
        this.rotate = true;
        this.yaw = f;
        int n = InteractionMode.c();
        try {
            this.pitch = f5;
            if (!Module.u()) {
                InteractionMode.b((int)(++n));
            }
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
    public Interaction(Runnable runnable, boolean bl, float f, float f5) {
        block5: {
            boolean bl2;
            block7: {
                block6: {
                    long l = a ^ 0x482FF4D8D28CL;
                    int n = InteractionMode.c();
                    this.action = runnable;
                    this.rotate = bl;
                    int n10 = n;
                    try {
                        this.yaw = f;
                        this.pitch = f5;
                        if (n10 != 0) break block5;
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
                        if (!Module.t()) break block6;
                    }
                    bl2 = false;
                    break block7;
                }
                bl2 = true;
            }
            Module.r((boolean)bl2);
        }
    }

    public boolean shouldRotate() {
        return this.rotate;
    }

    public float getYaw() {
        return this.yaw;
    }

    public float getPitch() {
        return this.pitch;
    }

    public void run() {
        this.action.run();
    }
}

