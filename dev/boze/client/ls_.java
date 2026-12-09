/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.M;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.N;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fW;
import dev.boze.client.fX;
import dev.boze.client.lJ;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.s_;
import dev.boze.client.te_;
import dev.boze.client.u_;
import dev.boze.client.v__;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;

public class ls_
extends Module {
    public static ls_ x;
    private final ModeOption y;
    private final BooleanOption z;
    private final BooleanOption A;
    private final BooleanOption B;
    private final ModeOption C;
    private final BooleanOption D;
    private final DoubleOption E;
    private final BooleanOption F;
    private boolean G;
    private static final long H;
    private static final Map K;

    public ls_() {
        long l;
        long l10 = l = H ^ 0x3259BC6C87CCL;
        long l11 = l10 ^ 0x14DB27D81CA2L;
        long l12 = l10 ^ 0x642F2AD1529DL;
        long l13 = l10 ^ 0x64A57E3BA622L;
        long l14 = l10 ^ 0x266A08E2898DL;
        super("Criticals", "Always crit enemies", ModuleCategory.Combat, l14);
        this.y = new ModeOption("Hits", M.NCP, "Criticals mode\n - Off: Don't crit, this is if you only want to use mace damage\n - NCP: NCP criticals\n - NCPStrict: Strict NCP criticals for NCP Updated\n - Grim: Grim criticals - won't work on all servers\n");
        this.z = new BooleanOption("OnlyStill", true, l12, "Only crit when you're still", (Option)this.y);
        this.A = new BooleanOption("OnlyGround", true, l12, "Only crit when you're on ground\nThis is highly recommended\nIn-air crits won't work on most servers\n", (Option)this.y);
        this.B = new BooleanOption("OnlyAura", false, l12, "Only crit when aura is enabled", (Option)this.y);
        this.C = new ModeOption("OnlyPhased", N.Off, "Only crit when phased\n - Off: Don't care about phase\n - On: Only crit when phased\n - Double: Only crit when double phased\n", l11, (Option)this.y);
        this.D = new BooleanOption("Mace", false, "Do mace damage exploit for mace hits");
        this.E = new DoubleOption("Height", 0.0, 0.0, 250.0, 0.25, "Height in addition to spoofed jump", l13, this.y);
        this.F = new BooleanOption("PaperClip", false, "Use PaperClip exploit for teleports");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW var1_1) {
        block96: {
            block95: {
                block94: {
                    block93: {
                        block92: {
                            v0 = var2_2 = ls_.H ^ 117785971175186L;
                            var4_3 = v0 ^ 52845437087301L;
                            var6_4 = v0 ^ 30985425617697L;
                            var8_5 = v0 ^ 134901673787287L;
                            v1 = v0 ^ 7002376000492L;
                            var10_6 = (int)(v1 >>> 32);
                            var11_7 = (int)(v1 << 32 >>> 48);
                            var12_8 = (int)(v1 << 48 >>> 48);
                            var15_9 = var1_1.c;
                            var13_10 = v__.b();
                            try {
                                v2 = var15_9;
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
                                if (v2 instanceof ServerboundAttackPacket == false) return;
                            }
                            var14_11 = (ServerboundAttackPacket)var15_9;
                            try {
                                v5 = this.D.a();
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
                                        throw new RuntimeException(v8);
                                    }
                                }
                            }
                            {
                                if (!v5) { /* pseudo: GOTO lbl93 */ }
                                v9 = ls_.l.player.getMainHandItem().getItem() instanceof MaceItem;
                            }
                            try {
                                if (v9) {
                                }
                                // pseudo: GOTO lbl93
                            }
                            catch (MatchException v10) {
                                try {
                                    throw new RuntimeException(v10);
                                }
                                catch (MatchException v11) {
                                    throw new RuntimeException(v11);
                                }
                            }
                            {
                                if (!ls_.l.player.isFallFlying()) break block92;
                                return;
                            }
                        }
                        try {
                            v12 = new Object[4];
                            v12[3] = (int)((short)var12_8);
                            v12[2] = var11_7;
                            v12[1] = var10_6;
                            v12[0] = 0.0;
                            this.a(v12);
                            v13 = new Object[4];
                            v13[3] = (int)((short)var12_8);
                            v13[2] = var11_7;
                            v13[1] = var10_6;
                            v13[0] = 1.501 + this.E.a(new Object[0]);
                            this.a(v13);
                            v14 = new Object[4];
                            v14[3] = (int)((short)var12_8);
                            v14[2] = var11_7;
                            v14[1] = var10_6;
                            v14[0] = 0.0;
                            this.a(v14);
                            return;
lbl93:
                            // 2 sources

                            v15 = ls_.l;
                        }
                        catch (MatchException v16) {
                            throw new RuntimeException(v16);
                        }
                        try {
                            v17 = v15.level;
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
                            if (v17 == null) return;
                        }
                        try {
                            if (ls_.l.level.getEntity(var14_11.entityId()) instanceof LivingEntity == false) return;
                        }
                        catch (MatchException v20) {
                            try {
                                throw new RuntimeException(v20);
                            }
                            catch (MatchException v21) {
                                try {
                                    throw new RuntimeException(v21);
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
                                            try {
                                                throw new RuntimeException(v24);
                                            }
                                            catch (MatchException v25) {
                                                throw new RuntimeException(v25);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        {
                            if (this.y.a() == M.Off) return;
                            // pseudo: if (ls_.l.player.onGround()) goto lbl149
                        }
lbl_1000:
                        // 1 sources

                        {
                            if (this.A.a() != false) return;
                        }
lbl149:
                        // 2 sources

                        try {
                            try {
                                if (ls_.l.player.isInLava() != false) return;
                            }
                            catch (MatchException v26) {
                                throw new RuntimeException(v26);
                            }
                            v27 = ls_.l.player.isUnderWater();
                        }
                        catch (MatchException v28) {
                            throw new RuntimeException(v28);
                        }
                        try {
                            try {
                                if (v27 != false) return;
                            }
                            catch (MatchException v29) {
                                throw new RuntimeException(v29);
                            }
                            v30 = this.z.a();
                        }
                        catch (MatchException v31) {
                            throw new RuntimeException(v31);
                        }
                        try {
                            try {
                                if (!v30) break block93;
                            }
                            catch (MatchException v32) {
                                throw new RuntimeException(v32);
                            }
                        }
                        catch (MatchException v33) {
                            try {
                                throw new RuntimeException(v33);
                            }
                            catch (MatchException v34) {
                                throw new RuntimeException(v34);
                            }
                        }
                        {
                            v35 = new Object[1];
                            v35[0] = var8_5;
                            v36 = s_.k(v35);
                        }
                        if (v36) {
                            return;
                        }
                    }
                    try {
                        v37 = this.B.a();
                    }
                    catch (MatchException v38) {
                        throw new RuntimeException(v38);
                    }
                    try {
                        if (!v37) break block94;
                    }
                    catch (MatchException v39) {
                        try {
                            throw new RuntimeException(v39);
                        }
                        catch (MatchException v40) {
                            throw new RuntimeException(v40);
                        }
                    }
                    {
                        if (lJ.x.m(new Object[0])) break block94;
                        return;
                    }
                }
                try {
                    v41 = this.C.a();
                    v42 = N.On;
                }
                catch (MatchException v43) {
                    try {
                        throw new RuntimeException(v43);
                    }
                    catch (MatchException v44) {
                        try {
                            throw new RuntimeException(v44);
                        }
                        catch (MatchException v45) {
                            throw new RuntimeException(v45);
                        }
                    }
                }
                {
                    if (v41 != v42) break block95;
                    v46 = new Object[1];
                    v46[0] = var6_4;
                    if (u_.b(v46)) break block95;
                    return;
                }
            }
            try {
                v47 = this.C.a();
                v48 = N.Double;
            }
            catch (MatchException v49) {
                throw new RuntimeException(v49);
            }
            try {
                if (v47 != v48) break block96;
            }
            catch (MatchException v50) {
                try {
                    throw new RuntimeException(v50);
                }
                catch (MatchException v51) {
                    throw new RuntimeException(v51);
                }
            }
            {
                v52 = new Object[1];
                v52[0] = var4_3;
                // pseudo: if (u_.a((Object[])v52)) goto lbl273
            }
lbl272:
            // 1 sources

            return;
        }
        switch (((M)this.y.a()).ordinal()) {
            case 3: {
                var15_9 = (ClientPlayerEntityAccessor)ls_.l.player;
                var16_12 = var15_9.getLastXClient();
                var18_13 = var15_9.getLastYClient();
                var20_14 = var15_9.getLastZClient();
                var22_15 = var15_9.getLastYawClient();
                var23_16 = var15_9.getLastPitchClient();
                ls_.l.getConnection().send(new ServerboundMovePlayerPacket.PosRot(var16_12, var18_13, var20_14, var22_15, var23_16, true, ls_.l.player.horizontalCollision));
                ls_.l.getConnection().send(new ServerboundMovePlayerPacket.PosRot(var16_12, var18_13 + 0.0625, var20_14, var22_15, var23_16, false, ls_.l.player.horizontalCollision));
                ls_.l.getConnection().send(new ServerboundMovePlayerPacket.PosRot(var16_12, var18_13 + 0.045, var20_14, var22_15, var23_16, false, ls_.l.player.horizontalCollision));
                return;
            }
            case 1: {
                try {
                    v53 = new Object[4];
                    v53[3] = (int)((short)var12_8);
                    v53[2] = var11_7;
                    v53[1] = var10_6;
                    v53[0] = 0.0625;
                    this.a(v53);
                    v54 = new Object[4];
                    v54[3] = (int)((short)var12_8);
                    v54[2] = var11_7;
                    v54[1] = var10_6;
                    v54[0] = 0.0;
                    this.a(v54);
                    return;
                }
                catch (MatchException v55) {
                    try {
                        throw new RuntimeException(v55);
                    }
                    catch (MatchException v56) {
                        throw new RuntimeException(v56);
                    }
                }
            }
        }
        {
            if (ls_.l.level.getBlockState(ls_.l.player.blockPosition()).getBlock() == Blocks.COBWEB) return;
        }
        v57 = new Object[4];
        v57[3] = (int)((short)var12_8);
        v57[2] = var11_7;
        v57[1] = var10_6;
        v57[0] = 1.1000000199601345E-7;
        this.a(v57);
        v58 = new Object[4];
        v58[3] = (int)((short)var12_8);
        v58[2] = var11_7;
        v58[1] = var10_6;
        v58[0] = 9.99999993922529E-9;
        this.a(v58);
        this.G = true;
    }

    @EventHandler
    public void a(fX fX2) {
        boolean bl;
        long l = H ^ 0x6923753DA00L;
        long l10 = l ^ 0x6BEC478926FEL;
        int n = (int)(l10 >>> 32);
        int n10 = (int)(l10 << 32 >>> 48);
        int n11 = (int)(l10 << 48 >>> 48);
        int[] nArray = v__.b();
        try {
            bl = this.G;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        try {
            if (bl) {
                this.G = false;
                Object[] objectArray = new Object[4];
                objectArray[3] = (int)((short)n11);
                objectArray[2] = n10;
                objectArray[1] = n;
                objectArray[0] = 0.0;
                this.a(objectArray);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void a(Object[] objectArray) {
        block10: {
            double d;
            double d9;
            double d10;
            block9: {
                double d11 = (Double)objectArray[0];
                int n = (Integer)objectArray[1];
                int n10 = (Integer)objectArray[2];
                int n11 = (Integer)objectArray[3];
                long l = ((long)n << 32 | (long)n10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ H;
                long l10 = l ^ 0x3976EC60F66FL;
                d10 = ls_.l.player.getX();
                d9 = ls_.l.player.getY() + d11;
                CallSite callSite = StringDecryptor.a("r", (long)-463048162182245438L, (long)l);
                d = ls_.l.player.getZ();
                if (callSite == null) {
                    try {
                        if (!this.F.a().booleanValue()) break block9;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l10;
                    objectArray2[0] = new Vec3(d10, d9, d);
                    te_.c(objectArray2);
                }
                if (callSite == null) break block10;
            }
            ServerboundMovePlayerPacket.Pos pos = new ServerboundMovePlayerPacket.Pos(d10, d9, d, false, ls_.l.player.horizontalCollision);
            ls_.l.player.connection.send(pos);
        }
    }

    static {
        H = 109903485456269L;
        K = new HashMap(13);
        x = new ls_();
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

