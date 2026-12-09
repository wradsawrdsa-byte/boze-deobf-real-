/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.a__;
import dev.boze.client.dR;
import dev.boze.client.dv_;
import dev.boze.client.gH;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.r1;
import dev.boze.client.tt_;
import dev.boze.client.un_;
import dev.boze.client.uq_;
import dev.boze.client.v__;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lE
extends Module {
    public static final lE x;
    private final BooleanOption y;
    private final ModeOption z;
    private final DoubleOption A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final BooleanOption D;
    private final BooleanOption E;
    private final List F;
    private int G;
    private Runnable H;
    private static final long I;
    private static final Map L;

    public lE() {
        long l = I ^ 0x7CEC0DEA28C5L;
        long l10 = l ^ 0x69BA3ACB4A29L;
        super("SelfBow", "Shoot yourself", ModuleCategory.Combat, l10);
        this.y = new BooleanOption("MultiTask", false, "Shoot yourself even if you're already using an item");
        this.z = new ModeOption("Mode", RotationMode.Grim, "The anti-cheat mode to use\n - Grim: For 2b2t, grim cc, etc.\n - NCP: For cc, 6b6t, etc.");
        this.A = new DoubleOption("Progress", 0.2, 0.1, 0.5, 0.01, "Min progress to shoot yourself");
        this.B = new BooleanOption("Swiftness", true, "Shoot yourself with swiftness arrows");
        this.C = new BooleanOption("Strength", true, "Shoot yourself with strength arrows");
        this.D = new BooleanOption("Regeneration", true, "Shoot yourself with regeneration arrows");
        this.E = new BooleanOption("IgnoreEffects", false, "Shoot yourself even if you already have the effect");
        this.F = new ArrayList();
        this.H = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        CallSite callSite;
        long l;
        long l10;
        long l11;
        block52: {
            long l12;
            long l13;
            long l14;
            block51: {
                l11 = (Long)objectArray[0];
                long l15 = l11;
                l14 = l15 ^ 0x50FD08892BF2L;
                l13 = l15 ^ 0x288D2387FEB3L;
                long l16 = l15 ^ 0x6DC56EF633CEL;
                long l17 = l15 ^ 0x6431B5985320L;
                l10 = l15 ^ 0x604DB2BEEF98L;
                l12 = l15 ^ 0x491C0401FEBDL;
                l = l15 ^ 0x6EDEC0082882L;
                CallSite callSite2 = StringDecryptor.a("r", (long)-379796809992056598L, (long)l11);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l16;
                if (r1.a(objectArray2)) {
                    CallSite callSite3;
                    try {
                        Object[] objectArray3 = new Object[2];
                        objectArray3[1] = l17;
                        objectArray3[0] = (boolean)this.y.a();
                        callSite3 = StringDecryptor.a("r", (Object)objectArray3, (long)-540004640604396283L, (long)l11);
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    if (callSite3 == false) break block51;
                }
                Object[] objectArray4 = new Object[1];
                objectArray4[0] = l13;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-431489584630601287L, (long)l11);
                return;
            }
            this.G = -1;
            this.H = null;
            Object[] objectArray5 = new Object[1];
            objectArray5[0] = l14;
            callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-543199837903773178L, (long)l11);
            try {
                if (callSite != -1) break block52;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l12;
            objectArray6[0] = new un_((String)((Object)StringDecryptor.a("\u00fd", (Object)this, (long)-514214624431101251L, (long)l11)), "Bow not found", dv_.WARNING, dR.Yellow);
            uq_.a(objectArray6);
            Object[] objectArray7 = new Object[1];
            objectArray7[0] = l13;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)-431489584630601287L, (long)l11);
            return;
        }
        lE.l.options.keyUse.setDown(false);
        lE.l.gameMode.releaseUsingItem(lE.l.player);
        if (lE.l.player.getInventory().getSelectedSlot() != callSite) {
            this.G = lE.l.player.getInventory().getSelectedSlot();
            lE.l.player.getInventory().setSelectedSlot((int)callSite);
            ((ClientPlayerInteractionManagerAccessor)((Object)lE.l.gameMode)).callEnsureHasSentCarriedItem();
        }
        this.F.clear();
        ArrayList<Holder<MobEffect>> arrayList = new ArrayList<Holder<MobEffect>>();
        int n = lE.l.player.getInventory().getContainerSize();
        while (n > 0) {
            block54: {
                if (n != lE.l.player.getInventory().getSelectedSlot()) {
                    Iterator<MobEffectInstance> iterator;
                    block55: {
                        ItemStack itemStack;
                        block53: {
                            itemStack = lE.l.player.getInventory().getItem(n);
                            try {
                                if (itemStack.getItem() == Items.TIPPED_ARROW) break block53;
                                break block54;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                        }
                        iterator = itemStack.get(DataComponents.POTION_CONTENTS).getAllEffects().iterator();
                        try {
                            if (iterator.hasNext()) break block55;
                            break block54;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                    }
                    Holder<MobEffect> holder = iterator.next().getEffect();
                    Object[] objectArray8 = new Object[2];
                    objectArray8[1] = holder;
                    objectArray8[0] = l;
                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-289246670077479399L, (long)l11) != false) {
                        boolean bl;
                        try {
                            bl = arrayList.contains(holder);
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (bl) break block54;
                        Object[] objectArray9 = new Object[2];
                        objectArray9[1] = holder;
                        objectArray9[0] = l10;
                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-363206649434605924L, (long)l11) != false) {
                            boolean bl2;
                            try {
                                bl2 = this.E.a();
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (!bl2) break block54;
                        }
                        arrayList.add(holder);
                        this.F.add(n);
                    }
                }
            }
            --n;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean a(Object[] objectArray) {
        Holder<MobEffect> holder;
        Holder holder2;
        block14: {
            Holder holder3;
            block15: {
                CallSite callSite;
                long l;
                block12: {
                    block13: {
                        l = (Long)objectArray[0];
                        holder3 = (Holder)objectArray[1];
                        l = I ^ l;
                        callSite = StringDecryptor.a("r", (long)8149470920571509576L, (long)l);
                        holder2 = holder3;
                        holder = MobEffects.SPEED;
                        if (callSite != null) break block12;
                        if (holder2 != holder) break block13;
                        return this.B.a();
                    }
                    holder2 = holder3;
                    holder = MobEffects.STRENGTH;
                }
                if (l <= 0L || callSite != null) break block14;
                if (holder2 != holder) break block15;
                return this.C.a();
            }
            holder2 = holder3;
            holder = MobEffects.REGENERATION;
        }
        if (holder2 != holder) return false;
        return this.D.a();
    }

    private boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        Holder holder = (Holder)objectArray[1];
        l = I ^ l;
        Iterator<MobEffectInstance> iterator = lE.l.player.getActiveEffects().iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-5331503241782059950L, (long)l);
        while (iterator.hasNext()) {
            MobEffectInstance mobEffectInstance = iterator.next();
            if (mobEffectInstance.getEffect() == holder) {
                return true;
            }
            if (callSite == null) continue;
        }
        return false;
    }

    @Override
    public void l() {
        int n;
        long l = I ^ 0x161040EAA2A0L;
        long l10 = l ^ 0x28CC25FECD98L;
        int[] nArray = v__.b();
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            n = r1.a(objectArray);
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        try {
            if (n != -1) {
                lE.l.player.getInventory().setSelectedSlot(this.G);
            }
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
    @EventHandler(priority=68)
    public void a(RotationEvent rotationEvent) {
        double d;
        double d9;
        block32: {
            boolean bl;
            long l;
            long l10;
            block31: {
                long l11;
                block30: {
                    boolean bl2;
                    long l12;
                    long l13 = l12 = I ^ 0x7029E9A23224L;
                    l11 = l13 ^ 0xBBDC1C79061L;
                    l10 = l13 ^ 0x56E435C3BD4BL;
                    long l14 = l13 ^ 0x3DA4ED9F10B2L;
                    l = l13 ^ 0xD30FB1F5B1FL;
                    int[] nArray = v__.b();
                    try {
                        Object[] objectArray = new Object[3];
                        objectArray[2] = true;
                        objectArray[1] = l14;
                        objectArray[0] = (RotationMode)this.z.a();
                        if (rotationEvent.b(objectArray)) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        bl2 = this.F.isEmpty();
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        if (bl2) break block30;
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
                        if (lE.l.player.getInventory().getSelectedItem().getItem() == Items.BOW) break block31;
                    }
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l11;
                this.m(objectArray);
                return;
            }
            boolean bl3 = lE.l.options.keyUse.isDown();
            try {
                bl = bl3;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException4) {
                    try {
                        throw new RuntimeException(matchException4);
                    }
                    catch (MatchException matchException5) {
                        throw new RuntimeException(matchException5);
                    }
                }
            }
            {
                if (bl) break block32;
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = (int)((Integer)this.F.get(0));
            objectArray[0] = l;
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = 9;
            objectArray2[0] = l10;
            tt_.a(new Object[0]).b(objectArray).b(objectArray2);
            lE.l.options.keyUse.setDown(true);
            return;
        }
        try {
            try {
                double d10 = (double)BowItem.getPowerForTime(lE.l.player.getTicksUsingItem()) - this.A.a(new Object[0]);
                if ((d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1)) < 0) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            double d11 = lE.l.player.getX() - ((ClientPlayerEntityAccessor)((Object)lE.l.player)).getLastXClient();
            d9 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            try {
                if (d9 != false) return;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            double d12 = lE.l.player.getZ() - ((ClientPlayerEntityAccessor)((Object)lE.l.player)).getLastZClient();
            d = d12 == 0.0 ? 0 : (d12 > 0.0 ? 1 : -1);
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            if (d != false) return;
            this.H = () -> {
                long l;
                long l10 = l = I ^ 0x1AF65D79C678L;
                long l11 = l10 ^ 0x3C3B81184917L;
                long l12 = l10 ^ 0x67EF4FC4AF43L;
                int n = (Integer)this.F.get(0);
                try {
                    this.F.remove(0);
                    lE.l.options.keyUse.setDown(false);
                    lE.l.gameMode.releaseUsingItem(lE.l.player);
                    if (n != 9) {
                        Object[] objectArray = new Object[2];
                        objectArray[1] = 9;
                        objectArray[0] = l12;
                        Object[] objectArray2 = new Object[2];
                        objectArray2[1] = n;
                        objectArray2[0] = l11;
                        tt_.a(new Object[0]).b(objectArray).b(objectArray2);
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            };
            rotationEvent.e = lE.l.player.getYRot();
            rotationEvent.f = -90.0f;
            rotationEvent.a(new Object[0]);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @EventHandler
    public void a(gH gH2) {
        Runnable runnable;
        long l = I ^ 0x7B2DD146185AL;
        long l10 = l ^ 0x46085E73FD9EL;
        int[] nArray = v__.b();
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = a__.Sequential;
            if (gH2.a(objectArray)) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            runnable = this.H;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        runnable.run();
        this.H = null;
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        I = 108376614413088L;
        L = new HashMap(13);
        x = new lE();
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

