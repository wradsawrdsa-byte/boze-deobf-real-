/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.t4;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

public final class oY
implements MinecraftAccess {
    private int a = -1;
    private int b = -1;
    private int c = -1;
    private Vec3 d;
    private static final long e = 7798609085299L;
    private static final long f;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Vec3 a(Object[] objectArray) {
        Vec3 vec3;
        block27: {
            oY oY2;
            int n;
            long l;
            LivingEntity livingEntity;
            long l10;
            block26: {
                l10 = (Long)objectArray[0];
                livingEntity = (LivingEntity)objectArray[1];
                int n10 = (Integer)objectArray[2];
                l = (l10 = e ^ l10) ^ 0x210F2B549F6DL;
                n = Math.min((int)f, Math.max(0, n10));
                CallSite callSite = StringDecryptor.a("r", (long)3795891203916610946L, (long)l10);
                if (n == 0) {
                    return livingEntity.position();
                }
                vec3 = this.d;
                if (callSite == null) return vec3;
                try {
                    if (vec3 == null) break block26;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                oY2 = this;
                if (l10 <= 0L) break block27;
                if (oY2.c != livingEntity.getId()) break block26;
                oY2 = this;
                if (l10 < 0L) break block27;
                if (oY2.b != n) break block26;
                oY2 = this;
                if (l10 < 0L) break block27;
                if (oY2.a == oY.l.player.tickCount) {
                    return this.d;
                }
            }
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = l;
            objectArray2[1] = n;
            objectArray2[0] = livingEntity;
            this.d = StringDecryptor.a("r", (Object)objectArray2, (long)3971055310522891577L, (long)l10);
            this.c = livingEntity.getId();
            this.b = n;
            oY2 = this;
        }
        oY2.a = oY.l.player.tickCount;
        vec3 = this.d;
        return vec3;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static Vec3 b(Object[] objectArray) {
        Object object;
        LivingEntity livingEntity = (LivingEntity)objectArray[0];
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = e ^ l) ^ 0x28552429F3CBL;
        CallSite callSite = StringDecryptor.a("r", (long)-6290524924817890916L, (long)l);
        LivingEntity livingEntity2 = livingEntity;
        if (callSite != null) {
            if (livingEntity2 instanceof Player) {
                object = (Player)livingEntity;
                if (((Player)object).xo == ((Entity)object).getX() && ((Player)object).yo == ((Entity)object).getY() && ((Player)object).zo == ((Entity)object).getZ()) {
                    return ((Entity)object).position();
                }
                try {
                    Object[] objectArray2 = new Object[3];
                    objectArray2[2] = l10;
                    objectArray2[1] = object;
                    objectArray2[0] = n;
                    Pair pair = t4.a(objectArray2);
                    if (pair != null) {
                        return ((LocalPlayer)pair.getFirst()).position();
                    }
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            livingEntity2 = livingEntity;
        }
        object = livingEntity2.position().subtract(livingEntity.xo, livingEntity.yo, livingEntity.zo);
        return livingEntity.position().add(((Vec3)object).x * (double)n, 0.0, ((Vec3)object).z * (double)n);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = e ^ 0xF9E85A4A5DCL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -830052028462121148L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                f = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

