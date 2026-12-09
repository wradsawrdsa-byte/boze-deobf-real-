/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fV;
import dev.boze.client.g1;
import dev.boze.client.r1;
import dev.boze.client.s_;
import it.unimi.dsi.fastutil.ints.Int2LongOpenHashMap;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundDamageEventPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;

public class s6
implements MinecraftAccess {
    private static final Identifier a;
    private static final Int2LongOpenHashMap b;
    private static final long c;
    private static final long d;

    public static boolean a(Object[] objectArray) {
        EnderMan enderMan = (EnderMan)objectArray[0];
        return enderMan.isCreepy();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean b(Object[] objectArray) {
        AttributeInstance attributeInstance;
        CallSite callSite;
        block14: {
            ZombifiedPiglin zombifiedPiglin;
            block12: {
                ZombifiedPiglin zombifiedPiglin2;
                block13: {
                    zombifiedPiglin2 = (ZombifiedPiglin)objectArray[0];
                    long l = (Long)objectArray[1];
                    l = c ^ l;
                    callSite = StringDecryptor.a("r", (long)3531735636830475428L, (long)l);
                    zombifiedPiglin = zombifiedPiglin2;
                    if (callSite == null) break block12;
                    if (!zombifiedPiglin.isAggressive()) break block13;
                    return true;
                }
                zombifiedPiglin = zombifiedPiglin2;
            }
            AttributeInstance attributeInstance2 = zombifiedPiglin.getAttribute(Attributes.MOVEMENT_SPEED);
            attributeInstance = attributeInstance2;
            if (callSite == null) break block14;
            if (attributeInstance == null) return false;
            attributeInstance = attributeInstance2;
        }
        boolean bl = attributeInstance.hasModifier(a);
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        boolean bl;
        long l;
        IronGolem ironGolem;
        block19: {
            long l10 = (Long)objectArray[0];
            ironGolem = (IronGolem)objectArray[1];
            l = (l10 = c ^ l10) ^ 0x1920A1ED1821L;
            CallSite callSite = StringDecryptor.a("r", (long)-7999456969592801957L, (long)l10);
            bl = ironGolem.isPlayerCreated();
            if (callSite != null) {
                try {
                    if (bl) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = ironGolem.isAggressive();
            }
            if (callSite == null) return bl;
            try {
                if (!bl) break block19;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = ironGolem.getId();
            objectArray2[0] = l;
            boolean bl2 = s6.e(objectArray2);
            if (bl2) {
                return true;
            }
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = ironGolem.getId();
        objectArray3[0] = l;
        bl = s6.e(objectArray3);
        return bl;
    }

    public static boolean d(Object[] objectArray) {
        Wolf wolf = (Wolf)objectArray[0];
        return wolf.isAngry();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean e(Object[] objectArray) {
        long l;
        block9: {
            CallSite callSite;
            block7: {
                long l10;
                block8: {
                    long l11 = (Long)objectArray[0];
                    int n = (Integer)objectArray[1];
                    l11 = c ^ l11;
                    l10 = b.get(n);
                    callSite = StringDecryptor.a("r", (long)9083313884895058857L, (long)l11);
                    long l12 = l10 - 0L;
                    l = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                    if (callSite == null) break block7;
                    if (l != false) break block8;
                    return false;
                }
                long l13 = System.currentTimeMillis() - l10 - d;
                l = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
            }
            if (callSite == null) return (boolean)l;
            if (l >= 0) break block9;
            l = 1;
            return (boolean)l;
        }
        l = 0;
        return (boolean)l;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public static void a(fV fV2) {
        Packet packet;
        long l = c ^ 0x36CCCD1A3EC0L;
        long l10 = l ^ 0x223FDB97040BL;
        String string = s_.b();
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            if (!r1.a(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        Object object = fV2.c;
        try {
            packet = object;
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
            if (!(packet instanceof ClientboundDamageEventPacket)) return;
        }
        ClientboundDamageEventPacket clientboundDamageEventPacket = (ClientboundDamageEventPacket)object;
        if (clientboundDamageEventPacket.entityId() != s6.l.player.getId()) return;
        object = s6.l.level.getEntity(clientboundDamageEventPacket.sourceCauseId());
        try {
            if (!(object instanceof IronGolem)) return;
            b.put(((Entity)object).getId(), System.currentTimeMillis());
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @EventHandler
    public static void a(g1 g12) {
        b.clear();
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 79981250344659L;
        long l = c ^ 0xC8208223712L;
        String string = "attacking";
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -1515870046447952750L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = Identifier.withDefaultNamespace(string);
                b = new Int2LongOpenHashMap();
                b.defaultReturnValue(0L);
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

