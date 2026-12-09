/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fN;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.world.entity.player.Player;

public class eV
extends ek_ {
    private static final long f = 118100224755720L;
    private static final Map i = new HashMap(13);

    public eV() {
        super("locateplayer", "LocatePlayer", "Shows the coords of a player in visual range", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fN.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eV.c>";
        literalArgumentBuilder.then(eV.a(objectArray2).executes(commandContext -> {
            block9: {
                Player player;
                long l;
                block8: {
                    int n;
                    block7: {
                        long l10;
                        long l11 = l10 = f ^ 0x6B00E9CB3B6DL;
                        long l12 = l11 ^ 0x25EFD315D4F1L;
                        l = l11 ^ 0x6427774B3041L;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = commandContext;
                        objectArray[0] = l12;
                        PlayerInfo playerInfo = fN.a(objectArray);
                        n = eU.e();
                        UUID uUID = playerInfo.getProfile().id();
                        player = eV.l.level.getPlayerByUUID(uUID);
                        try {
                            if (n != 0) break block7;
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
                            if (player != null) break block8;
                        }
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = l;
                        objectArray2[1] = new Object[0];
                        objectArray2[0] = "Player is not in visual range";
                        this.d(objectArray2);
                    }
                    if (n == 0) break block9;
                }
                int n = (int)player.getZ();
                int n10 = (int)player.getY();
                int n11 = (int)player.getX();
                Object[] objectArray = new Object[3];
                objectArray[2] = l;
                objectArray[1] = new Object[0];
                objectArray[0] = "Player is at " + n11 + ", " + n10 + ", " + n;
                this.d(objectArray);
            }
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

