/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.IntOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.j3;
import dev.boze.client.rY;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.client.particle.FireworkParticles;
import net.minecraft.client.particle.Particle;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.item.FallingBlockEntity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pY
implements j3,
MinecraftAccess {
    public final BooleanOption a;
    private final BooleanOption b;
    private final BooleanOption c;
    private final BooleanOption d;
    private final BooleanOption e;
    public final BooleanOption f;
    public final IntOption g;
    public final rY h;
    private static final long i = 96400468001870L;
    private static final Map m = new HashMap(13);

    public pY() {
        long l;
        long l10 = l = i ^ 0x3B9E3DE0ABE5L;
        long l11 = l10 ^ 0x2D337F1757C8L;
        long l12 = l10 ^ 0x30C74C03AF6AL;
        int n = (int)(l12 >>> 32);
        int n10 = (int)(l12 << 32 >>> 48);
        int n11 = (int)(l12 << 48 >>> 48);
        this.a = new BooleanOption("Skylight", false, "Don't recalculate skylight");
        this.b = new BooleanOption("Gravity", false, "Don't render falling blocks");
        this.c = new BooleanOption("ArmorStands", false, "Don't render armor stands");
        this.d = new BooleanOption("Fireworks", false, "Don't render fireworks, might mess with elytra flying");
        this.e = new BooleanOption("CampFire", true, "Don't render campfires");
        this.f = new BooleanOption("CustomFps", false, "Force custom FPS limit\nAllows you to have FPS above 260, but not unlimited\n");
        this.g = new IntOption(n, (short)n10, "MaxFps", 260, (char)n11, 1, 1000, 1, "Max FPS limit", this.f);
        this.h = new rY("Performance", "Performance improving settings", new Option[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g}, l11);
    }

    @Override
    public Option[] a(Object[] objectArray) {
        return this.h.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        CallSite callSite;
        boolean bl;
        CallSite callSite2;
        block32: {
            block33: {
                Particle particle;
                block31: {
                    particle = (Particle)objectArray[0];
                    long l = (Long)objectArray[1];
                    l = i ^ l;
                    callSite2 = StringDecryptor.a("r", (long)-8528731776544476216L, (long)l);
                    bl = particle instanceof FireworkParticles.Starter;
                    if (callSite2 == false) {
                        block30: {
                            try {
                                if (bl) break block30;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            boolean bl2 = particle instanceof FireworkParticles.OverlayParticle;
                            if (!bl2) break block31;
                        }
                        bl = this.d.a();
                    }
                    callSite = callSite2;
                    if (l < 0L) break block32;
                    if (callSite == false) {
                        try {
                            if (bl) {
                                return true;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                    }
                    break block33;
                }
                bl = particle instanceof CampfireSmokeParticle;
            }
            callSite = callSite2;
        }
        if (callSite != false) return bl;
        try {
            if (!bl) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        bl = this.e.a();
        if (callSite2 != false) return bl;
        if (!bl) return false;
        return true;
    }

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

