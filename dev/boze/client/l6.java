/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.bp_;
import dev.boze.client.f8;
import dev.boze.client.gE;
import dev.boze.client.gH;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.nL;
import dev.boze.client.rE;
import dev.boze.client.tr_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.MaceItem;
import net.minecraft.world.item.TridentItem;

public class l6
extends Module {
    public static final l6 x;
    private final rE y;
    private final BooleanOption z;
    private final ModeOption A;
    private final rE B;
    private final Timer C;
    private long D;
    private int E;
    private long F;
    private boolean G;
    private static final long H;
    private static final Map K;

    public l6() {
        long l;
        long l10 = l = H ^ 0x2D1B213B3232L;
        long l11 = l10 ^ 0x2E76F2BA9989L;
        int n = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        long l13 = l10 ^ 0x8391649A788L;
        super("ShieldTrigger", "Automatically swaps to axe when hitting a shielded player", ModuleCategory.Legit, l13);
        this.y = new rE("SwapDelay", new int[]{4, 6}, 0, 20, 1, "Delay to swap");
        this.z = new BooleanOption("SwapBack", true, "Swaps back to previous slot after attacking");
        this.A = new ModeOption("Stun", bp_.Off, "Weapon to use for stun attack after breaking shield");
        ModeOption modeOption = this.A;
        String string = "Delay before clicking after swapping to weapon";
        int n10 = 1;
        int n11 = 20;
        int n12 = 0;
        int[] nArray = new int[]{2, 4};
        String string2 = "StunDelay";
        this.B = new rE(n, string2, l12, nArray, n12, n11, n10, string, (Option)modeOption);
        this.C = new Timer();
        this.D = -1L;
        this.E = -1;
        this.F = 0L;
        this.G = false;
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.E = -1;
        this.F = 0L;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gE var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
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
        Object[] v8 = new Object[0];
        Object v9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block33: {
            block32: {
                v0 = var2_2 = l6.H ^ 140651017232601L;
                var4_3 = v0 ^ 44053198285220L;
                var6_4 = v0 ^ 55929797960394L;
                var8_5 = nL.l();
                try {
                    cfr_temp_0 = this.F - 0L;
                    v1 = cfr_temp_0 == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1);
                }
                catch (MatchException v2) {
                    try {
                        throw new RuntimeException(v2);
                    }
                    catch (MatchException v3) {
                        throw new RuntimeException(v3);
                    }
                }
                {
                    if (v1 <= 0) break block32;
                }
                this.C.a(new Object[0]);
                return;
            }
            try {
                try {
                    if (this.E == -1) return;
                }
                catch (MatchException v4) {
                    throw new RuntimeException(v4);
                }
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
                v7 = this;
            }
            v8 = new Object[2];
            v8[1] = (double)this.D;
            v8[0] = var6_4;
            if (v7.C.a(v8) == false) return;
            try {
                try {
                    if (this.A.a() == bp_.Off) { /* pseudo: GOTO lbl102 */ }
                }
                catch (MatchException v9) {
                    throw new RuntimeException(v9);
                }
            }
            catch (MatchException v10) {
                try {
                    throw new RuntimeException(v10);
                }
                catch (MatchException v11) {
                    throw new RuntimeException(v11);
                }
            }
            {
                cfr_temp_1 = this.F - -1L;
                if ((cfr_temp_1 == 0L ? 0 : (cfr_temp_1 < 0L ? -1 : 1)) != false) { /* pseudo: GOTO lbl102 */ }
            }
            v12 = new Object[1];
            v12[0] = var4_3;
            var9_6 = this.a(v12);
            try {
                try {
                    if (var9_6 != -1) {
                    }
                    // pseudo: GOTO lbl93
                }
                catch (MatchException v13) {
                    throw new RuntimeException(v13);
                }
                ((KeyBindingAccessor)l6.l.options.keyHotbarSlots[var9_6]).setClickCount(1);
                this.F = this.B.g(new Object[0]);
            }
            catch (MatchException v14) {
                throw new RuntimeException(v14);
            }
            try {
                break block33;
lbl93:
                // 1 sources

                this.F = 0L;
            }
            catch (MatchException v15) {
                throw new RuntimeException(v15);
            }
        }
        try {
            return;
lbl102:
            // 2 sources

            v16 = this;
        }
        catch (MatchException v17) {
            throw new RuntimeException(v17);
        }
        try {
            v18 = v16.z.a();
        }
        catch (MatchException v19) {
            throw new RuntimeException(v19);
        }
        try {
            if (v18 == false) return;
            ((KeyBindingAccessor)l6.l.options.keyHotbarSlots[this.E]).setClickCount(1);
            v20 = this;
        }
        catch (MatchException v21) {
            throw new RuntimeException(v21);
        }
        v20.E = -1;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private int a(Object[] objectArray) {
        bp_ bp_2;
        bp_ bp_3;
        int n;
        int n10;
        int n11;
        block41: {
            CallSite callSite;
            bp_ bp_4;
            block40: {
                long l = (Long)objectArray[0];
                long l10 = (l = H ^ l) ^ 0x698A28A3ADCEL;
                n11 = (int)(l10 >>> 32);
                n10 = (int)(l10 << 32 >>> 48);
                n = (int)(l10 << 48 >>> 48);
                bp_4 = (bp_)this.A.a();
                CallSite callSite2 = StringDecryptor.a("r", (long)5491950606771994151L, (long)l);
                bp_3 = bp_4;
                bp_2 = bp_.Off;
                if (callSite2 != false) {
                    try {
                        if (bp_3 == bp_2) {
                            return -1;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bp_3 = bp_4;
                    bp_2 = bp_.Any;
                }
                callSite = callSite2;
                if (l > 0L) {
                    if (callSite != false) {
                        block36: {
                            try {
                                if (bp_3 != bp_2) break block36;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = (int)((char)n);
                            objectArray2[2] = n10;
                            objectArray2[1] = n11;
                            objectArray2[0] = itemStack -> {
                                boolean bl;
                                long l = H ^ 0x60633C24550L;
                                int n = nL.l();
                                try {
                                    bl = itemStack.is(ItemTags.SWORDS);
                                    if (n != 0) return bl;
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
                                                try {
                                                    throw new RuntimeException(matchException4);
                                                }
                                                catch (MatchException matchException5) {
                                                    try {
                                                        throw new RuntimeException(matchException5);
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
                                            }
                                        }
                                    }
                                }
                                {
                                    if (bl) return true;
                                    if (itemStack.getItem() instanceof AxeItem) return true;
                                }
                                if (itemStack.getItem() instanceof MaceItem) return true;
                                if (!(itemStack.getItem() instanceof TridentItem)) return false;
                                return true;
                            };
                            return tr_.c(objectArray2);
                        }
                        bp_3 = bp_4;
                        bp_2 = bp_.Sword;
                    }
                    callSite = callSite2;
                }
                if (l > 0L) {
                    if (callSite != false) {
                        block37: {
                            try {
                                if (bp_3 != bp_2) break block37;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray3 = new Object[4];
                            objectArray3[3] = (int)((char)n);
                            objectArray3[2] = n10;
                            objectArray3[1] = n11;
                            objectArray3[0] = itemStack -> itemStack.is(ItemTags.SWORDS);
                            return tr_.c(objectArray3);
                        }
                        bp_3 = bp_4;
                        bp_2 = bp_.Axe;
                    }
                    callSite = callSite2;
                }
                if (l <= 0L) break block40;
                if (callSite != false) {
                    block38: {
                        try {
                            if (bp_3 != bp_2) break block38;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray4 = new Object[4];
                        objectArray4[3] = (int)((char)n);
                        objectArray4[2] = n10;
                        objectArray4[1] = n11;
                        objectArray4[0] = itemStack -> itemStack.getItem() instanceof AxeItem;
                        return tr_.c(objectArray4);
                    }
                    bp_3 = bp_4;
                    bp_2 = bp_.Mace;
                }
                if (l < 0L) break block41;
                callSite = callSite2;
            }
            if (callSite != false) {
                block39: {
                    try {
                        if (bp_3 != bp_2) break block39;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray5 = new Object[4];
                    objectArray5[3] = (int)((char)n);
                    objectArray5[2] = n10;
                    objectArray5[1] = n11;
                    objectArray5[0] = itemStack -> itemStack.getItem() instanceof MaceItem;
                    return tr_.c(objectArray5);
                }
                bp_3 = bp_4;
                bp_2 = bp_.Trident;
            }
        }
        if (bp_3 != bp_2) return -1;
        Object[] objectArray6 = new Object[4];
        objectArray6[3] = (int)((char)n);
        objectArray6[2] = n10;
        objectArray6[1] = n11;
        objectArray6[0] = itemStack -> itemStack.getItem() instanceof TridentItem;
        return tr_.c(objectArray6);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gH gH2) {
        int n;
        block12: {
            long l;
            l6 l62;
            int n10;
            block11: {
                long l10 = H ^ 0x4408F9122DDCL;
                long l11 = l10 ^ 0x495976743F4EL;
                n10 = nL.m();
                try {
                    Object[] objectArray = new Object[2];
                    objectArray[1] = l11;
                    objectArray[0] = a__.Vanilla;
                    n = gH2.a(objectArray);
                    if (n10 == 0) break block11;
                    if (n != 0) {
                        return;
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                long l12 = this.F - 0L;
                n = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            }
            try {
                if (n10 == 0) break block12;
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
                if (n <= 0) return;
                l62 = this;
            }
            n = (l = --l62.F - 0L) == 0L ? 0 : (l < 0L ? -1 : 1);
        }
        if (n != 0) return;
        this.G = true;
        ((KeyBindingAccessor)((Object)l6.l.options.keyAttack)).setClickCount(1);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f8 f82) {
        int n;
        int n10;
        int n11;
        block32: {
            int n12;
            int n13;
            block31: {
                int n14;
                int n15;
                int n16;
                block30: {
                    Entity entity;
                    block29: {
                        boolean bl;
                        block28: {
                            long l = H ^ 0x42ABF24BA7C0L;
                            long l10 = l ^ 0x2E3F8DF61705L;
                            n16 = (int)(l10 >>> 32);
                            n15 = (int)(l10 << 32 >>> 48);
                            n14 = (int)(l10 << 48 >>> 48);
                            n13 = nL.m();
                            try {
                                bl = f82.a(new Object[0]);
                                if (n13 == 0) break block28;
                                if (bl) {
                                    return;
                                }
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                            try {
                                bl = this.G;
                            }
                            catch (MatchException matchException) {
                                throw new RuntimeException(matchException);
                            }
                        }
                        if (bl) {
                            this.G = false;
                            return;
                        }
                        Entity entity2 = f82.c;
                        try {
                            entity = entity2;
                            if (n13 == 0) break block29;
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
                            if (!(entity instanceof LivingEntity)) return;
                        }
                        entity = entity2;
                    }
                    LivingEntity livingEntity = (LivingEntity)entity;
                    try {
                        n12 = livingEntity.isBlocking();
                        if (n13 == 0) break block30;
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
                        if (n12 == 0) return;
                    }
                    n12 = l6.l.player.getInventory().getSelectedItem().getItem() instanceof AxeItem;
                }
                try {
                    if (n13 == 0) break block31;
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
                    if (n12 != 0) return;
                }
                Object[] objectArray = new Object[4];
                objectArray[3] = (int)((char)n14);
                objectArray[2] = n15;
                objectArray[1] = n16;
                objectArray[0] = itemStack -> itemStack.getItem() instanceof AxeItem;
                n12 = tr_.c(objectArray);
            }
            n11 = n12;
            try {
                n10 = n11;
                n = -1;
                if (n13 == 0) break block32;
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
                if (n10 == n) return;
            }
            n10 = n11;
            n = l6.l.player.getInventory().getTimesChanged();
        }
        try {
            if (n10 == n) return;
            this.E = l6.l.player.getInventory().getSelectedSlot();
            l6.l.player.getInventory().setSelectedSlot(n11);
            this.C.a(new Object[0]);
            this.D = (long)this.y.g(new Object[0]) * 50L;
            this.F = -1L;
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    static {
        H = 91145208681590L;
        K = new HashMap(13);
        x = new l6();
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

