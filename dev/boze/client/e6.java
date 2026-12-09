/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.wm;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class e6
extends ek_ {
    private static final ItemStack[] f;
    private static final long g;
    private static final Map k;

    public e6() {
        super("peek", "Peek", "Peek into shulkers and ender chests", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        literalArgumentBuilder.executes(commandContext -> {
            long l;
            block12: {
                int n;
                int n10;
                block10: {
                    block11: {
                        long l10 = g ^ 0x1DD85FA127A8L;
                        l = l10 ^ 0x421E8E99F4B9L;
                        n10 = eU.e();
                        try {
                            Object[] objectArray = new Object[4];
                            objectArray[3] = true;
                            objectArray[2] = l;
                            objectArray[1] = f;
                            objectArray[0] = e6.l.player.getMainHandItem();
                            n = wm.a(objectArray);
                            if (n10 != 0) break block10;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException2) {
                                throw new RuntimeException(matchException2);
                            }
                        }
                        if (n == 0) break block11;
                        return 1;
                    }
                    Object[] objectArray = new Object[4];
                    objectArray[3] = true;
                    objectArray[2] = l;
                    objectArray[1] = f;
                    objectArray[0] = e6.l.player.getOffhandItem();
                    n = wm.a(objectArray) ? 1 : 0;
                }
                try {
                    if (n10 != 0) return n;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
                if (n == 0) break block12;
                return 1;
            }
            Object[] objectArray = new Object[4];
            objectArray[3] = true;
            objectArray[2] = l;
            objectArray[1] = new ItemStack[27];
            objectArray[0] = Items.ENDER_CHEST.getDefaultInstance();
            wm.a(objectArray);
            return 1;
        });
    }

    static {
        g = 119155553595278L;
        k = new HashMap(13);
        f = new ItemStack[27];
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

