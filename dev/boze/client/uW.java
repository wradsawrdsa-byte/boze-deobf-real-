/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Boze;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.PrePlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gC;
import dev.boze.client.gD;
import dev.boze.client.r1;
import dev.boze.client.uX;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundEntityEventPacket;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uW
implements MinecraftAccess {
    private static final Map a;
    public static HashMap b;
    public static HashMap c;
    private static final long d;
    private static final long e;
    private static final long f;

    public static void a(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        a.put(entity, System.currentTimeMillis());
    }

    public static void b(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        a.remove(entity);
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public static void a(PrePlayerTickEvent prePlayerTickEvent) {
        Object object;
        long l = d ^ 0x2546D2E89D00L;
        long l10 = l ^ 0x153621EE4EDL;
        uW.c(new Object[0]);
        Iterator<Object> iterator = uW.a(new Object[0]).iterator();
        String[] stringArray = uX.b();
        while (iterator.hasNext()) {
            Entity entity;
            block30: {
                LivingEntity livingEntity;
                LivingEntity livingEntity2;
                Entity entity2;
                entity = (Entity)iterator.next();
                try {
                    entity2 = entity;
                }
                catch (NullPointerException nullPointerException) {
                    try {
                        throw new RuntimeException(nullPointerException);
                    }
                    catch (NullPointerException nullPointerException2) {
                        throw new RuntimeException(nullPointerException2);
                    }
                }
                {
                    if (!(entity2 instanceof LivingEntity)) continue;
                }
                object = (LivingEntity)entity;
                try {
                    livingEntity2 = object;
                }
                catch (NullPointerException nullPointerException) {
                    try {
                        throw new RuntimeException(nullPointerException);
                    }
                    catch (NullPointerException nullPointerException3) {
                        try {
                            throw new RuntimeException(nullPointerException3);
                        }
                        catch (NullPointerException nullPointerException4) {
                            try {
                                throw new RuntimeException(nullPointerException4);
                            }
                            catch (NullPointerException nullPointerException5) {
                                throw new RuntimeException(nullPointerException5);
                            }
                        }
                    }
                }
                {
                    if (livingEntity2.getHealth() <= 0.0f) break block30;
                    livingEntity = object;
                }
                if (!livingEntity.isDeadOrDying()) continue;
            }
            Boze.d.post(new gC(entity));
            uW.b(new Object[]{entity});
        }
        iterator = Minecraft.getInstance().level.players().iterator();
        while (true) {
            Player player;
            block31: {
                boolean bl;
                float f;
                if (!iterator.hasNext()) {
                    return;
                }
                player = (Player)iterator.next();
                try {
                    float f5 = player.getHealth() - 0.0f;
                    f = f5 == 0.0f ? 0 : (f5 < 0.0f ? -1 : 1);
                }
                catch (NullPointerException nullPointerException) {
                    try {
                        throw new RuntimeException(nullPointerException);
                    }
                    catch (NullPointerException nullPointerException6) {
                        try {
                            throw new RuntimeException(nullPointerException6);
                        }
                        catch (NullPointerException nullPointerException7) {
                            try {
                                throw new RuntimeException(nullPointerException7);
                            }
                            catch (NullPointerException nullPointerException8) {
                                throw new RuntimeException(nullPointerException8);
                            }
                        }
                    }
                }
                {
                    if (f <= 0) break block31;
                    bl = player.isDeadOrDying();
                }
                if (!bl) continue;
            }
            if (!b.containsKey(player.getScoreboardName())) continue;
            object = new gD(l10, player, -((Integer)b.get(player.getScoreboardName())).intValue());
            Boze.d.post(object);
            b.remove(player.getScoreboardName());
        }
    }

    public static void c(Object[] objectArray) {
        a.forEach((entity, l) -> {
            long l10 = d ^ 0x70C704081C56L;
            try {
                if (System.currentTimeMillis() - l > TimeUnit.SECONDS.toMillis(f)) {
                    a.remove(entity);
                }
            }
            catch (NullPointerException nullPointerException) {
                throw new RuntimeException(nullPointerException);
            }
        });
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public static void a(fV var0) {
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
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var1_1 = 0L;
        long var3_2 = 0L;
        Object var5_3 = null;
        Object var6_4 = null;
        Object var7_5 = null;
        Object var8_6 = null;
        Object var8_7 = null;
        var1_1 = uW.d ^ 39192398054432L;
        var3_2 = var1_1 ^ 8454643170765L;
        var5_3 = uX.b();
        v0 = Minecraft.getInstance();
        {
            if (true) { // pseudo catch (NullPointerException v1)
                throw new RuntimeException(v1);
            }
        }
        try {
            if (v0.level == null) return;
            v2 = Minecraft.getInstance();
        }
        catch (NullPointerException v3) {
            throw new RuntimeException(v3);
        }
        try {
            if (v2.player == null) {
                return;
            }
        }
        catch (NullPointerException v4) {
            throw new RuntimeException(v4);
        }
        v5 = var0.c;
        {
            if (true) { // pseudo catch (NullPointerException v6)
                throw new RuntimeException(v6);
            }
        }
        try {
            if (v5 instanceof ClientboundEntityEventPacket == false) return;
            v7 = var0.c;
        }
        catch (NullPointerException v8) {
            throw new RuntimeException(v8);
        }
        var6_4 = (ClientboundEntityEventPacket)v7;
        v9 = var6_4;
        {
            if (true) { // pseudo catch (NullPointerException v10)
                throw new RuntimeException(v10);
            }
        }
        try {
            if (v9.getEventId() != (int)uW.e) return;
            v11 = var6_4;
        }
        catch (NullPointerException v12) {
            throw new RuntimeException(v12);
        }
        var7_5 = StringDecryptor.a("\u00fd", (Object)v11, (Object)Minecraft.getInstance().level, (long)-8645157343325268991L, (long)var1_1);
        try {
            if (var7_5 == null) {
                return;
            }
        }
        catch (NullPointerException v13) {
            throw new RuntimeException(v13);
        }
        v14 = uW.b;
        {
            if (true) { // pseudo catch (NullPointerException v15)
                throw new RuntimeException(v15);
            }
        }
        try {
            if (v14 == null) {
                uW.b = new HashMap<K, V>();
            }
        }
        catch (NullPointerException v16) {
            throw new RuntimeException(v16);
        }
        v17 = uW.b.get(var7_5.getScoreboardName());
        if (v17 != null) { /* pseudo: GOTO lbl102 */ }
        uW.b.put(var7_5.getScoreboardName(), 1);
        uW.c.put(var7_5.getScoreboardName(), var7_5.getId());
        // pseudo: GOTO lbl117
        if (true) { // pseudo catch (NullPointerException v18)
            try {
                throw new RuntimeException(v18);
lbl102:
                // 1 sources

                v19 = uW.b.get(var7_5.getScoreboardName());
                // pseudo: GOTO lbl109
            }
            catch (NullPointerException v20) {
                try {
                    throw new RuntimeException(v20);
lbl109:
                    // 1 sources

                    try {
                        if (v19 != null) {
                            uW.b.put(var7_5.getScoreboardName(), (Integer)uW.b.get(var7_5.getScoreboardName()) + 1);
                        }
                    }
                    catch (NullPointerException v21) {
                        throw new RuntimeException(v21);
                    }
lbl117:
                    // 2 sources

                    var8_6 = new gD(var3_2, (Entity)var7_5, (Integer)uW.b.get(var7_5.getScoreboardName()));
                    Boze.d.post(var8_6);
                    return;
                }
                catch (NullPointerException var8_7) {
                    // empty catch block
                }
            }
        }
    }

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public static void a(fW fW2) {
        Packet packet;
        Object object;
        String[] stringArray;
        long l;
        block18: {
            Minecraft minecraft;
            block17: {
                long l10 = d ^ 0x531AB3675EE3L;
                l = l10 ^ 0x316B0095DB80L;
                stringArray = uX.b();
                minecraft = Minecraft.getInstance();
                if (stringArray != null) break block17;
                {
                    if (true) { // pseudo catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException)
                        throw new RuntimeException(arrayIndexOutOfBoundsException);
                    }
                }
                try {
                    if (minecraft.level == null) return;
                    minecraft = Minecraft.getInstance();
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw new RuntimeException(arrayIndexOutOfBoundsException);
                }
            }
            try {
                if (minecraft.player == null) {
                    return;
                }
            }
            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                throw new RuntimeException(arrayIndexOutOfBoundsException);
            }
            object = fW2.c;
            packet = object;
            if (stringArray != null) break block18;
            {
                if (true) { // pseudo catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException)
                    throw new RuntimeException(arrayIndexOutOfBoundsException);
                }
            }
            try {
                if (!(packet instanceof ServerboundAttackPacket)) return;
                packet = object;
            }
            catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                throw new RuntimeException(arrayIndexOutOfBoundsException);
            }
        }
        ServerboundAttackPacket serverboundAttackPacket = (ServerboundAttackPacket)packet;
        Object[] objectArray = new Object[1];
        objectArray[0] = l;
        if (!r1.a(objectArray)) return;
        try {
            Object object2;
            block19: {
                object = uW.l.level.getEntity(serverboundAttackPacket.entityId());
                object2 = object;
                if (stringArray != null) break block19;
                {
                    if (true) { // pseudo catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException)
                        throw new RuntimeException(arrayIndexOutOfBoundsException);
                    }
                }
                try {
                    if (!(object2 instanceof LivingEntity)) return;
                    object2 = object;
                }
                catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
                    throw new RuntimeException(arrayIndexOutOfBoundsException);
                }
            }
            uW.a(new Object[]{object2});
            return;
        }
        catch (ArrayIndexOutOfBoundsException arrayIndexOutOfBoundsException) {
            // empty catch block
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        d = 68430430226811L;
        long l = d ^ 0x52EC07B5F449L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        for (int i = 1; i < 8; ++i) {
            byArray2 = byArray2;
            byArray2[i] = (byte)(l << i * 8 >>> 56);
        }
        cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
        long l10 = -5508606493516450523L;
        byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
        e = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
        Cipher cipher2 = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory2 = SecretKeyFactory.getInstance("DES");
        byte[] byArray4 = new byte[8];
        byte[] byArray5 = byArray4;
        byArray4[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher2.init(2, (Key)secretKeyFactory2.generateSecret(new DESKeySpec(byArray5)), new IvParameterSpec(new byte[8]));
                long l11 = 4630008871607737008L;
                byte[] byArray6 = cipher2.doFinal(new byte[]{(byte)(l11 >>> 56), (byte)(l11 >>> 48), (byte)(l11 >>> 40), (byte)(l11 >>> 32), (byte)(l11 >>> 24), (byte)(l11 >>> 16), (byte)(l11 >>> 8), (byte)l11});
                f = ((long)byArray6[0] & 0xFFL) << 56 | ((long)byArray6[1] & 0xFFL) << 48 | ((long)byArray6[2] & 0xFFL) << 40 | ((long)byArray6[3] & 0xFFL) << 32 | ((long)byArray6[4] & 0xFFL) << 24 | ((long)byArray6[5] & 0xFFL) << 16 | ((long)byArray6[6] & 0xFFL) << 8 | (long)byArray6[7] & 0xFFL;
                a = new ConcurrentHashMap();
                b = new HashMap();
                c = new HashMap();
                return;
            }
            byArray5 = byArray5;
            byArray5[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

