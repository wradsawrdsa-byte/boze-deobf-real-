/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ChatUtility;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.ct_;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.fV;
import dev.boze.client.r1;
import dev.boze.client.tr_;
import dev.boze.client.tt_;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundSoundEntityPacket;
import net.minecraft.network.protocol.game.ClientboundSoundPacket;
import net.minecraft.network.protocol.game.ServerboundPlayerCommandPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class na_
extends Module {
    public static final na_ x;
    private static final int y;
    private boolean z;
    private int A;
    private int B;
    private final Timer C;
    private static final long D;
    private static final Map G;

    public na_() {
        long l = D ^ 0x2BF9AE761715L;
        long l10 = l ^ 0x3FF27F0FC7E0L;
        super("FakeFly", "Glide with the Elytra in your inventory instead of on your chest\nTake off normally with the Elytra on, this takes it off and keeps the glide alive\nDo NOT eat or use items while this is active\n", ModuleCategory.Movement, l10);
        this.z = false;
        this.A = 0;
        this.B = 0;
        this.C = new Timer();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        Object object;
        block15: {
            long l = (Long)objectArray[0];
            long l10 = (l = D ^ l) ^ 0x2A9039E0A9D4L;
            CallSite callSite = StringDecryptor.a("r", (long)7179571982750452818L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)7157226928179661518L, (long)l);
            if (callSite != null) {
                try {
                    if (object == false) break block15;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = na_.x.z;
            }
            CallSite callSite2 = callSite;
            if (l >= 0L) {
                if (callSite2 != null) {
                    try {
                        if (object == false) break block15;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l10;
                    object = r1.a(objectArray2);
                }
                callSite2 = callSite;
            }
            if (callSite2 == null) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.z = false;
        this.A = 0;
        this.B = 0;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = 0L;
        this.C.b(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block5: {
            na_ na_2;
            long l = D ^ 0x174DA6B210B9L;
            long l10 = l ^ 0x261A0C187769L;
            String string = ct_.b();
            try {
                na_2 = this;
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
                if (!na_2.z) break block5;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.a(objectArray);
        }
        this.z = false;
        this.A = 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(PrePlayerTickEvent prePlayerTickEvent) {
        int n;
        LocalPlayer localPlayer;
        long l;
        block60: {
            boolean bl;
            long l10;
            block59: {
                boolean bl2;
                block58: {
                    long l11;
                    long l12;
                    block57: {
                        na_ na_2;
                        boolean bl3;
                        boolean bl4;
                        int n10;
                        long l13;
                        long l14 = l13 = D ^ 0x591AFF633E74L;
                        long l15 = l14 ^ 0x669B7C2FE355L;
                        l12 = l14 ^ 0x77194636438L;
                        l10 = l14 ^ 0xE47168ABF6L;
                        l11 = l14 ^ 0x3C608E6DB2C5L;
                        l = l14 ^ 0x60E2D4FAD128L;
                        String string = ct_.b();
                        try {
                            n10 = this.B--;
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
                            if (n10 > 0) {
                                // empty if block
                            }
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l15;
                        try {
                            if (!r1.a(objectArray)) {
                                this.z = false;
                                this.A = 0;
                                return;
                            }
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        localPlayer = na_.l.player;
                        bl = localPlayer.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
                        bl2 = localPlayer.isFallFlying();
                        try {
                            bl4 = this.z;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException3) {
                                try {
                                    throw new RuntimeException(matchException3);
                                }
                                catch (MatchException matchException4) {
                                    throw new RuntimeException(matchException4);
                                }
                            }
                        }
                        {
                            if (bl4) break block57;
                            if (!bl2) return;
                        }
                        try {
                            try {
                                if (!bl) return;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = localPlayer;
                            objectArray2[0] = l12;
                            bl3 = na_.c(objectArray2);
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        try {
                            try {
                                if (!bl3) return;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException5) {
                                throw new RuntimeException(matchException5);
                            }
                        }
                        {
                            na_2 = this;
                        }
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l10;
                        try {
                            if (!na_2.b(objectArray3)) return;
                            this.z = true;
                            this.A = 0;
                            na_ na_3 = this;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        na_3.B = 2;
                        return;
                    }
                    Object[] objectArray = new Object[2];
                    objectArray[1] = localPlayer;
                    objectArray[0] = l12;
                    try {
                        try {
                            if (na_.c(objectArray)) break block58;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        Object[] objectArray4 = new Object[2];
                        objectArray4[1] = localPlayer;
                        objectArray4[0] = l11;
                        this.c(objectArray4);
                        return;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                try {
                    try {
                        if (!bl2) break block59;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException6) {
                        try {
                            throw new RuntimeException(matchException6);
                        }
                        catch (MatchException matchException7) {
                            throw new RuntimeException(matchException7);
                        }
                    }
                }
                {
                    this.A = 0;
                    if (!bl) return;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                this.b(objectArray);
                return;
            }
            try {
                try {
                    if (!bl) break block60;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException8) {
                    try {
                        throw new RuntimeException(matchException8);
                    }
                    catch (MatchException matchException9) {
                        throw new RuntimeException(matchException9);
                    }
                }
            }
            {
                this.A = this.A + 1;
                if (this.A < 2) return;
            }
            this.A = 0;
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            this.b(objectArray);
            return;
        }
        try {
            this.A = 0;
            n = this.B;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (n > 0) {
            return;
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = localPlayer;
        this.b(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b(Object[] objectArray) {
        CallSite callSite;
        LocalPlayer localPlayer = (LocalPlayer)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = D ^ l;
        long l11 = l10 ^ 0x20FD6666EE39L;
        long l12 = l10 ^ 0x7DA49262C313L;
        long l13 = l10 ^ 0x3266AEE8E7AL;
        long l14 = l10 ^ 0x26705CBE2547L;
        long l15 = l10 ^ 0x56E1C7DC98D1L;
        long l16 = l10 ^ 0x3F5C1479A5E4L;
        long l17 = l10 ^ 0x3B81377BA779L;
        CallSite callSite2 = StringDecryptor.a("r", (long)-1643046916146624830L, (long)l);
        if (localPlayer.containerMenu != localPlayer.inventoryMenu) {
            return;
        }
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l17;
        Object object = callSite = StringDecryptor.a("r", (Object)objectArray2, (long)-1564853474897032817L, (long)l);
        if (callSite2 != null) {
            block10: {
                try {
                    if (object != -1) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = new Object[0];
                objectArray3[2] = "No elytra in inventory, disabling";
                objectArray3[1] = StringDecryptor.a("\u00fd", (Object)this, (long)-1704844497762371017L, (long)l);
                objectArray3[0] = l16;
                ChatUtility.g(objectArray3);
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l11;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-1546701758583080653L, (long)l);
                return;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = (int)callSite;
            objectArray5[0] = l14;
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = y;
            objectArray6[0] = l15;
            tt_.a(new Object[0]).b(objectArray5).e(objectArray6);
            object = localPlayer.getItemBySlot(EquipmentSlot.CHEST).is(Items.ELYTRA);
        }
        if (object == false) {
            return;
        }
        localPlayer.connection.send(new ServerboundPlayerCommandPacket(localPlayer, ServerboundPlayerCommandPacket.Action.START_FALL_FLYING));
        localPlayer.startFallFlying();
        this.B = 2;
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = l13;
        objectArray7[0] = y;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = (int)callSite;
        objectArray8[0] = l12;
        tt_.a(new Object[0]).d(objectArray7).b(objectArray8);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        block10: {
            long l = (Long)objectArray[0];
            LocalPlayer localPlayer = (LocalPlayer)objectArray[1];
            l = D ^ l;
            this.z = false;
            CallSite callSite = StringDecryptor.a("r", (long)-8439775342615272145L, (long)l);
            this.A = 0;
            boolean bl = localPlayer.onGround();
            if (callSite != null) {
                try {
                    if (!bl) break block10;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                LocalPlayer localPlayer2 = localPlayer;
                bl = localPlayer2.isFallFlying();
            }
            if (bl) {
                localPlayer.stopFallFlying();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        boolean bl;
        boolean bl2;
        Packet packet;
        long l;
        block24: {
            boolean bl3;
            boolean bl4;
            long l10;
            long l11 = l10 = D ^ 0x1BF7FE26A91FL;
            long l12 = l11 ^ 0x24767D6A743EL;
            l = l11 ^ 0x42D10A5F06CEL;
            String string = ct_.b();
            try {
                bl4 = this.z;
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
                if (!bl4) return;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l12;
            if (!r1.a(objectArray)) {
                return;
            }
            packet = fV2.c;
            try {
                if (!(packet instanceof ClientboundSoundPacket)) break block24;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            ClientboundSoundPacket clientboundSoundPacket = (ClientboundSoundPacket)packet;
            try {
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = clientboundSoundPacket.getSound().value().location();
                objectArray2[0] = l;
                bl3 = na_.d(objectArray2);
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
            {
                if (!bl3) return;
            }
            try {
                double d = na_.l.player.distanceToSqr(clientboundSoundPacket.getX(), clientboundSoundPacket.getY(), clientboundSoundPacket.getZ()) - 9.0;
                if ((d == 0.0 ? 0 : (d < 0.0 ? -1 : 1)) >= 0) return;
                fV2.a(new Object[0]);
                return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }
        packet = fV2.c;
        try {
            bl2 = packet instanceof ClientboundSoundEntityPacket;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        if (!bl2) return;
        ClientboundSoundEntityPacket clientboundSoundEntityPacket = (ClientboundSoundEntityPacket)packet;
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = clientboundSoundEntityPacket.getSound().value().location();
            objectArray[0] = l;
            bl = na_.d(objectArray);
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
            if (!bl) return;
        }
        try {
            if (clientboundSoundEntityPacket.getId() != na_.l.player.getId()) return;
            fV2.a(new Object[0]);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Identifier identifier = (Identifier)objectArray[1];
        l = D ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-6215009996650330545L, (long)l);
        boolean bl = SoundEvents.ARMOR_EQUIP_ELYTRA.is(identifier);
        if (callSite == null) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        boolean bl2 = SoundEvents.ARMOR_EQUIP_GENERIC.is(identifier);
        if (bl2) return true;
        boolean bl3 = SoundEvents.ARMOR_EQUIP_DIAMOND.is(identifier);
        if (bl3) return true;
        boolean bl4 = SoundEvents.ARMOR_EQUIP_NETHERITE.is(identifier);
        if (bl4) return true;
        return false;
    }

    static {
        D = 109730035011897L;
        G = new HashMap(13);
        x = new na_();
        y = EquipmentSlot.CHEST.getIndex();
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

