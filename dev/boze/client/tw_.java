/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gH;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.mixin.PlayerMoveC2SPacketAccessor;
import dev.boze.client.r1;
import dev.boze.client.tB;
import dev.boze.client.tD;
import dev.boze.client.tr_;
import dev.boze.client.tz_;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.network.protocol.game.ClientboundSetHeldSlotPacket;
import net.minecraft.network.protocol.game.ClientboundSetPlayerInventoryPacket;
import net.minecraft.network.protocol.game.ClientboundTakeItemEntityPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClickPacket;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSetCarriedItemPacket;
import net.minecraft.network.protocol.game.ServerboundUseItemOnPacket;
import net.minecraft.world.entity.item.ItemEntity;

public class tw_
implements MinecraftAccess {
    public int a = -1;
    private int b = Integer.MIN_VALUE;
    public final Timer c = new Timer();
    public static boolean d;
    private static final long e;
    private static final Map h;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fW fW2) {
        int n;
        ServerboundContainerClickPacket serverboundContainerClickPacket;
        long l;
        block105: {
            block103: {
                boolean bl;
                boolean bl2;
                boolean bl3;
                Packet packet;
                block99: {
                    int n10;
                    ServerboundUseItemOnPacket serverboundUseItemOnPacket;
                    block102: {
                        block101: {
                            block100: {
                                long l10;
                                long l11;
                                long l12;
                                block98: {
                                    ServerboundMovePlayerPacket serverboundMovePlayerPacket;
                                    block96: {
                                        ServerboundPlayerActionPacket serverboundPlayerActionPacket;
                                        block97: {
                                            boolean bl4;
                                            block92: {
                                                int n11;
                                                block95: {
                                                    block104: {
                                                        block94: {
                                                            boolean bl5;
                                                            boolean bl6;
                                                            long l13;
                                                            block93: {
                                                                long l14;
                                                                long l15 = l14 = e ^ 0x1A054D355D94L;
                                                                long l16 = l15 ^ 0x43778FCF3417L;
                                                                l13 = l15 ^ 0x1CB8315A476DL;
                                                                l = l15 ^ 0x1C1354BD1A5BL;
                                                                l12 = l15 ^ 0x15B025B332CL;
                                                                l11 = l15 ^ 0x45B1A11D5111L;
                                                                l10 = l15 ^ 0x37A211FBB255L;
                                                                int[] nArray = tr_.b();
                                                                try {
                                                                    Object[] objectArray = new Object[1];
                                                                    objectArray[0] = l16;
                                                                    if (!r1.a(objectArray)) {
                                                                        return;
                                                                    }
                                                                }
                                                                catch (RuntimeException runtimeException) {
                                                                    throw new RuntimeException(runtimeException);
                                                                }
                                                                packet = fW2.c;
                                                                try {
                                                                    if (!(packet instanceof ServerboundSetCarriedItemPacket)) break block92;
                                                                }
                                                                catch (RuntimeException runtimeException) {
                                                                    throw new RuntimeException(runtimeException);
                                                                }
                                                                ServerboundSetCarriedItemPacket serverboundSetCarriedItemPacket = (ServerboundSetCarriedItemPacket)packet;
                                                                try {
                                                                    this.a = serverboundSetCarriedItemPacket.getSlot();
                                                                }
                                                                catch (RuntimeException runtimeException) {
                                                                    try {
                                                                        throw new RuntimeException(runtimeException);
                                                                    }
                                                                    catch (RuntimeException runtimeException2) {
                                                                        throw new RuntimeException(runtimeException2);
                                                                    }
                                                                }
                                                                {
                                                                    if (tw_.l.gameMode == null) break block93;
                                                                }
                                                                ((ClientPlayerInteractionManagerAccessor)((Object)tw_.l.gameMode)).setCarriedIndex(serverboundSetCarriedItemPacket.getSlot());
                                                            }
                                                            this.c.a(new Object[0]);
                                                            Object[] objectArray = new Object[2];
                                                            objectArray[1] = this.a;
                                                            objectArray[0] = l13;
                                                            tB.h(objectArray);
                                                            try {
                                                                bl6 = tB.b;
                                                            }
                                                            catch (RuntimeException runtimeException) {
                                                                try {
                                                                    throw new RuntimeException(runtimeException);
                                                                }
                                                                catch (RuntimeException runtimeException3) {
                                                                    try {
                                                                        throw new RuntimeException(runtimeException3);
                                                                    }
                                                                    catch (RuntimeException runtimeException4) {
                                                                        try {
                                                                            throw new RuntimeException(runtimeException4);
                                                                        }
                                                                        catch (RuntimeException runtimeException5) {
                                                                            throw new RuntimeException(runtimeException5);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            {
                                                                if (bl6) break block94;
                                                                bl5 = tB.c;
                                                            }
                                                            if (!bl5) break block104;
                                                        }
                                                        Object[] objectArray = new Object[3];
                                                        objectArray[2] = l;
                                                        objectArray[1] = new Object[0];
                                                        objectArray[0] = "[Pkt @" + tw_.l.player.tickCount + "] UpdateSelectedSlot -> " + this.a;
                                                        ChatUtility.c(objectArray);
                                                    }
                                                    try {
                                                        try {
                                                            if (!d) break block95;
                                                        }
                                                        catch (RuntimeException runtimeException) {
                                                            throw new RuntimeException(runtimeException);
                                                        }
                                                        Object[] objectArray = new Object[3];
                                                        objectArray[2] = l;
                                                        objectArray[1] = new Object[0];
                                                        objectArray[0] = "[Inv @" + tw_.l.player.tickCount + "] Updated Slot: " + this.a;
                                                        ChatUtility.c(objectArray);
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw new RuntimeException(runtimeException);
                                                    }
                                                }
                                                try {
                                                    try {
                                                        if (!tB.a) return;
                                                    }
                                                    catch (RuntimeException runtimeException) {
                                                        throw new RuntimeException(runtimeException);
                                                    }
                                                    n11 = tw_.l.player.tickCount;
                                                }
                                                catch (RuntimeException runtimeException) {
                                                    throw new RuntimeException(runtimeException);
                                                }
                                                Object[] objectArray = new Object[3];
                                                objectArray[2] = l;
                                                objectArray[1] = new Object[0];
                                                objectArray[0] = "[Swap @" + n11 + "] Updated Slot: " + this.a;
                                                ChatUtility.c(objectArray);
                                                new RuntimeException().printStackTrace();
                                                return;
                                            }
                                            packet = fW2.c;
                                            try {
                                                if (!(packet instanceof ServerboundPlayerActionPacket)) break block96;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                throw new RuntimeException(runtimeException);
                                            }
                                            serverboundPlayerActionPacket = (ServerboundPlayerActionPacket)packet;
                                            try {
                                                bl4 = tB.b;
                                            }
                                            catch (RuntimeException runtimeException) {
                                                try {
                                                    throw new RuntimeException(runtimeException);
                                                }
                                                catch (RuntimeException runtimeException6) {
                                                    try {
                                                        throw new RuntimeException(runtimeException6);
                                                    }
                                                    catch (RuntimeException runtimeException7) {
                                                        try {
                                                            throw new RuntimeException(runtimeException7);
                                                        }
                                                        catch (RuntimeException runtimeException8) {
                                                            throw new RuntimeException(runtimeException8);
                                                        }
                                                    }
                                                }
                                            }
                                            {
                                                if (bl4) break block97;
                                                if (!tB.c) return;
                                            }
                                        }
                                        int n12 = this.a;
                                        String string = serverboundPlayerActionPacket.getPos().toShortString();
                                        String string2 = serverboundPlayerActionPacket.getAction().name();
                                        int n13 = tw_.l.player.tickCount;
                                        Object[] objectArray = new Object[3];
                                        objectArray[2] = l;
                                        objectArray[1] = new Object[0];
                                        objectArray[0] = "[Pkt @" + n13 + "] PlayerAction " + string2 + " @ " + string + " lastSlot=" + n12;
                                        ChatUtility.c(objectArray);
                                        return;
                                    }
                                    packet = fW2.c;
                                    try {
                                        if (!(packet instanceof ServerboundMovePlayerPacket)) break block98;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        throw new RuntimeException(runtimeException);
                                    }
                                    ServerboundMovePlayerPacket serverboundMovePlayerPacket2 = (ServerboundMovePlayerPacket)packet;
                                    try {
                                        serverboundMovePlayerPacket = serverboundMovePlayerPacket2;
                                    }
                                    catch (RuntimeException runtimeException) {
                                        try {
                                            throw new RuntimeException(runtimeException);
                                        }
                                        catch (RuntimeException runtimeException9) {
                                            throw new RuntimeException(runtimeException9);
                                        }
                                    }
                                    {
                                        if (!(serverboundMovePlayerPacket.getXRot(0.0f) > 100.0f)) return;
                                    }
                                    ((PlayerMoveC2SPacketAccessor)((Object)serverboundMovePlayerPacket2)).setYRot(serverboundMovePlayerPacket2.getYRot(tw_.l.player.getYRot()) + 3.6E7f);
                                    ((PlayerMoveC2SPacketAccessor)((Object)serverboundMovePlayerPacket2)).setXRot(tw_.l.player.getXRot());
                                    return;
                                }
                                packet = fW2.c;
                                try {
                                    if (!(packet instanceof ServerboundUseItemOnPacket)) break block99;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw new RuntimeException(runtimeException);
                                }
                                serverboundUseItemOnPacket = (ServerboundUseItemOnPacket)packet;
                                try {
                                    if (!tD.a) break block100;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw new RuntimeException(runtimeException);
                                }
                                Object[] objectArray = new Object[2];
                                objectArray[1] = serverboundUseItemOnPacket.getHand();
                                objectArray[0] = l12;
                                Object[] objectArray2 = new Object[2];
                                objectArray2[1] = tD.a(objectArray);
                                objectArray2[0] = l11;
                                String string = tD.d(objectArray2);
                                String string3 = String.valueOf((Object)serverboundUseItemOnPacket.getHand());
                                String string4 = serverboundUseItemOnPacket.getHitResult().getBlockPos().toShortString();
                                Object[] objectArray3 = new Object[3];
                                objectArray3[2] = l10;
                                objectArray3[1] = "pos=" + string4 + " hand=" + string3 + " serverWillUse=" + string;
                                objectArray3[0] = "SEND UseItemOn";
                                tD.d(objectArray3);
                            }
                            try {
                                try {
                                    if (tB.b) break block101;
                                }
                                catch (RuntimeException runtimeException) {
                                    throw new RuntimeException(runtimeException);
                                }
                            }
                            catch (RuntimeException runtimeException) {
                                try {
                                    throw new RuntimeException(runtimeException);
                                }
                                catch (RuntimeException runtimeException10) {
                                    try {
                                        throw new RuntimeException(runtimeException10);
                                    }
                                    catch (RuntimeException runtimeException11) {
                                        throw new RuntimeException(runtimeException11);
                                    }
                                }
                            }
                            {
                                boolean bl7 = tB.c;
                                if (!bl7) break block102;
                            }
                        }
                        int n14 = this.a;
                        String string = String.valueOf(serverboundUseItemOnPacket.getHitResult().getDirection());
                        String string5 = serverboundUseItemOnPacket.getHitResult().getBlockPos().toShortString();
                        int n15 = tw_.l.player.tickCount;
                        Object[] objectArray = new Object[3];
                        objectArray[2] = l;
                        objectArray[1] = new Object[0];
                        objectArray[0] = "[Pkt @" + n15 + "] InteractBlock pos=" + string5 + " side=" + string + " lastSlot=" + n14;
                        ChatUtility.c(objectArray);
                    }
                    try {
                        try {
                            if (!d) return;
                        }
                        catch (RuntimeException runtimeException) {
                            throw new RuntimeException(runtimeException);
                        }
                        n10 = tw_.l.player.tickCount;
                    }
                    catch (RuntimeException runtimeException) {
                        throw new RuntimeException(runtimeException);
                    }
                    String string = serverboundUseItemOnPacket.getHitResult().getBlockPos().toShortString();
                    int n16 = this.a;
                    int n17 = n10;
                    Object[] objectArray = new Object[3];
                    objectArray[2] = l;
                    objectArray[1] = new Object[0];
                    objectArray[0] = "[Inv.Placement @" + n17 + "] Last Slot: " + n16 + ", Position: " + string;
                    ChatUtility.c(objectArray);
                    return;
                }
                packet = fW2.c;
                try {
                    bl3 = packet instanceof ServerboundContainerClickPacket;
                }
                catch (RuntimeException runtimeException) {
                    throw new RuntimeException(runtimeException);
                }
                if (!bl3) return;
                serverboundContainerClickPacket = (ServerboundContainerClickPacket)packet;
                try {
                    bl2 = tB.b;
                }
                catch (RuntimeException runtimeException) {
                    try {
                        throw new RuntimeException(runtimeException);
                    }
                    catch (RuntimeException runtimeException12) {
                        try {
                            throw new RuntimeException(runtimeException12);
                        }
                        catch (RuntimeException runtimeException13) {
                            try {
                                throw new RuntimeException(runtimeException13);
                            }
                            catch (RuntimeException runtimeException14) {
                                throw new RuntimeException(runtimeException14);
                            }
                        }
                    }
                }
                {
                    if (bl2) break block103;
                    bl = tB.c;
                }
                if (!bl) break block105;
            }
            String string = String.valueOf((Object)serverboundContainerClickPacket.containerInput());
            byte by = serverboundContainerClickPacket.buttonNum();
            short s = serverboundContainerClickPacket.slotNum();
            int n18 = tw_.l.player.tickCount;
            Object[] objectArray = new Object[3];
            objectArray[2] = l;
            objectArray[1] = new Object[0];
            objectArray[0] = "[Pkt @" + n18 + "] ClickSlot slot=" + s + " button=" + by + " action=" + string;
            ChatUtility.c(objectArray);
            String string6 = String.valueOf((Object)serverboundContainerClickPacket.containerInput());
            byte by2 = serverboundContainerClickPacket.buttonNum();
            short s10 = serverboundContainerClickPacket.slotNum();
            new RuntimeException("ClickSlot trace: slot=" + s10 + " button=" + by2 + " action=" + string6).printStackTrace();
        }
        try {
            try {
                if (!d) return;
            }
            catch (RuntimeException runtimeException) {
                throw new RuntimeException(runtimeException);
            }
            n = tw_.l.player.tickCount;
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
        String string = String.valueOf((Object)serverboundContainerClickPacket.containerInput());
        byte by = serverboundContainerClickPacket.buttonNum();
        short s = serverboundContainerClickPacket.slotNum();
        int n19 = n;
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = new Object[0];
        objectArray[0] = "[Inv @" + n19 + "] Slot: " + s + " Button: " + by + ", Action: " + string;
        ChatUtility.c(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=1000)
    public void a(fV var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object[] v12 = new Object[0];
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
        Object[] v34 = new Object[0];
        Object[] v35 = new Object[0];
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object[] v39 = new Object[0];
        Object v4 = null;
        Object[] v40 = new Object[0];
        Object v41 = null;
        Object[] v42 = new Object[0];
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object[] v54 = new Object[0];
        Object[] v55 = new Object[0];
        Object[] v56 = new Object[0];
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object v6 = null;
        Object[] v60 = new Object[0];
        Object v61 = null;
        Object v62 = null;
        Object v63 = null;
        Object v64 = null;
        Object v65 = null;
        Object[] v66 = new Object[0];
        Object[] v67 = new Object[0];
        Object v68 = null;
        Object v69 = null;
        Object v7 = null;
        Object v70 = null;
        Object v71 = null;
        Object v72 = null;
        Object v73 = null;
        Object v74 = null;
        Object v75 = null;
        Object v76 = null;
        Object v77 = null;
        Object[] v78 = new Object[0];
        Object[] v79 = new Object[0];
        Object v8 = null;
        Object[] v80 = new Object[0];
        Object v81 = null;
        Object v82 = null;
        Object v83 = null;
        Object v84 = null;
        Object[] v85 = new Object[0];
        Object[] v86 = new Object[0];
        Object v87 = null;
        Object v88 = null;
        Object v89 = null;
        Object v9 = null;
        Object v90 = null;
        Object v91 = null;
        Object[] v92 = new Object[0];
        Object[] v93 = new Object[0];
        Object v94 = null;
        Object v95 = null;
        Object v96 = null;
        Object[] v97 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        Object var22_12 = null;
        Object var23_14 = null;
        Object var23_15 = null;
        Object var24_13 = null;
        Object var25_18 = null;
        Object var25_19 = null;
        Object var26_16 = null;
        Object var26_17 = null;
        Object var27_20 = null;
        Object var27_21 = null;
        Object var28_22 = null;
        Object var29_23 = null;
        long var2_2 = 0L;
        Object var30_24 = null;
        Object var31_25 = null;
        Object var32_26 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block157: {
            block155: {
                block159: {
                    block156: {
                        block154: {
                            block151: {
                                block153: {
                                    block152: {
                                        block150: {
                                            block147: {
                                                block158: {
                                                    block149: {
                                                        block148: {
                                                            v0 = var2_2 = tw_.e ^ 74843820174623L;
                                                            var4_3 = v0 ^ 5103773275500L;
                                                            var6_4 = v0 ^ 23982052610047L;
                                                            var8_5 = v0 ^ 32311805133980L;
                                                            var10_6 = v0 ^ 138036802078156L;
                                                            var12_7 = v0 ^ 72601973615312L;
                                                            var14_8 = v0 ^ 140489865413904L;
                                                            var16_9 = v0 ^ 36256060311061L;
                                                            var18_10 = v0 ^ 22137830613348L;
                                                            var20_11 = v0 ^ 66601691023312L;
                                                            var22_12 = tr_.b();
                                                            try {
                                                                v1 = new Object[1];
                                                                v1[0] = var8_5;
                                                                if (!r1.a(v1)) {
                                                                    return;
                                                                }
                                                            }
                                                            catch (RuntimeException v2) {
                                                                throw new RuntimeException(v2);
                                                            }
                                                            var24_13 = var1_1.c;
                                                            try {
                                                                if (!(var24_13 instanceof ClientboundTakeItemEntityPacket)) break block147;
                                                            }
                                                            catch (RuntimeException v3) {
                                                                throw new RuntimeException(v3);
                                                            }
                                                            var23_14 = (ClientboundTakeItemEntityPacket)var24_13;
                                                            try {
                                                                v4 = tB.b;
                                                            }
                                                            catch (RuntimeException v5) {
                                                                try {
                                                                    throw new RuntimeException(v5);
                                                                }
                                                                catch (RuntimeException v6) {
                                                                    try {
                                                                        throw new RuntimeException(v6);
                                                                    }
                                                                    catch (RuntimeException v7) {
                                                                        try {
                                                                            throw new RuntimeException(v7);
                                                                        }
                                                                        catch (RuntimeException v8) {
                                                                            throw new RuntimeException(v8);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            {
                                                                if (v4) break block148;
                                                                if (tB.c == false) return;
                                                            }
                                                        }
                                                        if (var23_14.getPlayerId() != tw_.l.player.getId()) return;
                                                        var24_13 = tw_.l.level.getEntity(var23_14.getItemId());
                                                        try {
                                                            if (!(var24_13 instanceof ItemEntity)) break block149;
                                                        }
                                                        catch (RuntimeException v9) {
                                                            throw new RuntimeException(v9);
                                                        }
                                                        var26_16 = (ItemEntity)var24_13;
                                                        v10 = var26_16.getItem().getHoverName().getString() + " x" + var26_16.getItem().getCount();
                                                        break block158;
                                                    }
                                                    v10 = "id=" + var23_14.getItemId();
                                                }
                                                var25_18 = v10;
                                                v11 = new Object[3];
                                                v11[0] = tw_.l.player.tickCount;
                                                v11[1] = var25_18;
                                                v11[2] = var23_14.getAmount();
                                                v12 = new Object[3];
                                                v12[2] = var12_7;
                                                v12[1] = new Object[0];
                                                v12[0] = "[PICKUP @%d] took %s (amount=%d) - watch following slot updates for landing slot".formatted(v11);
                                                ChatUtility.c(v12);
                                                this.b = tw_.l.player.tickCount + 3;
                                                return;
                                            }
                                            try {
                                                v13 = var1_1.c instanceof ClientboundSetHeldSlotPacket;
                                            }
                                            catch (RuntimeException v14) {
                                                throw new RuntimeException(v14);
                                            }
                                            try {
                                                if (v13) {
                                                }
                                                // pseudo: GOTO lbl140
                                            }
                                            catch (RuntimeException v15) {
                                                try {
                                                    throw new RuntimeException(v15);
                                                }
                                                catch (RuntimeException v16) {
                                                    try {
                                                        throw new RuntimeException(v16);
                                                    }
                                                    catch (RuntimeException v17) {
                                                        try {
                                                            throw new RuntimeException(v17);
                                                        }
                                                        catch (RuntimeException v18) {
                                                            throw new RuntimeException(v18);
                                                        }
                                                    }
                                                }
                                            }
                                            {
                                                this.a = ((ClientboundSetHeldSlotPacket)var1_1.c).slot();
                                                ((ClientPlayerInteractionManagerAccessor)tw_.l.gameMode).setCarriedIndex(this.a);
                                                if (tB.b) break block150;
                                            }
                                            if (tB.c == false) return;
                                        }
                                        v19 = new Object[3];
                                        v19[2] = var12_7;
                                        v19[1] = new Object[0];
                                        v19[0] = "[S2C @%d] SetHeldSlot -> %d".formatted(new Object[]{tw_.l.player.tickCount, this.a});
                                        ChatUtility.c(v19);
                                        try {
                                            return;
lbl140:
                                            // 1 sources

                                            v20 = var1_1.c;
                                        }
                                        catch (RuntimeException v21) {
                                            throw new RuntimeException(v21);
                                        }
                                        var27_20 = v20;
                                        try {
                                            if (!(var27_20 instanceof ClientboundContainerSetSlotPacket)) break block151;
                                        }
                                        catch (RuntimeException v22) {
                                            throw new RuntimeException(v22);
                                        }
                                        var23_15 = (ClientboundContainerSetSlotPacket)var27_20;
                                        try {
                                            v23 = var23_15.getContainerId();
                                        }
                                        catch (RuntimeException v24) {
                                            try {
                                                throw new RuntimeException(v24);
                                            }
                                            catch (RuntimeException v25) {
                                                try {
                                                    throw new RuntimeException(v25);
                                                }
                                                catch (RuntimeException v26) {
                                                    try {
                                                        throw new RuntimeException(v26);
                                                    }
                                                    catch (RuntimeException v27) {
                                                        try {
                                                            throw new RuntimeException(v27);
                                                        }
                                                        catch (RuntimeException v28) {
                                                            try {
                                                                throw new RuntimeException(v28);
                                                            }
                                                            catch (RuntimeException v29) {
                                                                throw new RuntimeException(v29);
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        {
                                            if (v23 != tw_.l.player.inventoryMenu.containerId) break block151;
                                            v30 = tB.b;
                                        }
                                        if (v30 || tB.c) {
                                            try {
                                                v31 = tw_.l.player.tickCount <= this.b ? " [PICKUP-LAND]" : "";
                                            }
                                            catch (RuntimeException v32) {
                                                throw new RuntimeException(v32);
                                            }
                                            var27_20 = v31;
                                            v33 = new Object[8];
                                            v33[0] = tw_.l.player.tickCount;
                                            v33[1] = var23_15.getContainerId();
                                            v33[2] = var23_15.getSlot();
                                            v33[3] = var23_15.getItem().getHoverName().getString();
                                            v33[4] = var23_15.getItem().getCount();
                                            v33[5] = var23_15.getStateId();
                                            v33[6] = tw_.l.player.getMainHandItem().getHoverName().getString();
                                            v33[7] = var27_20;
                                            v34 = new Object[3];
                                            v34[2] = var12_7;
                                            v34[1] = new Object[0];
                                            v34[0] = "[S2C @%d] ScreenHandlerSlotUpdate syncId=%d slot=%d item=%s count=%d rev=%d mainHand=%s%s".formatted(v33);
                                            ChatUtility.c(v34);
                                        }
                                        v35 = new Object[3];
                                        v35[2] = var23_15.getItem();
                                        v35[1] = var23_15.getSlot();
                                        v35[0] = var14_8;
                                        try {
                                            try {
                                                if (!tz_.b(v35)) break block152;
                                            }
                                            catch (RuntimeException v36) {
                                                throw new RuntimeException(v36);
                                            }
                                        }
                                        catch (RuntimeException v37) {
                                            try {
                                                throw new RuntimeException(v37);
                                            }
                                            catch (RuntimeException v38) {
                                                throw new RuntimeException(v38);
                                            }
                                        }
                                        {
                                            var1_1.a(new Object[0]);
                                            if (tB.b) { /* pseudo: GOTO lbl259 */ }
                                        }
                                        try {
                                            if (tB.c == false) return;
lbl259:
                                            // 2 sources

                                            v39 = new Object[2];
                                            v39[0] = tw_.l.player.tickCount;
                                            v39[1] = tw_.l.player.getMainHandItem().getHoverName().getString();
                                            v40 = new Object[3];
                                            v40[2] = var12_7;
                                            v40[1] = new Object[0];
                                            v40[0] = "[S2C @%d] -> CANCELLED by SilentQueue, mainHand still=%s".formatted(v39);
                                            ChatUtility.c(v40);
                                            return;
                                        }
                                        catch (RuntimeException v41) {
                                            throw new RuntimeException(v41);
                                        }
                                    }
                                    v42 = new Object[2];
                                    v42[1] = var4_3;
                                    v42[0] = var23_15.getSlot();
                                    var27_21 = tB.b(v42);
                                    v43 = new Object[3];
                                    v43[2] = var23_15.getItem();
                                    v43[1] = var16_9;
                                    v43[0] = var23_15.getSlot();
                                    var28_22 = tB.a(v43);
                                    try {
                                        v44 = var27_21;
                                    }
                                    catch (RuntimeException v45) {
                                        try {
                                            throw new RuntimeException(v45);
                                        }
                                        catch (RuntimeException v46) {
                                            try {
                                                throw new RuntimeException(v46);
                                            }
                                            catch (RuntimeException v47) {
                                                throw new RuntimeException(v47);
                                            }
                                        }
                                    }
                                    {
                                        if (v44 && !var28_22) break block153;
                                    }
                                    try {
                                        try {
                                            if (var27_21) break block153;
                                        }
                                        catch (RuntimeException v48) {
                                            throw new RuntimeException(v48);
                                        }
                                    }
                                    catch (RuntimeException v49) {
                                        try {
                                            throw new RuntimeException(v49);
                                        }
                                        catch (RuntimeException v50) {
                                            try {
                                                throw new RuntimeException(v50);
                                            }
                                            catch (RuntimeException v51) {
                                                try {
                                                    throw new RuntimeException(v51);
                                                }
                                                catch (RuntimeException v52) {
                                                    try {
                                                        throw new RuntimeException(v52);
                                                    }
                                                    catch (RuntimeException v53) {
                                                        throw new RuntimeException(v53);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    {
                                        v54 = new Object[1];
                                        v54[0] = var10_6;
                                    }
                                    if (tB.c(v54) && tB.a) {
                                        v55 = new Object[3];
                                        v55[0] = tw_.l.player.tickCount;
                                        v55[1] = var23_15.getSlot();
                                        v55[2] = var23_15.getItem().getHoverName().getString();
                                        v56 = new Object[3];
                                        v56[2] = new Object[0];
                                        v56[1] = var20_11;
                                        v56[0] = "[Swap @%d] Unexpected slot update: slot %d = %s (not in expected queue)".formatted(v55);
                                        ChatUtility.f(v56);
                                    }
                                }
                                try {
                                    try {
                                        if (tw_.d == false) return;
                                    }
                                    catch (RuntimeException v57) {
                                        throw new RuntimeException(v57);
                                    }
                                    v58 = tw_.l.player.tickCount;
                                }
                                catch (RuntimeException v59) {
                                    throw new RuntimeException(v59);
                                }
                                var29_23 = var23_15.getStateId();
                                var30_24 = var23_15.getItem().getHoverName().getString();
                                var31_25 = var23_15.getSlot();
                                var32_26 = v58;
                                v60 = new Object[3];
                                v60[2] = var12_7;
                                v60[1] = new Object[0];
                                v60[0] = "[Inv.Server @" + var32_26 + "] Slot: " + var31_25 + ", Stack: " + var30_24 + ", Revision: " + var29_23;
                                ChatUtility.c(v60);
                                return;
                            }
                            var27_20 = var1_1.c;
                            try {
                                if (!(var27_20 instanceof ClientboundContainerSetSlotPacket)) break block154;
                            }
                            catch (RuntimeException v61) {
                                throw new RuntimeException(v61);
                            }
                            var24_13 = (ClientboundContainerSetSlotPacket)var27_20;
                            try {
                                v62 = var24_13.getContainerId();
                            }
                            catch (RuntimeException v63) {
                                try {
                                    throw new RuntimeException(v63);
                                }
                                catch (RuntimeException v64) {
                                    try {
                                        throw new RuntimeException(v64);
                                    }
                                    catch (RuntimeException v65) {
                                        throw new RuntimeException(v65);
                                    }
                                }
                            }
                            {
                                if (v62 == tw_.l.player.inventoryMenu.containerId) break block154;
                                if (tB.b) { /* pseudo: GOTO lbl422 */ }
                            }
                            try {
                                if (tB.c == false) return;
lbl422:
                                // 2 sources

                                v66 = new Object[6];
                                v66[0] = tw_.l.player.tickCount;
                                v66[1] = var24_13.getContainerId();
                                v66[2] = tw_.l.player.inventoryMenu.containerId;
                                v66[3] = var24_13.getSlot();
                                v66[4] = var24_13.getItem().getHoverName().getString();
                                v66[5] = var24_13.getItem().getCount();
                                v67 = new Object[3];
                                v67[2] = new Object[0];
                                v67[1] = var20_11;
                                v67[0] = "[S2C @%d] ScreenHandlerSlotUpdate WRONG_SYNCID syncId=%d (expected=%d) slot=%d item=%s count=%d".formatted(v66);
                                ChatUtility.f(v67);
                                return;
                            }
                            catch (RuntimeException v68) {
                                throw new RuntimeException(v68);
                            }
                        }
                        var27_20 = var1_1.c;
                        try {
                            if (!(var27_20 instanceof ClientboundSetPlayerInventoryPacket)) break block155;
                        }
                        catch (RuntimeException v69) {
                            throw new RuntimeException(v69);
                        }
                        var25_19 = (ClientboundSetPlayerInventoryPacket)var27_20;
                        try {
                            v70 = tB.b;
                        }
                        catch (RuntimeException v71) {
                            try {
                                throw new RuntimeException(v71);
                            }
                            catch (RuntimeException v72) {
                                try {
                                    throw new RuntimeException(v72);
                                }
                                catch (RuntimeException v73) {
                                    try {
                                        throw new RuntimeException(v73);
                                    }
                                    catch (RuntimeException v74) {
                                        throw new RuntimeException(v74);
                                    }
                                }
                            }
                        }
                        {
                            if (v70) break block156;
                            v75 = tB.c;
                        }
                        if (!v75) break block159;
                    }
                    try {
                        v76 = tw_.l.player.tickCount <= this.b ? " [PICKUP-LAND]" : "";
                    }
                    catch (RuntimeException v77) {
                        throw new RuntimeException(v77);
                    }
                    var27_20 = v76;
                    v78 = new Object[6];
                    v78[0] = tw_.l.player.tickCount;
                    v78[1] = var25_19.slot();
                    v78[2] = var25_19.contents().getHoverName().getString();
                    v78[3] = var25_19.contents().getCount();
                    v78[4] = tw_.l.player.getMainHandItem().getHoverName().getString();
                    v78[5] = var27_20;
                    v79 = new Object[3];
                    v79[2] = new Object[0];
                    v79[1] = var20_11;
                    v79[0] = "[S2C @%d] SetPlayerInventory slot=%d item=%s count=%d mainHand=%s (BYPASSES SilentQueue!)%s".formatted(v78);
                    ChatUtility.f(v79);
                }
                v80 = new Object[3];
                v80[2] = var25_19.contents();
                v80[1] = var25_19.slot();
                v80[0] = var6_4;
                try {
                    try {
                        if (tz_.d(v80) == false) return;
                    }
                    catch (RuntimeException v81) {
                        throw new RuntimeException(v81);
                    }
                    var1_1.a(new Object[0]);
                    v82 = tB.b;
                }
                catch (RuntimeException v83) {
                    throw new RuntimeException(v83);
                }
                try {
                    if (!v82) {
                    }
                    // pseudo: GOTO lbl554
                }
                catch (RuntimeException v84) {
                    throw new RuntimeException(v84);
                }
                try {
                    if (tB.c == false) return;
lbl554:
                    // 2 sources

                    v85 = new Object[2];
                    v85[0] = tw_.l.player.tickCount;
                    v85[1] = tw_.l.player.getMainHandItem().getHoverName().getString();
                    v86 = new Object[3];
                    v86[2] = var12_7;
                    v86[1] = new Object[0];
                    v86[0] = "[S2C @%d] -> SetPlayerInventory CANCELLED by SilentQueue, mainHand still=%s".formatted(v85);
                    ChatUtility.c(v86);
                    return;
                }
                catch (RuntimeException v87) {
                    throw new RuntimeException(v87);
                }
            }
            var27_20 = var1_1.c;
            try {
                v88 = var27_20 instanceof ClientboundContainerSetContentPacket;
            }
            catch (RuntimeException v89) {
                throw new RuntimeException(v89);
            }
            if (v88 == false) return;
            var26_17 = (ClientboundContainerSetContentPacket)var27_20;
            try {
                if (!tB.b) {
                }
                // pseudo: GOTO lbl597
            }
            catch (RuntimeException v90) {
                throw new RuntimeException(v90);
            }
            try {
                try {
                    if (!tB.c) break block157;
                }
                catch (RuntimeException v91) {
                    throw new RuntimeException(v91);
                }
lbl597:
                // 2 sources

                v92 = new Object[3];
                v92[0] = tw_.l.player.tickCount;
                v92[1] = var26_17.containerId();
                v92[2] = var26_17.items().size();
                v93 = new Object[3];
                v93[2] = new Object[0];
                v93[1] = var20_11;
                v93[0] = "[S2C @%d] InventoryS2CPacket syncId=%d stacks=%d".formatted(v92);
                ChatUtility.f(v93);
            }
            catch (RuntimeException v94) {
                throw new RuntimeException(v94);
            }
        }
        try {
            v95 = var26_17.containerId();
        }
        catch (RuntimeException v96) {
            throw new RuntimeException(v96);
        }
        if (v95 != 0) return;
        v97 = new Object[2];
        v97[1] = var26_17.items();
        v97[0] = var18_10;
        tz_.d(v97);
    }

    @EventHandler(priority=-10000)
    public void a(gH gH2) {
        long l;
        long l10 = l = e ^ 0x45F7F676B4FCL;
        long l11 = l10 ^ 0x1C85348CDD7FL;
        long l12 = l10 ^ 0x680C246AE3E6L;
        long l13 = l10 ^ 0x64CFC50FF435L;
        long l14 = l10 ^ 0x127E4A4EE3B8L;
        try {
            if (gH2.b != a__.Sequential) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l11;
            if (!r1.a(objectArray)) {
                return;
            }
        }
        catch (RuntimeException runtimeException) {
            throw new RuntimeException(runtimeException);
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        tB.g(objectArray);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l13;
        tB.d(objectArray2);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l14;
        tD.f(objectArray3);
    }

    static {
        e = 5771403503003L;
        h = new HashMap(13);
        d = false;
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

