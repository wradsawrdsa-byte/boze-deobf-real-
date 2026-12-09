/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a__;
import dev.boze.client.gH;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import java.lang.invoke.CallSite;
import net.minecraft.client.Minecraft;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class RotationManager
implements MinecraftAccess {
    public static final RotationManager a;
    private boolean b;
    private float c;
    private float d;
    private static final long f;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block8: {
            long l = (Long)objectArray[0];
            l = f ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)2279953039980870893L, (long)l);
            Minecraft minecraft = RotationManager.l;
            if (callSite != null) {
                try {
                    if (minecraft.player == null) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                minecraft = RotationManager.l;
            }
            if (minecraft.gameMode != null) {
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = Float.valueOf(RotationManager.d(new Object[0]));
                objectArray2[1] = Float.valueOf(RotationManager.c(new Object[0]));
                objectArray2[0] = RotationMode.Grim;
                RotationEvent rotationEvent = RotationEvent.a(objectArray2);
                Boze.d.post(rotationEvent);
                this.b = rotationEvent.a(new Object[0]);
                this.c = rotationEvent.e;
                this.d = rotationEvent.f;
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block8: {
            long l = (Long)objectArray[0];
            long l10 = l = f ^ l;
            long l11 = l10 ^ 0x5D113EDB6B95L;
            long l12 = l10 ^ 0x4AF59DAE44DCL;
            CallSite callSite = StringDecryptor.a("r", (long)-912149661175033826L, (long)l);
            Minecraft minecraft = RotationManager.l;
            if (callSite != null) {
                try {
                    if (minecraft.player == null) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                minecraft = RotationManager.l;
            }
            if (minecraft.gameMode != null) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l11;
                Object[] objectArray4 = new Object[5];
                objectArray4[4] = a.a(new Object[0]);
                objectArray4[3] = RotationManager.a(objectArray3);
                objectArray4[2] = Float.valueOf(this.b(objectArray2));
                objectArray4[1] = Float.valueOf(RotationManager.c(new Object[0]));
                objectArray4[0] = a__.Vanilla;
                gH gH2 = gH.a(objectArray4);
                Boze.d.post(gH2);
                return;
            }
        }
    }

    // removed duplicate method

    /*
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public static float c(Object[] objectArray) {
        return ((ClientPlayerEntityAccessor)((Object)RotationManager.l.player)).getLastYawClient();
    }

    public static float d(Object[] objectArray) {
        return ((ClientPlayerEntityAccessor)((Object)RotationManager.l.player)).getLastPitchClient();
    }

    static {
        f = 68419720597165L;
        long l = f ^ 0x2FC7E048635AL;
        a = new RotationManager();
        RotationManager.b((Module[])new Module[1]);
    }
}

