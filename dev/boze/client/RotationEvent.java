/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Event;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.lg_;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.t6;
import java.lang.invoke.CallSite;
import java.util.Random;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class RotationEvent
extends Event
implements MinecraftAccess {
    private static final RotationEvent c;
    private RotationMode d = null;
    public float e;
    public float f;
    public boolean g;
    private static final Random h;
    private static final long j;

    public static RotationEvent a(Object[] objectArray) {
        RotationMode rotationMode = (RotationMode)((Object)objectArray[0]);
        float f = ((Float)objectArray[1]).floatValue();
        float f5 = ((Float)objectArray[2]).floatValue();
        RotationEvent.c.d = rotationMode;
        RotationEvent.c.e = f;
        RotationEvent.c.f = f5;
        RotationEvent.c.g = false;
        c.b(new Object[]{false});
        return c;
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        RotationMode rotationMode = (RotationMode)((Object)objectArray[0]);
        long l = (Long)objectArray[1];
        boolean bl = (Boolean)objectArray[2];
        l = j ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)3423143102506671796L, (long)l);
        if (rotationMode != this.d) {
            return true;
        }
        boolean bl2 = bl;
        if (callSite != null) return bl2;
        try {
            if (!bl2) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl3 = this.a(new Object[0]);
        if (!bl3) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        float[] fArray;
        block10: {
            long l;
            Vec3 vec3;
            block8: {
                float[] fArray2;
                CallSite callSite;
                block9: {
                    block7: {
                        long l10 = (Long)objectArray[0];
                        vec3 = (Vec3)objectArray[1];
                        long l11 = l10 = j ^ l10;
                        long l12 = l11 ^ 0x60EFAAFEDAAFL;
                        l = l11 ^ 0x38396682E0AL;
                        long l13 = l11 ^ 0x4028B375C377L;
                        callSite = StringDecryptor.a("r", (long)-8170263727708061784L, (long)l10);
                        if (this.d != RotationMode.Grim) break block8;
                        try {
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l12;
                            if (StringDecryptor.a("\u00fd", (Object)lg_.x, (Object)objectArray2, (long)-8214217574732758294L, (long)l10) == false) break block7;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray3 = new Object[3];
                        objectArray3[2] = l13;
                        objectArray3[1] = vec3;
                        objectArray3[0] = new Vec3(((ClientPlayerEntityAccessor)((Object)RotationEvent.l.player)).getLastXClient(), ((ClientPlayerEntityAccessor)((Object)RotationEvent.l.player)).getLastYClient() + (double)RotationEvent.l.player.getEyeHeight(RotationEvent.l.player.getPose()), ((ClientPlayerEntityAccessor)((Object)RotationEvent.l.player)).getLastZClient());
                        fArray2 = t6.b(objectArray3);
                        break block9;
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = l;
                    objectArray4[0] = vec3;
                    fArray2 = t6.a(objectArray4);
                }
                fArray = fArray2;
                fArray = new float[]{fArray[0] + h.nextFloat(-0.01f, 0.01f), fArray[1] + h.nextFloat(-0.01f, 0.01f)};
                if (callSite == null) break block10;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l;
            objectArray5[0] = vec3;
            fArray = t6.a(objectArray5);
        }
        this.b(new Object[]{true});
        this.e = fArray[0];
        this.f = fArray[1];
    }

    static {
        j = 140254262766511L;
        long l = j ^ 0x3D89C7F66F1FL;
        c = new RotationEvent();
        RotationEvent.b(null);
        h = new Random();
    }
}

