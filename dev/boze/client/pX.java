/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.j3;
import dev.boze.client.rY;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.particle.ElderGuardianParticle;
import net.minecraft.client.particle.ExplodeParticle;
import net.minecraft.client.particle.HugeExplosionParticle;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.SmokeParticle;
import net.minecraft.client.particle.SpellParticle;
import net.minecraft.client.particle.TotemParticle;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pX
implements j3 {
    private final DoubleOption a;
    private final BooleanOption b;
    private final BooleanOption c;
    private final BooleanOption d;
    public final BooleanOption e;
    private final rY f;
    private static final long g = 13396143208931L;
    private static final Map j = new HashMap(13);

    public pX() {
        long l = g ^ 0x5B11C3E020F4L;
        long l10 = l ^ 0x163F72EA6174L;
        this.a = new DoubleOption("PopParticles", 0.5, 0.0, 1.0, 0.01, "Reduce pop particles");
        this.b = new BooleanOption("Potions", true, "Don't potion/status effect particles");
        this.c = new BooleanOption("Explosions", true, "Don't render explosions");
        this.d = new BooleanOption("ElderGuardian", false, "Don't render elder guardian particles");
        this.e = new BooleanOption("Custom", false, "Don't render custom particles\nUse '.set norender particles add <particle>' to add particles to the list\nUse '.set norender particles del <particle>' to remove particles from the list\nUse '.set norender particles list' to list all particles in the list");
        this.f = new rY("Particles", "Particles rendering settings", new Option[]{this.a, this.b, this.c, this.d, this.e}, l10);
    }

    @Override
    public Option[] a(Object[] objectArray) {
        return this.f.a(new Object[0]);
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

