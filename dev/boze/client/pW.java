/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fZ;
import dev.boze.client.j3;
import dev.boze.client.rY;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pW
implements j3 {
    public final BooleanOption a;
    public final BooleanOption b;
    private final BooleanOption c;
    public final BooleanOption d;
    private final BooleanOption e;
    public final BooleanOption f;
    public final BooleanOption g;
    public final BooleanOption h;
    private final rY i;
    private static final String[] j;
    private static final long k;
    private static final Map n;

    public pW() {
        long l = k ^ 0x32C561052AACL;
        long l10 = l ^ 0xD0DD50879A0L;
        this.a = new BooleanOption("HurtBobbing", true, "Don't render hurt bobbing");
        this.b = new BooleanOption("InsecureChat", true, "Hide insecure chat warning");
        this.c = new BooleanOption("AttackSounds", false, "Don't play attack sounds");
        this.d = new BooleanOption("ExplodeSounds", false, "Don't play explosion sounds");
        this.e = new BooleanOption("PopSounds", false, "Don't play pop sounds");
        this.f = new BooleanOption("PopEffect", false, "Don't show pop effect");
        this.g = new BooleanOption("Maps", false, "Don't render maps");
        this.h = new BooleanOption("Narrator", false, "Disable narrator");
        this.i = new rY("Misc", "Miscellaneous rendering settings", new Option[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h}, l10);
    }

    @Override
    public Option[] a(Object[] objectArray) {
        return this.i.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        k = 139401977686895L;
        n = new HashMap(13);
        j = new String[]{"entity.player.attack.crit", "entity.player.attack.knockback", "entity.player.attack.nodamage", "entity.player.attack.strong", "entity.player.attack.sweep", "entity.player.attack.weak"};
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

