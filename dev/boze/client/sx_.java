/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.gc_;
import dev.boze.client.sP;
import dev.boze.client.t1;
import dev.boze.client.t9;
import dev.boze.client.tb_;
import dev.boze.client.wc_;
import java.lang.invoke.CallSite;
import java.util.function.Consumer;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class sx_
implements MinecraftAccess {
    private final Consumer a;
    private Vec3 b = Vec3.ZERO;
    private Vec3 c = null;
    private Vec3 d = null;
    private int e = -1;
    private int f = Integer.MIN_VALUE;
    private Vec3 g = Vec3.ZERO;
    private static final long h = 65976500362113L;

    public sx_(Consumer consumer, long l) {
        this.a = consumer;
    }

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.b = Vec3.ZERO;
        this.c = null;
        this.d = null;
        this.e = -1;
        this.f = Integer.MIN_VALUE;
        this.g = Vec3.ZERO;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        sx_ sx_2;
        Vec3 vec3;
        block32: {
            Vec3 vec32;
            Vec3 vec33;
            block33: {
                block31: {
                    block30: {
                        long l = (Long)objectArray[0];
                        int n = (Integer)objectArray[1];
                        long l10 = (l << 32 | (long)n << 32 >>> 32) ^ h;
                        vec33 = sx_.l.player.position();
                        CallSite callSite = StringDecryptor.a("r", (long)7258314582820862557L, (long)l10);
                        try {
                            if (this.f != sx_.l.player.tickCount - 1) break block30;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        this.b = this.g;
                        this.d = this.g;
                        this.c = vec33;
                        sx_.l.player.setDeltaMovement(this.g);
                        return;
                    }
                    try {
                        if (this.c != null) break block31;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    vec32 = null;
                    break block33;
                }
                vec32 = vec33.subtract(this.c);
            }
            vec3 = vec32;
            this.c = vec33;
            try {
                if (this.d == null) break block32;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Vec3 vec34 = vec3;
            if (vec34 == null || vec3.distanceTo(this.d) < 1.0) {
                this.b = this.d;
                return;
            }
        }
        if (vec3 == null) return;
        try {
            sx_2 = this;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (sx_2.d != null) {
            this.a.accept(String.format("DESYNC (wind-up reset): delta=%.2f b/t asked=%.2f b/t dist=%.2f", vec3.length(), this.d.length(), vec3.distanceTo(this.d)));
        }
        this.b = vec3;
        this.d = null;
    }

    // removed duplicate method

    public void c(Object[] objectArray) {
        Vec3 vec3 = (Vec3)objectArray[0];
        this.b = vec3;
    }

    // removed duplicate method

    /*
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

    // removed duplicate method

    public void d(Object[] objectArray) {
        gc_ gc_2 = (gc_)objectArray[0];
        Vec3 vec3 = (Vec3)objectArray[1];
        sx_.l.player.setDeltaMovement(vec3);
        gc_2.f = true;
        gc_2.e = vec3;
        this.d = vec3;
    }

    // removed duplicate method

    // removed duplicate method

    public void e(Object[] objectArray) {
        gc_ gc_2 = (gc_)objectArray[0];
        this.f = sx_.l.player.tickCount;
        this.g = this.b;
        sx_.l.player.setDeltaMovement(this.b);
        gc_2.f = true;
        gc_2.e = Vec3.ZERO;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private static String a(byte[] byArray) {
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

