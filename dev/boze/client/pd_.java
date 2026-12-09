/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.StringDecryptor;
import dev.boze.client.b8;
import dev.boze.client.bI;
import dev.boze.client.lj_;
import dev.boze.client.mh_;
import dev.boze.client.tP;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pd_ {
    public final EquipmentSlot a;
    private int b;
    private int c;
    private int d;
    private int e;
    public final mh_ f;
    private static final long g = 52998485936140L;
    private static final Map j = new HashMap(13);

    public pd_(mh_ mh_2, EquipmentSlot equipmentSlot) {
        mh_ mh_3 = mh_2;
        Objects.requireNonNull(mh_3);
        this.f = mh_3;
        this.a = equipmentSlot;
    }

    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.b = -1;
        this.c = -1;
        this.d = -1;
        this.e = 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        block6: {
            ItemStack itemStack = (ItemStack)objectArray[0];
            long l = (Long)objectArray[1];
            int n = (Integer)objectArray[2];
            long l10 = (l = g ^ l) ^ 0x11BB0EFD02A7L;
            int n10 = (int)(l10 >>> 48);
            int n11 = (int)(l10 << 16 >>> 32);
            int n12 = (int)(l10 << 48 >>> 48);
            Object[] objectArray2 = new Object[5];
            objectArray2[4] = (int)((char)n12);
            objectArray2[3] = true;
            objectArray2[2] = n11;
            objectArray2[1] = itemStack;
            objectArray2[0] = (int)((short)n10);
            CallSite callSite = StringDecryptor.a("r", (Object)objectArray2, (long)-3485132298263160362L, (long)l);
            CallSite callSite2 = StringDecryptor.a("r", (long)-3681519943098855737L, (long)l);
            if (callSite2 != null) {
                try {
                    if (callSite <= this.c) break block6;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.c = (int)callSite;
            }
            this.b = n;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c(Object[] objectArray) {
        ItemStack itemStack;
        long l;
        long l10;
        int n;
        int n10;
        int n11;
        long l11;
        block25: {
            long l12;
            block23: {
                block26: {
                    CallSite callSite;
                    long l13;
                    block24: {
                        l11 = (Long)objectArray[0];
                        long l14 = l11 = g ^ l11;
                        l13 = l14 ^ 0x76FC486B7FEAL;
                        l12 = l14 ^ 0x3601FC5F6590L;
                        long l15 = l14 ^ 0x6F699F7F8BAFL;
                        n11 = (int)(l15 >>> 48);
                        n10 = (int)(l15 << 16 >>> 32);
                        n = (int)(l15 << 48 >>> 48);
                        l10 = l14 ^ 0x2F5FE024794BL;
                        l = l14 ^ 0x695AF80B419L;
                        long l16 = l14 ^ 0x6DA854BF62D6L;
                        CallSite callSite2 = StringDecryptor.a("r", (long)5035274851255912399L, (long)l11);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l16;
                        if (StringDecryptor.a("\u00fd", (Object)this.f, (Object)objectArray2, (long)5011723550348255073L, (long)l11) != false) {
                            return;
                        }
                        itemStack = MinecraftAccess.l.player.getItemBySlot(this.a);
                        try {
                            if (itemStack.getItem() != Items.ELYTRA) break block23;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (itemStack.getDamageValue() < itemStack.getMaxDamage() - 10) break block24;
                        this.d = -1;
                        break block26;
                    }
                    try {
                        pd_ pd_2 = this;
                        Object[] objectArray3 = new Object[1];
                        objectArray3[0] = l13;
                        callSite = StringDecryptor.a("\u00fd", (Object)this.f, (Object)objectArray3, (long)5123889494555801348L, (long)l11);
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    pd_2.d = callSite != false ? 690420 : -1;
                }
                this.e = itemStack.getMaxDamage() - itemStack.getDamageValue();
                return;
            }
            Object[] objectArray4 = new Object[3];
            objectArray4[2] = this.f.at;
            objectArray4[1] = l12;
            objectArray4[0] = itemStack;
            tP.a(objectArray4);
            try {
                if (!this.f.at.containsKey(Enchantments.BINDING_CURSE)) break block25;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            this.d = Integer.MAX_VALUE;
            return;
        }
        Object[] objectArray5 = new Object[5];
        objectArray5[4] = (int)((char)n);
        objectArray5[3] = true;
        objectArray5[2] = n10;
        objectArray5[1] = itemStack;
        objectArray5[0] = (int)((short)n11);
        this.d = (int)StringDecryptor.a("r", (Object)objectArray5, (long)5091931194003165406L, (long)l11);
        Object[] objectArray6 = new Object[2];
        objectArray6[1] = l10;
        objectArray6[0] = this.d;
        this.d = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)4995477101776045326L, (long)l11);
        Object[] objectArray7 = new Object[3];
        objectArray7[2] = itemStack;
        objectArray7[1] = l;
        objectArray7[0] = this.d;
        this.d = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)4900579257407597679L, (long)l11);
        if (!itemStack.isEmpty()) {
            this.e = itemStack.getMaxDamage() - itemStack.getDamageValue();
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public int a() {
        boolean bl;
        long l = g ^ 0x4E03D501652DL;
        long l10 = l ^ 0x17421BC74883L;
        String string = b8.b();
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            bl = this.f.b(objectArray);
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
            if (!bl) return this.c;
            if (this.e > 15) return this.c;
        }
        return -1;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d(Object[] objectArray) {
        pd_ pd_2;
        boolean bl;
        long l;
        long l10;
        long l11;
        long l12;
        block57: {
            l12 = (Long)objectArray[0];
            long l13 = l12 = g ^ l12;
            l11 = l13 ^ 0x62257282F22L;
            l10 = l13 ^ 0xFFF0A98FBF4L;
            l = l13 ^ 0x368AF29FFF68L;
            long l14 = l13 ^ 0x1CF4A4759157L;
            long l15 = l13 ^ 0x3D5CC626618EL;
            long l16 = l13 ^ 0x66F56EC666C8L;
            CallSite callSite = StringDecryptor.a("r", (long)4755493968935388113L, (long)l12);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l16;
            try {
                if (StringDecryptor.a("\u00fd", (Object)this.f, (Object)objectArray2, (long)4725176892201540479L, (long)l12) != false) return;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (this.d == Integer.MAX_VALUE) {
                return;
            }
            ItemStack itemStack = MinecraftAccess.l.player.getItemBySlot(this.a);
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = this.f.at;
            objectArray3[1] = l15;
            objectArray3[0] = itemStack;
            tP.a(objectArray3);
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = true;
            objectArray4[0] = l14;
            if (StringDecryptor.a("\u00fd", (Object)this.f, (Object)objectArray4, (long)4894980403790003732L, (long)l12) != false) {
                return;
            }
            bl = false;
            try {
                if (StringDecryptor.a("\u00fd", (Object)lj_.x, (Object)new Object[0], (long)4634469191002778061L, (long)l12) == false) break block57;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            boolean bl2 = lj_.x.F.a();
            if (!bl2) break block57;
            boolean bl3 = itemStack.isEmpty();
            if (bl3) break block57;
            boolean bl4 = itemStack.isDamageableItem();
            if (bl4) {
                float f = 1.0f - (float)itemStack.getDamageValue() / (float)itemStack.getMaxDamage();
                boolean bl5 = bl = f >= lj_.x.G.a(new Object[0]).floatValue();
            }
        }
        if (bl) {
            block58: {
                boolean bl6;
                try {
                    bl6 = lj_.x.H.a();
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!bl6) break block58;
                mh_ mh_2 = this.f;
                int n = this.a.getIndex();
                Object[] objectArray5 = new Object[2];
                objectArray5[1] = l11;
                objectArray5[0] = n;
                if (StringDecryptor.a("\u00fd", (Object)mh_2, (Object)objectArray5, (long)4791106625674088017L, (long)l12) != false) return;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = this.a.getIndex();
            objectArray6[0] = l10;
            StringDecryptor.a("\u00fd", (Object)this.f, (Object)objectArray6, (long)4826211992554699758L, (long)l12);
            return;
        }
        try {
            pd_2 = this;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (pd_2.c > this.d) {
            Object[] objectArray7 = new Object[3];
            objectArray7[2] = this.a.getIndex();
            objectArray7[1] = this.b;
            objectArray7[0] = l;
            StringDecryptor.a("\u00fd", (Object)this.f, (Object)objectArray7, (long)4653520332503169250L, (long)l12);
            return;
        }
        if (this.f.V.a() != bI.Strict) return;
        if (this.e > 15) return;
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = this.a.getIndex();
        objectArray8[0] = l10;
        StringDecryptor.a("\u00fd", (Object)this.f, (Object)objectArray8, (long)4826211992554699758L, (long)l12);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method
}

