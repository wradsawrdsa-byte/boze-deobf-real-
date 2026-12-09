/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.authlib.GameProfile;
import dev.boze.client.StringDecryptor;
import dev.boze.client.nV;
import dev.boze.client.wu;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.ItemStack;

public class wv
extends wu {
    private static final long d = 115956254786290L;
    private static final Map g = new HashMap(13);

    public wv(ClientLevel clientLevel, GameProfile gameProfile) {
        long l = d ^ 0x743E0EC22FDAL;
        long l10 = l ^ 0x618949CB68B2L;
        super(l10, clientLevel, gameProfile);
    }

    @Override
    public ItemStack getItemBySlot(EquipmentSlot equipmentSlot) {
        return super.getItemBySlot(equipmentSlot);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void setHealth(float f) {
        long l = d ^ 0x307F8ED36A93L;
        long l10 = l ^ 0x188D419C1C4L;
        CallSite callSite = StringDecryptor.a("r", (long)3180202957694514649L, (long)l);
        if (callSite != false) {
            block6: {
                try {
                    if (!(f <= 0.0f)) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                this.a(objectArray);
                return;
            }
            super.setHealth(f);
        }
    }

    @Override
    public void remove(Entity.RemovalReason removalReason) {
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block13: {
            boolean bl;
            long l;
            block14: {
                block12: {
                    l = (Long)objectArray[0];
                    long l10 = (l = d ^ l) ^ 0x568377BF8B68L;
                    ClientboundEntityEventPacket clientboundEntityEventPacket = new ClientboundEntityEventPacket(this, 35);
                    CallSite callSite = StringDecryptor.a("r", (long)-5850305126252201923L, (long)l);
                    StringDecryptor.a("\u00fd", (Object)clientboundEntityEventPacket, (Object)wv.l.player.connection, (long)-5822219940104891221L, (long)l);
                    Object object = StringDecryptor.a("\u00fd", (Object)nV.x, (Object)new Object[0], (long)-5924251311051209643L, (long)l);
                    if (callSite == false) {
                        block11: {
                            try {
                                if (object == false) break block11;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l10;
                            objectArray2[0] = this;
                            StringDecryptor.a("\u00fd", (Object)nV.x, (Object)objectArray2, (long)-5926204009520092002L, (long)l);
                        }
                        super.setHealth(1.0f);
                        this.setAbsorptionAmount(8.0f);
                        this.removeAllEffects();
                        this.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 900, 1));
                        object = this.addEffect(new MobEffectInstance(MobEffects.ABSORPTION, 100, 1));
                    }
                    if (StringDecryptor.a("r", (long)-5812883791672609572L, (long)l) == false) break block13;
                    try {
                        if (callSite == false) break block12;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = false;
                    break block14;
                }
                bl = true;
            }
            StringDecryptor.a("r", (boolean)bl, (long)-5926260377450426366L, (long)l);
        }
    }
}

