/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fV;
import dev.boze.client.fX;
import dev.boze.client.g1;
import dev.boze.client.st_;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundExplodePacket;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.network.protocol.game.ClientboundSetEntityMotionPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class sy_
implements MinecraftAccess {
    public static final sy_ a;
    private boolean b;
    private double c;
    private double d;
    private double e;
    private Vec3 f = Vec3.ZERO;
    private float g;
    private float h;
    private float i;
    private float j;
    private boolean k;
    private int m;
    private int n = Integer.MIN_VALUE;
    private static final long o;
    private static final Map r;

    private sy_() {
    }

    public static float a(Object[] objectArray) {
        return sy_.a.g;
    }

    public static float b(Object[] objectArray) {
        return sy_.a.h;
    }

    public static float c(Object[] objectArray) {
        return sy_.a.i;
    }

    public static float d(Object[] objectArray) {
        return sy_.a.j;
    }

    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fX var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_10 = null;
        long var2_2 = 0L;
        Object var4_6 = null;
        Object var5_7 = null;
        Object var6_3 = null;
        Object var6_4 = null;
        Object var6_5 = null;
        Object var7_8 = null;
        Object var8_9 = null;
        block48: {
            block51: {
                block47: {
                    block44: {
                        block50: {
                            block46: {
                                block49: {
                                    block45: {
                                        block43: {
                                            block42: {
                                                var2_2 = sy_.o ^ 51794346816347L;
                                                var6_3 = var1_1.c;
                                                var4_6 = st_.c();
                                                try {
                                                    v0 = var6_3;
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
                                                    if (!(v0 instanceof ServerboundMovePlayerPacket)) { /* pseudo: GOTO lbl22 */ }
                                                }
                                                var5_7 = (ServerboundMovePlayerPacket)var6_3;
                                                try {
                                                    break block42;
lbl22:
                                                    // 1 sources

                                                    return;
                                                }
                                                catch (MatchException v3) {
                                                    throw new RuntimeException(v3);
                                                }
                                            }
                                            try {
                                                v4 = sy_.l.player;
                                            }
                                            catch (MatchException v5) {
                                                try {
                                                    throw new RuntimeException(v5);
                                                }
                                                catch (MatchException v6) {
                                                    throw new RuntimeException(v6);
                                                }
                                            }
                                            {
                                                if (v4 == null) break block43;
                                            }
                                            try {
                                                if (sy_.l.player.tickCount == this.n) {
                                                    this.a(new Object[0]);
                                                    return;
                                                }
                                            }
                                            catch (MatchException v7) {
                                                throw new RuntimeException(v7);
                                            }
                                            this.n = sy_.l.player.tickCount;
                                        }
                                        try {
                                            if (!var5_7.hasRotation()) break block44;
                                        }
                                        catch (MatchException v8) {
                                            throw new RuntimeException(v8);
                                        }
                                        var6_4 = var5_7.getYRot(this.g);
                                        var7_8 = var5_7.getXRot(this.h);
                                        try {
                                            v9 = this;
                                            v10 = this;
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
                                            if (!v10.k) break block45;
                                        }
                                        v13 = this.g;
                                        break block49;
                                    }
                                    v13 = var6_4;
                                }
                                try {
                                    v9.i = v13;
                                    v14 = this;
                                    v15 = this;
                                }
                                catch (MatchException v16) {
                                    try {
                                        throw new RuntimeException(v16);
                                    }
                                    catch (MatchException v17) {
                                        throw new RuntimeException(v17);
                                    }
                                }
                                {
                                    if (!v15.k) break block46;
                                }
                                v18 = this.h;
                                break block50;
                            }
                            v18 = var7_8;
                        }
                        v14.j = v18;
                        this.g = var6_4;
                        this.h = var7_8;
                        this.k = true;
                    }
                    try {
                        v19 = var5_7.hasPosition();
                    }
                    catch (MatchException v20) {
                        throw new RuntimeException(v20);
                    }
                    if (!v19) {
                        return;
                    }
                    var6_5 = var5_7.getX(this.c);
                    var8_9 = var5_7.getY(this.d);
                    var10_10 = var5_7.getZ(this.e);
                    try {
                        v21 = this;
                    }
                    catch (MatchException v22) {
                        try {
                            throw new RuntimeException(v22);
                        }
                        catch (MatchException v23) {
                            try {
                                throw new RuntimeException(v23);
                            }
                            catch (MatchException v24) {
                                throw new RuntimeException(v24);
                            }
                        }
                    }
                    {
                        if (!v21.b) break block47;
                    }
                    this.f = new Vec3(var6_5 - this.c, var8_9 - this.d, var10_10 - this.e);
                    break block51;
                }
                this.f = Vec3.ZERO;
                this.b = true;
            }
            try {
                this.c = var6_5;
                this.d = var8_9;
                this.e = var10_10;
                v25 = this;
            }
            catch (MatchException v26) {
                try {
                    throw new RuntimeException(v26);
                }
                catch (MatchException v27) {
                    throw new RuntimeException(v27);
                }
            }
            {
                if (v25.m >= 1000) break block48;
            }
            ++this.m;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        boolean bl;
        Packet packet;
        long l;
        block19: {
            block18: {
                Packet packet2;
                l = o ^ 0x4322AFE3BBDCL;
                boolean bl2 = st_.b();
                try {
                    packet2 = fV2.c;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException2) {
                        try {
                            throw new RuntimeException(matchException2);
                        }
                        catch (MatchException matchException3) {
                            throw new RuntimeException(matchException3);
                        }
                    }
                }
                {
                    if (!(packet2 instanceof ClientboundPlayerPositionPacket)) break block18;
                }
                this.a(new Object[0]);
                return;
            }
            packet = fV2.c;
            try {
                if (!(packet instanceof ClientboundSetEntityMotionPacket)) break block19;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            ClientboundSetEntityMotionPacket clientboundSetEntityMotionPacket = (ClientboundSetEntityMotionPacket)packet;
            try {
                if (sy_.l.player == null) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException4) {
                    throw new RuntimeException(matchException4);
                }
            }
            {
                if (clientboundSetEntityMotionPacket.id() != sy_.l.player.getId()) return;
            }
            this.a(new Object[0]);
            return;
        }
        packet = fV2.c;
        try {
            bl = packet instanceof ClientboundExplodePacket;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (!bl) return;
        ClientboundExplodePacket clientboundExplodePacket = (ClientboundExplodePacket)packet;
        try {
            if (!((Optional)((Object)StringDecryptor.a("\u00fd", (Object)clientboundExplodePacket, (long)6336534419461278957L, (long)l))).isPresent()) return;
            this.a(new Object[0]);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @EventHandler
    public void a(g1 g12) {
        this.a(new Object[0]);
        this.k = false;
        this.n = Integer.MIN_VALUE;
    }

    static {
        o = 112144208227079L;
        r = new HashMap(13);
        a = new sy_();
    }
}

