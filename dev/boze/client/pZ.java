/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.IntOption;
import dev.boze.client.Option;
import dev.boze.client.dq_;
import dev.boze.client.j3;
import dev.boze.client.rY;
import java.util.HashMap;
import java.util.Map;

public class pZ
implements j3 {
    public final BooleanOption a;
    public final BooleanOption b;
    public final BooleanOption c;
    public final BooleanOption d;
    public final BooleanOption e;
    public final BooleanOption f;
    public final IntOption g;
    public final BooleanOption h;
    public final BooleanOption i;
    public final BooleanOption j;
    public final BooleanOption k;
    public final BooleanOption l;
    public final BooleanOption m;
    public final rY n;
    private static final long o = 49422518501055L;
    private static final Map r = new HashMap(13);

    public pZ() {
        long l = o ^ 0x153C617A84A9L;
        long l10 = l ^ 0x78CECB830275L;
        this.a = new BooleanOption("Fog", true, "Don't render fog");
        this.b = new BooleanOption("Weather", true, "Don't render weather");
        this.c = new BooleanOption("WorldBorder", false, "Don't render world border");
        this.d = new BooleanOption("Signs", false, "Don't render signs");
        this.e = new BooleanOption("AllBlockEntities", false, "Don't render all block entities");
        this.f = new BooleanOption("CustomBlockEntities", false, "Don't render custom block entities\nUse '.set norender blockentities add <block entity>' to add block entities to the list\nUse '.set norender blockentities del <block entity>' to remove block entities from the list\nUse '.set norender blockentities list' to list all block entities in the list", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = o ^ 0x3FA14D3FDB9AL;
                    int n = dq_.b();
                    try {
                        bl = this.e.a();
                        if (n == 0) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.g = new IntOption("BlockEntityRange", 250, 0, 500, 5, "Maximum distance to hide block entities", () -> {
            boolean bl;
            long l = o ^ 0x4FFF01430D5AL;
            int n = dq_.c();
            try {
                bl = this.e.a();
                if (n != 0) return bl;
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
                if (bl) return true;
                if (this.f.a() == false) return false;
            }
            return true;
        });
        this.h = new BooleanOption("Inverse", false, "Only render block entities within range instead of hiding them within range", () -> {
            boolean bl;
            long l = o ^ 0x7BF4F701C9D3L;
            int n = dq_.b();
            try {
                bl = this.e.a();
                if (n == 0) return bl;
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
                if (bl) return true;
                if (this.f.a() == false) return false;
            }
            return true;
        });
        this.i = new BooleanOption("ItemFrames", false, "Don't render item frames");
        this.j = new BooleanOption("EnchantGlint", false, "Don't render enchant glint");
        this.k = new BooleanOption("Blindness", true, "Don't render blindness overlay");
        this.l = new BooleanOption("Darkness", true, "Don't render darkness");
        this.m = new BooleanOption("Underwater", false, "See underwater as if you were in air\nRemoves water fog, tint, overlay and FOV change\nWater surfaces are only drawn from their air side");
        this.n = new rY("World", "World rendering settings", new Option[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m}, l10);
    }

    @Override
    public Option[] a(Object[] objectArray) {
        return this.n.a(new Object[0]);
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

