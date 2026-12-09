/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.fY;
import dev.boze.client.va_;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.DeathScreen;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class u5
implements MinecraftAccess {
    public static final u5 a;
    public Integer b = null;
    public Integer c = null;
    public Integer d = null;
    public String e = null;
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fY var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        block13: {
            block12: {
                var2_2 = u5.f ^ 11622702496751L;
                var4_3 = va_.b();
                try {
                    if (!(var1_1.d instanceof DeathScreen)) {
                        return;
                    }
                }
                catch (MatchException v0) {
                    throw new RuntimeException(v0);
                }
                try {
                    v1 = u5.l;
                    if (var4_3 == null) break block12;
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
                    if (v1.player == null) { /* pseudo: GOTO lbl31 */ }
                }
                v1 = u5.l;
            }
            try {
                if (v1.level != null) break block13;
lbl31:
                // 2 sources

                return;
            }
            catch (MatchException v4) {
                throw new RuntimeException(v4);
            }
        }
        this.b = (int)u5.l.player.getX();
        this.c = (int)u5.l.player.getY();
        this.d = (int)u5.l.player.getZ();
        this.e = u5.l.level.dimension().identifier().getPath();
    }

    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = f ^ l;
        boolean bl = this.b != null;
        return bl;
    }

    // removed duplicate method

    static {
        f = 48495993132893L;
        a = new u5();
    }
}

