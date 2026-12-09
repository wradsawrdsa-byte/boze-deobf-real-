/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.f7;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.nL;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;

public class lZ
extends Module {
    public static final lZ x;
    private static final long y;
    private static final Map B;

    private lZ() {
        long l = y ^ 0x2A8C188A609CL;
        long l10 = l ^ 0x99956AAB93EL;
        super("CrystalOptimizer", "Lets you re-place crystals faster\nAnti-cheats that track ping can detect this, but practically no server checks\n", ModuleCategory.Legit, l10);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f7 f72) {
        block6: {
            Entity entity;
            block5: {
                long l = y ^ 0x27A13E654F38L;
                int n = nL.l();
                try {
                    entity = f72.c;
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
                    if (!(entity instanceof EndCrystal)) break block6;
                }
                entity = f72.c;
            }
            ((IEndCrystalEntity)((Object)entity)).setLastAttackTime(System.currentTimeMillis());
        }
    }

    static {
        y = 93261399791726L;
        B = new HashMap(13);
        x = new lZ();
    }

    private static String b(byte[] byArray) {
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

