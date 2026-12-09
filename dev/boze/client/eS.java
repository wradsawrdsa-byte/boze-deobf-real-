/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.Boze;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.fM;
import dev.boze.client.gT;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.client.player.AbstractClientPlayer;

public class eS
extends ek_ {
    private AbstractClientPlayer f;
    private static final long g = 1171381559936L;
    private static final Map k = new HashMap(13);

    public eS() {
        super("invpeek", "InvPeek", "View another player's equipment and armor", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = fM.a(new Object[0]);
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eS.c>";
        literalArgumentBuilder.then(eS.a(objectArray2).executes(commandContext -> {
            block5: {
                block6: {
                    long l;
                    long l10 = l = g ^ 0x164FAD36268FL;
                    long l11 = l10 ^ 0x7012326010F1L;
                    long l12 = l10 ^ 0xD15263D8233L;
                    Object[] objectArray = new Object[2];
                    objectArray[1] = commandContext;
                    objectArray[0] = l12;
                    this.f = fM.a(objectArray);
                    int n = eU.e();
                    try {
                        if (n != 0) break block5;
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
                        if (this.f != null) break block6;
                    }
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l11;
                    objectArray2[1] = new Object[0];
                    objectArray2[0] = "Player not found in visual range.";
                    this.f(objectArray2);
                    return 1;
                }
                Boze.d.subscribe(this);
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
            block5: {
                long l = g ^ 0xA322C0F5F19L;
                int n = eU.e();
                try {
                    gui = eS.l.gui;
                    if (n != 0) break block5;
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
                gui = eS.l.gui;
            }
            gui.setScreen(new InventoryScreen(this.f));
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

