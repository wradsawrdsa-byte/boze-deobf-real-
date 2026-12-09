/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.mixin.FireworkRocketEntityAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.Iterator;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.FireworkRocketEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Fireworks;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class tb_
implements MinecraftAccess {
    private static final long a = 118623980862220L;
    private static final long b;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = a ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)3510289863698240784L, (long)l);
        LocalPlayer localPlayer = tb_.l.player;
        if (callSite != null) {
            try {
                if (localPlayer == null) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            localPlayer = tb_.l.player;
        }
        boolean bl = localPlayer.isUsingItem();
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        Entity entity;
        FireworkRocketEntity fireworkRocketEntity;
        boolean bl;
        block19: {
            block18: {
                long l = (Long)objectArray[0];
                l = a ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)3932055969937445686L, (long)l);
                try {
                    if (tb_.l.level == null) break block18;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (tb_.l.player != null) break block19;
            }
            return false;
        }
        Iterator<Entity> iterator = tb_.l.level.entitiesForRendering().iterator();
        do {
            if (!iterator.hasNext()) {
                return false;
            }
            entity = iterator.next();
            try {
                bl = entity instanceof FireworkRocketEntity;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
        } while (!bl || !tb_.l.player.equals(((FireworkRocketEntityAccessor)((Object)(fireworkRocketEntity = (FireworkRocketEntity)entity))).getAttachedToEntity()));
        return true;
    }

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = a ^ 0x6B3695C4D8E7L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 8781694604076940075L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                b = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

