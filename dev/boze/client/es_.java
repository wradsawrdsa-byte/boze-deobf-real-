/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.Boze;
import dev.boze.client.Module;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fL;
import dev.boze.client.gT;
import dev.boze.client.wp;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.Gui;

public class es_
extends ek_ {
    private Module f;
    private static final long g = 4642431322639L;
    private static final Map k = new HashMap(13);

    public es_() {
        super("bind", "Bind", "Binds modules", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fL.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/es_.c>";
        literalArgumentBuilder.then(es_.a(objectArray2).executes(commandContext -> {
            long l = g ^ 0x3E8677C1AD08L;
            try {
                Object[] objectArray = new Object[2];
                objectArray[1] = "module";
                objectArray[0] = commandContext;
                this.f = fL.a(objectArray);
                if (this.f != null) {
                    Boze.d.subscribe(this);
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return 1;
        }));
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gT gT2) {
        block6: {
            Gui gui;
            long l;
            block5: {
                long l10 = g ^ 0x372D590EF5F4L;
                l = l10 ^ 0x2A73F3358EBEL;
                int n = eU.a();
                try {
                    gui = es_.l.gui;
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
                    if (gui.screen() != null) break block6;
                }
                gui = es_.l.gui;
            }
            gui.setScreen(new wp(this.f, l));
            Boze.d.unsubscribe(this);
        }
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

