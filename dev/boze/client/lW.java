/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.gF;
import dev.boze.client.mixininterfaces.IEntity;
import dev.boze.client.nL;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.level.block.SlabBlock;

public class lW
extends Module {
    public static final lW x;
    private final BooleanOption y;
    private static final long z;
    private static final Map C;

    private lW() {
        long l = z ^ 0x6D1C602BB7F2L;
        long l10 = l ^ 0x85D7F27AB8L;
        super("AutoHop", "Automatically hops for you", ModuleCategory.Legit, l10);
        this.y = new BooleanOption("NoSlabs", false, "Don't hop on slabs\nOn some servers, this can cause you to fly\n");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gF var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        block36: {
            block35: {
                block33: {
                    block34: {
                        block32: {
                            block31: {
                                block30: {
                                    var2_2 = lW.z ^ 84034286971168L;
                                    var4_3 = var2_2 ^ 81792769115313L;
                                    var6_4 = nL.l();
                                    try {
                                        v0 = lW.l.player.isInLava();
                                        if (var6_4 != 0) break block30;
                                    }
                                    catch (MatchException v1) {
                                        try {
                                            throw new RuntimeException(v1);
                                        }
                                        catch (MatchException v2) {
                                            throw new RuntimeException(v2);
                                        }
                                    }
                                    {
                                        if (v0 != false) return;
                                    }
                                    v0 = ((IEntity)lW.l.player).isInWater();
                                }
                                try {
                                    if (var6_4 != 0) break block31;
                                }
                                catch (MatchException v3) {
                                    try {
                                        throw new RuntimeException(v3);
                                    }
                                    catch (MatchException v4) {
                                        throw new RuntimeException(v4);
                                    }
                                }
                                {
                                    if (v0 != false) return;
                                }
                                v5 = new Object[1];
                                v5[0] = var4_3;
                                v0 = var1_1.a(v5);
                            }
                            try {
                                if (var6_4 != 0) break block32;
                            }
                            catch (MatchException v6) {
                                try {
                                    throw new RuntimeException(v6);
                                }
                                catch (MatchException v7) {
                                    throw new RuntimeException(v7);
                                }
                            }
                            {
                                if (v0 == false) return;
                            }
                            v0 = lW.l.player.getAbilities().mayfly;
                        }
                        try {
                            if (var6_4 != 0) break block33;
                        }
                        catch (MatchException v8) {
                            try {
                                throw new RuntimeException(v8);
                            }
                            catch (MatchException v9) {
                                try {
                                    throw new RuntimeException(v9);
                                }
                                catch (MatchException v10) {
                                    throw new RuntimeException(v10);
                                }
                            }
                        }
                        {
                            if (!v0) break block34;
                            // pseudo: if (lW.l.player.onGround()) goto lbl76
                        }
lbl75:
                        // 1 sources

                        return;
                    }
                    v0 = this.y.a();
                }
                try {
                    if (var6_4 != 0) break block35;
                }
                catch (MatchException v11) {
                    try {
                        throw new RuntimeException(v11);
                    }
                    catch (MatchException v12) {
                        throw new RuntimeException(v12);
                    }
                }
                {
                    if (!v0) break block36;
                }
                v0 = lW.l.level.getBlockState(lW.l.player.blockPosition()).getBlock() instanceof SlabBlock;
            }
            if (v0) {
                return;
            }
        }
        var1_1.f = true;
    }

    static {
        z = 28994877656198L;
        C = new HashMap(13);
        x = new lW();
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

