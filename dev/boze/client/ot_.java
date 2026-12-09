/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.j3;
import dev.boze.client.lK;
import dev.boze.client.od_;
import dev.boze.client.rP;
import java.lang.invoke.CallSite;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ot_
implements MinecraftAccess,
j3 {
    private final rP a;
    private final BooleanOption b;
    private final BooleanOption c;
    private final BooleanOption d;
    private final BooleanOption e;
    private final BooleanOption f;
    private final BooleanOption g;
    private final Option[] h;
    private final lK i;
    private static final long j = 1819483285307L;
    private static final Map n = new HashMap(13);

    public ot_(long l, lK lK2) {
        long l10 = (l = j ^ l) ^ 0xCEBFEE4BFECL;
        this.a = new rP("ListInfo", "Array list info settings\nShown in same order as settings\n");
        this.b = new BooleanOption("Target", true, l10, "Show target name", (Option)this.a);
        this.c = new BooleanOption("Damage", true, l10, "Show target damage", (Option)this.a);
        this.d = new BooleanOption("CPS", true, l10, "Show CPS", (Option)this.a);
        this.e = new BooleanOption("MainCycle", false, l10, "Show how many ms main cycle takes", (Option)this.a);
        this.f = new BooleanOption("AttackCycle", false, l10, "Show how many ms attack cycle takes", (Option)this.a);
        this.g = new BooleanOption("BasePlace", false, l10, "Show current base place mode", (Option)this.a);
        this.i = lK2;
        this.h = new Option[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g};
        this.a.d(new Object[]{lK2.I::a});
    }

    @Override
    public Option[] a(Object[] objectArray) {
        return this.h;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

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

