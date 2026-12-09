/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.c__;
import dev.boze.client.dr_;
import dev.boze.client.gm_;
import dev.boze.client.j3;
import dev.boze.client.rP;
import dev.boze.client.rY;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffects;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pV
implements j3 {
    public final ModeOption a;
    public static final WeakHashMap b;
    public final BooleanOption c;
    public final BooleanOption d;
    public final BooleanOption e;
    public final BooleanOption f;
    public final BooleanOption g;
    public final BooleanOption h;
    public final BooleanOption i;
    public final BooleanOption j;
    public final BooleanOption k;
    public final BooleanOption l;
    private final rP m;
    public final BooleanOption n;
    public final BooleanOption o;
    public final BooleanOption p;
    public final BooleanOption q;
    private final BooleanOption r;
    private final BooleanOption s;
    private final BooleanOption t;
    private final BooleanOption u;
    public final BooleanOption v;
    private final BooleanOption w;
    private final rY x;
    private static final long y;
    private static final Map B;

    public pV() {
        long l;
        long l10 = l = y ^ 0x2A74F53E1CCFL;
        long l11 = l10 ^ 0x5C58583E7B19L;
        long l12 = l10 ^ 0x28DB91E759A6L;
        this.a = new ModeOption("Indicators", dr_.Off, "Don't render message indicators");
        this.c = new BooleanOption("Scoreboard", false, "Don't render scoreboard");
        this.d = new BooleanOption("PotionIcons", false, "Don't render potion icons");
        this.e = new BooleanOption("BossBar", false, "Don't render boss bars");
        this.f = new BooleanOption("BossStack", true, "Stack boss bars of the same type");
        this.g = new BooleanOption("BossHideName", true, "Hide boss names on stacked bars");
        this.h = new BooleanOption("HotbarNames", false, "Don't render selected item name above hotbar");
        this.i = new BooleanOption("Hearts", false, "Don't render hearts");
        this.j = new BooleanOption("WitherHearts", false, "Render normal hearts instead of withered ones\nMakes health easier to see when withered\n");
        this.k = new BooleanOption("Hunger", false, "Don't render hunger bar");
        this.l = new BooleanOption("AirBubbles", false, "Don't render air bubbles");
        this.m = new rP("Overlays", "Options for not rendering overlays");
        this.n = new BooleanOption("Portal", true, l12, "Don't render portal overlay", (Option)this.m);
        this.o = new BooleanOption("Spyglass", true, l12, "Don't render spyglass overlay", (Option)this.m);
        this.p = new BooleanOption("PowderedSnow", true, l12, "Don't render powdered snow overlay", (Option)this.m);
        this.q = new BooleanOption("GUIBackground", false, l12, "Don't render GUI background", (Option)this.m);
        this.r = new BooleanOption("Fire", true, l12, "Don't render fire overlay", (Option)this.m);
        this.s = new BooleanOption("Liquid", true, l12, "Don't render liquid overlay", (Option)this.m);
        this.t = new BooleanOption("Pumpkin", true, l12, "Don't render pumpkin overlay", (Option)this.m);
        this.u = new BooleanOption("Blindness", true, l12, "Don't render blindness overlay", (Option)this.m);
        this.v = new BooleanOption("Nausea", true, l12, "Don't render nausea wobble overlay", (Option)this.m);
        this.w = new BooleanOption("Walls", true, l12, "Don't render wall (in block) overlay", (Option)this.m);
        this.x = new rY("HUD", "HUD rendering settings", new Option[]{this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w}, l11);
    }

    @Override
    public Option[] a(Object[] objectArray) {
        return this.x.a(new Object[0]);
    }

    /*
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
    // removed duplicate method

    static {
        y = 60666753933237L;
        B = new HashMap(13);
        b = new WeakHashMap();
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

