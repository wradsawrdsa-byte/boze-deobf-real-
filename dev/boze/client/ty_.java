/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.Module;
import dev.boze.client.StringDecryptor;
import dev.boze.client.mixin.KeyBindingAccessor;
import java.lang.invoke.CallSite;
import java.security.Key;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ty_
implements MinecraftAccess {
    private static Module a;
    private static int b;
    private static final long c;
    private static final long d;

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        int n;
        int n10;
        Module module;
        block40: {
            module = (Module)objectArray[0];
            n10 = (Integer)objectArray[1];
            long l = (Long)objectArray[2];
            n = (Integer)objectArray[3];
            l = c ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)2390033841625877098L, (long)l);
            int n11 = n;
            if (callSite == null) return n11 != 0;
            try {
                if (n11 < 0) return 0 != 0;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            int n12 = n;
            int n13 = (int)d;
            if (n12 > n13) {
                return 0 != 0;
            }
            if (b != -1) {
                Module module2;
                try {
                    module2 = a;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (module2 == null) break block40;
                Module module3 = a;
                if (module3 == module) break block40;
                CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)a, (Object)new Object[0], (long)2519918288945351525L, (long)l);
                if (callSite2 == false) break block40;
                int n14 = b;
                int n15 = n10;
                if (n14 > n15) {
                    return false;
                }
            }
        }
        a = module;
        b = n10;
        if (ty_.l.player.getInventory().getSelectedSlot() == n) return true;
        ((KeyBindingAccessor)((Object)ty_.l.options.keyHotbarSlots[n])).setClickCount(1);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        c = 139430146966493L;
        long l = c ^ 0x60B2FB2A1258L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -2045644392189550838L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                d = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                a = null;
                b = -1;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

