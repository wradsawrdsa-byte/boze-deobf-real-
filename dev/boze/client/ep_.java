/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.Boze;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fY;
import dev.boze.client.gr_;
import dev.boze.client.lK;
import dev.boze.client.oz_;
import dev.boze.client.r1;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;

public class ep_
extends ek_ {
    public static final ep_ f;
    private static final long g;
    private static final Map k;

    private ep_() {
        super("autocrystal", "AutoCrystal", "AutoCrystal command", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.then(ep_.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/ep_.c>"}).executes(this::lambda$build$0));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=100)
    public void a(fY fY2) {
        block6: {
            boolean bl;
            block5: {
                long l = g ^ 0x233046AAD949L;
                long l10 = l ^ 0x277F31F56CD9L;
                int n = eU.a();
                try {
                    bl = fY2.d instanceof DeathScreen;
                    if (n == 0) break block5;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        throw new RuntimeException(matchException2);
                    }
                }
                {
                    if (!bl) break block6;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l10;
                objectArray[1] = new Object[0];
                objectArray[0] = "Suicide successful";
                this.d(objectArray);
                bl = false;
            }
            oz_.a = bl;
            Boze.d.unsubscribe(f);
        }
    }

    @EventHandler
    public void a(gr_ gr_2) {
        long l = g ^ 0x21F9032EBE02L;
        long l10 = l ^ 0x1DB5B38E04AEL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!r1.a(objectArray)) {
                Boze.d.unsubscribe(f);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block10: {
            v0 = var2_2 = ep_.g ^ 39398595132106L;
            var4_3 = v0 ^ 40242366388352L;
            var6_4 = v0 ^ 43543521120090L;
            var8_5 = eU.e();
            try {
                v1 = oz_.a;
            }
            catch (MatchException v2) {
                try {
                    throw new RuntimeException(v2);
                }
                catch (MatchException v3) {
                    throw new RuntimeException(v3);
                }
            }
            {
                if (!v1) break block10;
            }
            v4 = new Object[3];
            v4[2] = var4_3;
            v4[1] = new Object[0];
            v4[0] = "Already killing yourself";
            this.f(v4);
            return 1;
        }
        try {
            if (lK.x.m(new Object[0])) {
            }
            // pseudo: GOTO lbl47
        }
        catch (MatchException v5) {
            throw new RuntimeException(v5);
        }
        try {
            oz_.a = true;
            v6 = new Object[3];
            v6[2] = var6_4;
            v6[1] = new Object[0];
            v6[0] = "Killing yourself...";
            this.d(v6);
            Boze.d.subscribe(ep_.f);
            return 1;
lbl47:
            // 1 sources

            v7 = new Object[3];
            v7[2] = var4_3;
            v7[1] = new Object[0];
            v7[0] = "AutoCrystal not enabled";
            this.f(v7);
            return 1;
        }
        catch (MatchException v8) {
            throw new RuntimeException(v8);
        }
    }

    static {
        g = 105560367068852L;
        k = new HashMap(13);
        f = new ep_();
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

