/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.u5;
import java.util.HashMap;
import java.util.Map;

public class eD
extends ek_ {
    private static final long f = 43517817802303L;
    private static final Map i = new HashMap(13);

    public eD() {
        super("deathcoords", "DeathCoords", "Print last death coordinates and dimension", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l;
            block5: {
                int n;
                long l10;
                long l11 = l10 = f ^ 0x2FF564E7626FL;
                long l12 = l11 ^ 0x6F2C086B38AEL;
                l = l11 ^ 0x6C2FEB84EF74L;
                long l13 = l11 ^ 0x3C302A903829L;
                int n10 = eU.a();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l13;
                    n = u5.a.a(objectArray);
                    if (n10 == 0) return n;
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
                    if (n != 0) break block5;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l12;
                objectArray[1] = new Object[0];
                objectArray[0] = "No death recorded";
                this.f(objectArray);
                return 1;
            }
            String string = u5.a.e.replace("_", " ");
            Integer n = u5.a.d;
            Integer n11 = u5.a.c;
            Integer n12 = u5.a.b;
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "Last death: X" + n12 + " Y" + n11 + " Z" + n + " in " + string;
            this.d(objectArray);
            return 1;
        });
        literalArgumentBuilder.then(eD.a(new Object[]{"<UNRESOLVED_ZKM_STRING:dev/boze/client/eD.c>"}).executes(commandContext -> {
            long l = f ^ 0x2D622BC43575L;
            long l10 = l ^ 0x6EB8A4A7B86EL;
            u5.a.a(new Object[0]);
            Object[] objectArray = new Object[3];
            objectArray[2] = l10;
            objectArray[1] = new Object[0];
            objectArray[0] = "Death coords cleared";
            this.d(objectArray);
            return 1;
        }));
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

