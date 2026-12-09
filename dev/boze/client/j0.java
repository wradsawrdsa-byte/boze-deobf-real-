/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.jY;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.uf_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class j0 {
    private static final Minecraft a;
    private BlockPos b;
    private Direction c;
    private float d;
    private final float e;
    private InteractionHand f;
    private final boolean g;
    private final boolean h;
    private int i;
    private boolean j;
    private static final long k;
    private static final Map n;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public j0(BlockPos blockPos, Direction direction, float f, float f5, InteractionHand interactionHand, byte by, boolean bl, long l, boolean bl2, int n) {
        block6: {
            boolean bl3;
            long l10;
            block7: {
                block5: {
                    l10 = ((long)by << 56 | l << 8 >>> 8) ^ k;
                    this.b = blockPos;
                    CallSite callSite = StringDecryptor.a("r", (long)2345811210065885259L, (long)l10);
                    this.c = direction;
                    this.d = f;
                    this.e = f5;
                    this.f = interactionHand;
                    this.g = bl;
                    this.h = bl2;
                    this.i = n;
                    if (callSite == false) break block6;
                    try {
                        if (StringDecryptor.a("r", (long)2334177658559451856L, (long)l10) == false) break block5;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl3 = false;
                    break block7;
                }
                bl3 = true;
            }
            StringDecryptor.a("r", (boolean)bl3, (long)2415249345097835269L, (long)l10);
        }
    }

    public BlockPos a(Object[] objectArray) {
        return this.b;
    }

    // removed duplicate method

    // removed duplicate method

    public float b(Object[] objectArray) {
        return this.e;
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
    private /* synthetic */ void lambda$getAction$0() {
        block37: {
            block36: {
                block35: {
                    var1_1 = j0.k ^ 136677289579531L;
                    var3_2 = var1_1 ^ 127759098057625L;
                    var6_3 = -1;
                    var5_4 = jY.b();
                    try {
                        v0 = this;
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
                        if (v0.f != InteractionHand.MAIN_HAND) break block35;
                    }
                    try {
                        v3 = this.i;
                    }
                    catch (MatchException v4) {
                        try {
                            throw new RuntimeException(v4);
                        }
                        catch (MatchException v5) {
                            try {
                                throw new RuntimeException(v5);
                            }
                            catch (MatchException v6) {
                                try {
                                    throw new RuntimeException(v6);
                                }
                                catch (MatchException v7) {
                                    try {
                                        throw new RuntimeException(v7);
                                    }
                                    catch (MatchException v8) {
                                        try {
                                            throw new RuntimeException(v8);
                                        }
                                        catch (MatchException v9) {
                                            throw new RuntimeException(v9);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    {
                        if (v3 == -1) break block35;
                        if (j0.a.player.getInventory().getSelectedSlot() == this.i) break block35;
                    }
                    v10 = this.j;
                    if (!v10) { /* pseudo: GOTO lbl61 */ }
                    j0.a.gameMode.handleContainerInput(0, 36 + this.i, j0.a.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, j0.a.player);
                    var6_3 = this.i;
                    try {
                        break block35;
lbl61:
                        // 1 sources

                        j0.a.player.getInventory().setSelectedSlot(this.i);
                        ((ClientPlayerInteractionManagerAccessor)j0.a.gameMode).callEnsureHasSentCarriedItem();
                    }
                    catch (MatchException v11) {
                        throw new RuntimeException(v11);
                    }
                }
                try {
                    v12 = ((ClientPlayerEntityAccessor)j0.a.player).getLastSprinting();
                }
                catch (MatchException v13) {
                    throw new RuntimeException(v13);
                }
                try {
                    if (!v12) break block36;
                    j0.a.getConnection().send(new ServerboundPlayerCommandPacket(j0.a.player, ServerboundPlayerCommandPacket.Action.STOP_SPRINTING));
                    v14 = (ClientPlayerEntityAccessor)j0.a.player;
                }
                catch (MatchException v15) {
                    throw new RuntimeException(v15);
                }
                v14.setLastSprinting(false);
            }
            var7_5 = new Vec3((double)this.a(new Object[0]).getX() + 0.5, (double)this.a(new Object[0]).getY() + 0.5, (double)this.a(new Object[0]).getZ() + 0.5).add(new Vec3(this.a(new Object[0]).step()).scale(0.5));
            try {
                v16 = new Object[3];
                v16[2] = new BlockHitResult(var7_5, this.a(new Object[0]), this.a(new Object[0]), false);
                v16[1] = this.f;
                v16[0] = var3_2;
                uf_.a(v16);
                v17 = this.g;
            }
            catch (MatchException v18) {
                try {
                    throw new RuntimeException(v18);
                }
                catch (MatchException v19) {
                    throw new RuntimeException(v19);
                }
            }
            {
                if (!v17) break block37;
            }
            j0.a.getConnection().send(new ServerboundSwingPacket(this.f));
        }
        try {
            if (var6_3 == -1) return;
            j0.a.gameMode.handleContainerInput(0, 36 + this.i, j0.a.player.getInventory().getSelectedSlot(), ContainerInput.SWAP, j0.a.player);
            return;
        }
        catch (MatchException v20) {
            throw new RuntimeException(v20);
        }
    }

    static {
        k = 97116702238276L;
        n = new HashMap(13);
        a = Minecraft.getInstance();
    }
}

