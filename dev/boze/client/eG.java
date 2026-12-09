/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.context.CommandContext;
import dev.boze.client.StringDecryptor;
import dev.boze.client.eU;
import dev.boze.client.ek_;
import dev.boze.client.rc_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.commands.arguments.coordinates.BlockPosArgument;
import net.minecraft.commands.arguments.coordinates.Coordinates;
import net.minecraft.commands.arguments.coordinates.LocalCoordinates;
import net.minecraft.commands.arguments.coordinates.WorldCoordinates;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;

public class eG
extends ek_ {
    private static final long f = 112010909016468L;
    private static final Map i = new HashMap(13);

    public eG() {
        super("desyncblock", "DesyncBlock", "Updates a block client-side to desync it from the server", new String[0]);
    }

    @Override
    public void c(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        LiteralArgumentBuilder literalArgumentBuilder = (LiteralArgumentBuilder)objectArray[1];
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = BlockPosArgument.blockPos();
        objectArray2[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eG.c>";
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = rc_.a(new Object[0]);
        objectArray3[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/eG.c>";
        literalArgumentBuilder.then(eG.a(objectArray2).then(eG.a(objectArray3).executes(this::lambda$build$0)));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static BlockPos a(Object[] objectArray) {
        Coordinates coordinates;
        Vec3 vec3;
        long l = (Long)objectArray[0];
        Coordinates coordinates2 = (Coordinates)objectArray[1];
        l = f ^ l;
        Vec3 vec32 = eG.l.player.position();
        CallSite callSite = StringDecryptor.a("r", (long)-5603302288634182572L, (long)l);
        if (coordinates2 instanceof WorldCoordinates) {
            WorldCoordinates worldCoordinates = (WorldCoordinates)coordinates2;
            vec3 = new Vec3(worldCoordinates.x().get(vec32.x), worldCoordinates.y().get(vec32.y), worldCoordinates.z().get(vec32.z));
            return BlockPos.containing(vec3);
        }
        try {
            coordinates = coordinates2;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (coordinates instanceof LocalCoordinates) {
            LocalCoordinates localCoordinates = (LocalCoordinates)coordinates2;
            Vec2 vec2 = new Vec2(eG.l.player.getXRot(), eG.l.player.getYRot());
            Vec3 vec33 = Vec3.applyLocalCoordinatesToRotation(vec2, new Vec3(localCoordinates.left(), localCoordinates.up(), localCoordinates.forwards()));
            vec3 = vec32.add(vec33);
            return BlockPos.containing(vec3);
        }
        vec3 = vec32;
        return BlockPos.containing(vec3);
    }

    /*
     * Unable to fully structure code
     */
    private /* synthetic */ int lambda$build$0(CommandContext var1_1) {
        block17: {
            block14: {
                block16: {
                    block15: {
                        v0 = var2_2 = eG.f ^ 109526874225567L;
                        var4_3 = v0 ^ 105850961972642L;
                        var6_4 = v0 ^ 106719208345333L;
                        var8_5 = v0 ^ 107805347338543L;
                        var10_6 = eU.a();
                        if (var10_6 == 0) break block14;
                        {
                            if (true) { // pseudo catch (Exception v1)
                                throw eG.a((Exception)v1);
                            }
                        }
                        if (eG.l.level != null) {
                            break block15;
                        }
                        // pseudo: GOTO lbl35
                    }
                    v2 = eG.l.player;
                    break block16;
                    if (true) { // pseudo catch (Exception v3)
                        throw eG.a((Exception)v3);
                    }
                }
                try {
                    block18: {
                        if (v2 != null) break block17;
                        break block18;
                        if (true) { // pseudo catch (Exception v4)
                            throw eG.a((Exception)v4);
                        }
                    }
                    v5 = new Object[3];
                    v5[2] = var6_4;
                    v5[1] = new Object[0];
                    v5[0] = "World is not loaded";
                    this.f(v5);
                }
                catch (Exception v6) {
                    throw eG.a((Exception)v6);
                }
            }
            return 0;
        }
        var11_7 = var1_1.getArgument("pos", Coordinates.class);
        v7 = new Object[2];
        v7[1] = var11_7;
        v7[0] = var4_3;
        var12_8 = eG.a(v7);
        try {
            v8 = new Object[2];
            v8[1] = "block";
            v8[0] = var1_1;
            var13_9 = rc_.b(v8);
        }
        catch (Exception var14_10) {
            v9 = new Object[3];
            v9[2] = var6_4;
            v9[1] = new Object[0];
            v9[0] = "Block not found";
            this.f(v9);
            return 0;
        }
        try {
            if (var13_9 == null) {
                v10 = new Object[3];
                v10[2] = var6_4;
                v10[1] = new Object[0];
                v10[0] = "Block not found";
                this.f(v10);
                return 0;
            }
        }
        catch (Exception v11) {
            throw eG.a((Exception)v11);
        }
        eG.l.level.setBlock(var12_8, var13_9.defaultBlockState(), 3);
        var15_11 = var13_9.getName().getString();
        var16_12 = var12_8.getZ();
        var17_13 = var12_8.getY();
        var18_14 = var12_8.getX();
        v12 = new Object[3];
        v12[2] = var8_5;
        v12[1] = new Object[0];
        v12[0] = "Desynced block at " + var18_14 + ", " + var17_13 + ", " + var16_12 + " to " + var15_11;
        this.d(v12);
        return 1;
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

