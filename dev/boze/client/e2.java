/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.tF;
import dev.boze.client.tH;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.client.multiplayer.PlayerInfo;

public class e2
extends ek_ {
    private static final long f = 115955585403679L;
    private static final Map i = new HashMap(13);

    public e2() {
        super("online", "Online", "Shows online Boze players", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l;
            block9: {
                boolean bl;
                long l10;
                long l11 = l10 = f ^ 0x78394699F8AAL;
                long l12 = l11 ^ 0x74950AF8F043L;
                l = l11 ^ 0x750182927091L;
                int n = eU.a();
                try {
                    bl = tF.a();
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
                    if (bl) break block9;
                }
                Object[] objectArray = new Object[3];
                objectArray[2] = l12;
                objectArray[1] = new Object[0];
                objectArray[0] = "IRC not enabled, unable to show online players";
                this.e(objectArray);
                return 1;
            }
            int n = 0;
            Iterator<PlayerInfo> iterator = l.getConnection().getOnlinePlayers().iterator();
            while (true) {
                if (!iterator.hasNext()) {
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "Boze users in render distance: " + n;
                    this.d(objectArray);
                    return 1;
                }
                PlayerInfo playerInfo = iterator.next();
                try {
                    if (!tH.a.a(new Object[]{playerInfo.getProfile().id().toString()})) continue;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                ++n;
            }
        });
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

