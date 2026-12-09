/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.ct_;
import dev.boze.client.cu_;
import dev.boze.client.gc_;
import dev.boze.client.nz_;
import dev.boze.client.uZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.SectionPos;
import net.minecraft.world.phys.Vec3;

public class m7
extends Module {
    public static final m7 x;
    private final ModeOption y;
    private final IntOption z;
    private static final long A;
    private static final Map D;

    private m7() {
        long l = A ^ 0x551FE6BDA8A8L;
        long l10 = l ^ 0x95509424FE9L;
        super("AvoidUnloaded", "Prevents you from moving into unloaded chunks\nElytraFly's own AvoidUnloaded will over-ride this\n", ModuleCategory.Movement, l10);
        this.y = new ModeOption("Mode", cu_.Velocity, "How to avoid unloaded chunks\n - Velocity: Zero out horizontal movement\n - Timer: Slow down game tick speed\n");
        this.z = new IntOption("TicksAhead", 5, 1, 20, 1, "How many ticks ahead to check for unloaded chunks");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        Object object;
        block15: {
            long l = (Long)objectArray[0];
            l = A ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-6449789875006551667L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)nz_.x, (Object)new Object[0], (long)-6445536094566969583L, (long)l);
            if (callSite != null) {
                try {
                    if (object == false) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = nz_.x.z.a();
            }
            CallSite callSite2 = callSite;
            if (l > 0L) {
                if (callSite2 != null) {
                    try {
                        if (object == false) break block15;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    object = m7.l.player.isFallFlying();
                }
                callSite2 = callSite;
            }
            if (callSite2 == null) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    private boolean b(Object[] objectArray) {
        boolean bl;
        block2: {
            block3: {
                long l = (Long)objectArray[0];
                double d = (Double)objectArray[1];
                double d9 = (Double)objectArray[2];
                l = A ^ l;
                int n = SectionPos.posToSectionCoord(m7.l.player.getX() + d * (double)this.z.a(new Object[0]).intValue());
                int n10 = SectionPos.posToSectionCoord(m7.l.player.getZ() + d9 * (double)this.z.a(new Object[0]).intValue());
                CallSite callSite = StringDecryptor.a("r", (long)-5364359083132790147L, (long)l);
                bl = m7.l.level.getChunkSource().hasChunk(n, n10);
                if (callSite == null) break block2;
                if (bl) break block3;
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gc_ gc_2) {
        m7 m72;
        long l;
        long l10;
        block22: {
            m7 m73;
            boolean bl;
            long l11;
            long l12 = l11 = A ^ 0xFC4EEEE329EL;
            long l13 = l12 ^ 0x4FE981D6CC17L;
            l10 = l12 ^ 0x7861D28A817DL;
            l = l12 ^ 0x3BDADC65E079L;
            long l14 = l12 ^ 0x31F3C8E2928DL;
            String string = ct_.b();
            Object[] objectArray = new Object[2];
            objectArray[1] = this;
            objectArray[0] = l13;
            uZ.b(objectArray);
            String string2 = string;
            try {
                bl = gc_2.f;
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
                if (bl) return;
                m73 = this;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l14;
            boolean bl2 = m73.a(objectArray2);
            if (bl2) {
                return;
            }
            try {
                try {
                    if (this.y.a() != cu_.Velocity) break block22;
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
                    try {
                        throw new RuntimeException(matchException4);
                    }
                    catch (MatchException matchException5) {
                        throw new RuntimeException(matchException5);
                    }
                }
            }
            {
                Object[] objectArray3 = new Object[3];
                objectArray3[2] = gc_2.e.z;
                objectArray3[1] = gc_2.e.x;
                objectArray3[0] = l10;
                if (!this.b(objectArray3)) return;
            }
            gc_2.e = new Vec3(0.0, gc_2.e.y, 0.0);
            gc_2.f = true;
            m7.l.player.setDeltaMovement(0.0, m7.l.player.getDeltaMovement().y, 0.0);
            return;
        }
        try {
            try {
                Object[] objectArray = new Object[3];
                objectArray[2] = m7.l.player.getDeltaMovement().z;
                objectArray[1] = m7.l.player.getDeltaMovement().x;
                objectArray[0] = l10;
                if (!this.b(objectArray)) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            m72 = this;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = l;
        objectArray[2] = (double)0.1f;
        objectArray[1] = 49;
        objectArray[0] = m72;
        uZ.a(objectArray);
    }

    @Override
    public void l() {
        long l = A ^ 0x5F0C9834270DL;
        long l10 = l ^ 0x1F21F70CD984L;
        Object[] objectArray = new Object[2];
        objectArray[1] = this;
        objectArray[0] = l10;
        uZ.b(objectArray);
    }

    static {
        A = 47887765743245L;
        D = new HashMap(13);
        x = new m7();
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

