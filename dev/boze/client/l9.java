/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.bq_;
import dev.boze.client.br_;
import dev.boze.client.gG;
import dev.boze.client.nL;
import dev.boze.client.r1;
import dev.boze.client.tr_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SplashPotionItem;

public class l9
extends Module {
    public static final l9 x;
    private final ModeOption y;
    private br_ z;
    private int A;
    private static final long B;
    private static final Map E;

    public l9() {
        long l = B ^ 0x6A7D53AF0516L;
        long l10 = l ^ 0x3816DB28C2FL;
        super("ThrowPot", "Auto swaps and throws a potion", ModuleCategory.Legit, l10);
        this.y = new ModeOption("Mode", bq_.Buff, "What type of potions to throw");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x6DC56EF633CEL;
        long l12 = l10 ^ 0x3D997572FDFCL;
        this.z = br_.Throw;
        this.A = -1;
        CallSite callSite = StringDecryptor.a("r", (long)-433675213951729583L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        Object object = r1.a(objectArray2);
        if (callSite != false) return;
        try {
            if (object) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l12;
        objectArray3[0] = false;
        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        int n;
        long l = B ^ 0x764C6AB8BBEL;
        long l10 = l ^ 0x154EB107C161L;
        int n10 = nL.m();
        try {
            if (this.z != br_.SwapBack) return;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                try {
                    throw new RuntimeException(matchException2);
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
        }
        {
            if (rotationEvent.a(new Object[0]) != RotationMode.Grim) return;
            n = this.A;
            if (n10 == 0) return;
        }
        if (n == -1) return;
        l9.l.player.getInventory().setSelectedSlot(this.A);
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = false;
        n = this.n(objectArray) ? 1 : 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gG gG2) {
        block13: {
            block15: {
                int n;
                block16: {
                    l9 l92;
                    int n10;
                    long l;
                    int n11;
                    int n12;
                    int n13;
                    block14: {
                        long l10;
                        long l11 = l10 = B ^ 0x1EC41885644BL;
                        long l12 = l11 ^ 0x3E8E6E57C80DL;
                        n13 = (int)(l12 >>> 32);
                        n12 = (int)(l12 << 32 >>> 48);
                        n11 = (int)(l12 << 48 >>> 48);
                        l = l11 ^ 0xCEE6F292E94L;
                        n10 = nL.m();
                        try {
                            if (!gG2.a(new Object[0]).same(l9.l.options.keyUse)) break block13;
                        }
                        catch (MatchException matchException) {
                            try {
                                throw new RuntimeException(matchException);
                            }
                            catch (MatchException matchException2) {
                                try {
                                    throw new RuntimeException(matchException2);
                                }
                                catch (MatchException matchException3) {
                                    throw new RuntimeException(matchException3);
                                }
                            }
                        }
                        {
                            l92 = this;
                            if (n10 == 0) break block14;
                            if (l92.z != br_.Throw) break block13;
                        }
                        l92 = this;
                    }
                    Object[] objectArray = new Object[4];
                    objectArray[3] = (int)((char)n11);
                    objectArray[2] = n12;
                    objectArray[1] = n13;
                    objectArray[0] = l92::lambda$onKeyBindingIsPressed$0;
                    n = tr_.c(objectArray);
                    try {
                        if (n10 == 0) break block15;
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
                        if (n != -1) break block16;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l;
                    objectArray2[0] = false;
                    this.n(objectArray2);
                    return;
                }
                this.A = l9.l.player.getInventory().getSelectedSlot();
                l9.l.player.getInventory().setSelectedSlot(n);
                gG2.a(new Object[]{true});
            }
            this.z = br_.SwapBack;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ boolean lambda$onKeyBindingIsPressed$0(ItemStack var1_1) {
        block33: {
            block32: {
                var2_2 = l9.B ^ 71873564908358L;
                var4_3 = nL.l();
                try {
                    v0 = var1_1.getItem();
                }
                catch (MatchException v1) {
                    try {
                        throw new RuntimeException(v1);
                    }
                    catch (MatchException v2) {
                        throw new RuntimeException(v2);
                    }
                }
                {
                    if (v0 instanceof SplashPotionItem) break block32;
                    return false;
                }
            }
            var5_4 = var1_1.get(DataComponents.POTION_CONTENTS).getAllEffects().iterator();
            try {
                if (var5_4 == null) return false;
            }
            catch (MatchException v3) {
                throw new RuntimeException(v3);
            }
            try {
                v4 = var5_4.hasNext();
            }
            catch (MatchException v5) {
                try {
                    throw new RuntimeException(v5);
                }
                catch (MatchException v6) {
                    throw new RuntimeException(v6);
                }
            }
            {
                if (v4) break block33;
                return false;
            }
        }
        while (var5_4.hasNext() != false) {
            block34: {
                var6_5 = var5_4.next();
                try {
                    try {
                        v7 = var6_5.getEffect().value().isBeneficial();
                    }
                    catch (MatchException v8) {
                        throw new RuntimeException(v8);
                    }
                }
                catch (MatchException v9) {
                    try {
                        throw new RuntimeException(v9);
                    }
                    catch (MatchException v10) {
                        try {
                            throw new RuntimeException(v10);
                        }
                        catch (MatchException v11) {
                            try {
                                throw new RuntimeException(v11);
                            }
                            catch (MatchException v12) {
                                throw new RuntimeException(v12);
                            }
                        }
                    }
                }
                {
                    if (!v7) break block34;
                    // pseudo: if (this.y.a() != bq_.DeBuff) goto lbl75
                }
lbl74:
                // 1 sources

                return false;
            }
            try {
                if (var6_5.getEffect().value().isBeneficial()) continue;
            }
            catch (MatchException v13) {
                try {
                    throw new RuntimeException(v13);
                }
                catch (MatchException v14) {
                    throw new RuntimeException(v14);
                }
            }
            {
                if (this.y.a() == bq_.Buff) { /* pseudo: break */ }
            }
        }
        return true;
        return false;
    }

    static {
        B = 33240574740725L;
        E = new HashMap(13);
        x = new l9();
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

