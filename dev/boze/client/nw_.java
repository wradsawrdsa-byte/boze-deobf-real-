/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.a__;
import dev.boze.client.ct_;
import dev.boze.client.gH;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.rI;
import dev.boze.client.tP;
import dev.boze.client.tl_;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;

public class nw_
extends Module {
    public static final nw_ x;
    public final DoubleOption y;
    public final BooleanOption z;
    private final BooleanOption A;
    private final IntOption B;
    public final rI C;
    private int D;
    private static final long E;
    private static final Map H;
    private static final long I;

    public nw_() {
        long l = E ^ 0x431C349DA2E8L;
        long l10 = l ^ 0x33ADB7565DB1L;
        super("TridentPlus", "Improve functionality of tridents", ModuleCategory.Movement, l10);
        this.y = new DoubleOption("Velocity", 1.0, 0.1, 10.0, 0.1, "Velocity multiplier\nAbove 1.0 won't work on most servers");
        this.z = new BooleanOption("AlwaysBoost", true, "Make trident work outside water/rain");
        this.A = new BooleanOption("Spam", false, "Spam click trident");
        this.B = new IntOption("Delay", 3, 0, (int)I, 1, "Delay between trident uses", this.A::a);
        this.C = new rI("Hover", tl_.a(new Object[0]), "Hover in the air with trident");
        this.D = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gH gH2) {
        ItemStack itemStack;
        long l;
        block16: {
            int n;
            long l10 = E ^ 0x32AE4D5B01B1L;
            l = l10 ^ 0x37BF1C32AC41L;
            String string = ct_.b();
            try {
                if (gH2.b != a__.Vanilla) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            try {
                n = this.D--;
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
                if (n <= 0) break block16;
                return;
            }
        }
        if (this.A.a() == false) return;
        ItemStack itemStack2 = nw_.l.player.getMainHandItem();
        try {
            itemStack = itemStack2;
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
            if (itemStack.getItem() != Items.TRIDENT) return;
        }
        try {
            Object[] objectArray = new Object[3];
            objectArray[2] = Enchantments.RIPTIDE;
            objectArray[1] = itemStack2;
            objectArray[0] = l;
            if (!tP.b(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        ((KeyBindingAccessor)((Object)nw_.l.options.keyUse)).setClickCount(1);
        this.D = this.B.a(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        E = 8206901329557L;
        H = new HashMap(13);
        long l = E ^ 0x1C878ADF5D62L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 732256934301292020L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                I = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new nw_();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

