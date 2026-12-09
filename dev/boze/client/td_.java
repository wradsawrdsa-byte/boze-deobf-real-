/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.a__;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.gH;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.kd_;
import dev.boze.client.mixin.KeyBindingAccessor;
import dev.boze.client.t3;
import dev.boze.client.v8;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.network.protocol.game.ClientboundMerchantOffersPacket;
import net.minecraft.network.protocol.game.ClientboundOpenScreenPacket;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import net.minecraft.network.protocol.game.ServerboundInteractPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.villager.AbstractVillager;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.entity.npc.villager.VillagerProfession;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class td_
implements MinecraftAccess {
    private static final Map a;
    private static final Map b;
    private static final Timer c;
    private static volatile UUID d;
    private static volatile int e;
    private static volatile int f;
    private static volatile long g;
    private static boolean h;
    private static volatile int i;
    private static AbstractVillager j;
    private static long k;
    private static long m;
    private static volatile long n;
    private static volatile long o;
    private static final long p;
    private static final Map s;

    public static v8 a(Object[] objectArray) {
        Object v8 = null;
        UUID uUID = (UUID)objectArray[0];
        return (v8)a.get(uUID);
    }

    // removed duplicate method

    private static void b(Object[] objectArray) {
        e = -1;
        f = -1;
        i = -1;
        n = 0L;
        o = 0L;
        k = 0L;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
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
    public static void c(Object[] objectArray) {
        long l;
        long l10;
        block35: {
            CallSite callSite;
            block33: {
                CallSite callSite2;
                block34: {
                    long l11;
                    long l12;
                    block31: {
                        block32: {
                            l10 = (Long)objectArray[0];
                            l10 = p ^ l10;
                            callSite2 = StringDecryptor.a("r", (long)-2308306542740915632L, (long)l10);
                            if (e == -1) return;
                            try {
                                if (td_.l.player == null) {
                                    return;
                                }
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            l12 = System.currentTimeMillis();
                            long l13 = n - 0L;
                            l = l13 == 0L ? 0 : (l13 < 0L ? -1 : 1);
                            callSite = callSite2;
                            if (l10 <= 0L) break block33;
                            if (callSite == null) break block34;
                            try {
                                if (l == false) break block31;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            long l14 = l12 - n - o;
                            l = l14 == 0L ? 0 : (l14 < 0L ? -1 : 1);
                            if (l10 <= 0L || callSite2 == null) break block32;
                            if (l < 0) return;
                            l = f;
                        }
                        if (l10 >= 0L) {
                            if (l != -1) {
                                td_.l.player.connection.send(new ServerboundContainerClosePacket(f));
                            }
                            c.a(new Object[0]);
                            l = 0;
                        }
                        if (l10 <= 0L) break block34;
                        td_.b(new Object[l]);
                        if (callSite2 != null) return;
                    }
                    l = (l11 = l12 - g - 0L) == 0L ? 0 : (l11 < 0L ? -1 : 1);
                }
                if (l10 <= 0L) break block35;
                callSite = callSite2;
            }
            if (callSite != null) {
                if (l <= 0) return;
                l = f;
            }
        }
        if (l10 > 0L) {
            if (l != -1) {
                td_.l.player.connection.send(new ServerboundContainerClosePacket(f));
            }
            l = 0;
        }
        td_.b(new Object[l]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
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
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        ItemStack itemStack = (ItemStack)objectArray[1];
        l = p ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-1793821753836338500L, (long)l);
        Item item = itemStack.getItem();
        if (callSite != null) {
            try {
                if (item == Items.NAME_TAG) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            item = itemStack.getItem();
        }
        boolean bl = item instanceof SpawnEggItem;
        if (callSite == null) return bl;
        if (bl) return false;
        return true;
    }

    // removed duplicate method

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void e(Object[] objectArray) {
        Minecraft minecraft;
        AbstractVillager abstractVillager;
        gH gH2;
        block16: {
            block17: {
                block15: {
                    AbstractVillager abstractVillager2;
                    CallSite callSite;
                    block14: {
                        long l = (Long)objectArray[0];
                        gH2 = (gH)objectArray[1];
                        RotationMode rotationMode = (RotationMode)((Object)objectArray[2]);
                        boolean bl = (Boolean)objectArray[3];
                        long l10 = (l = p ^ l) ^ 0x230D5B57F755L;
                        callSite = StringDecryptor.a("r", (long)-5988561837063681725L, (long)l);
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = bl;
                        objectArray2[1] = rotationMode == RotationMode.NCP ? a__.Sequential : a__.Vanilla;
                        objectArray2[0] = l10;
                        if (gH2.b(objectArray2)) {
                            return;
                        }
                        abstractVillager = j;
                        j = null;
                        abstractVillager2 = abstractVillager;
                        if (callSite == null) break block14;
                        if (abstractVillager2 == null) break block15;
                        abstractVillager2 = abstractVillager;
                    }
                    if (!abstractVillager2.isAlive()) break block15;
                    minecraft = l;
                    if (callSite == null) break block16;
                    if (minecraft.gui.screen() == null) break block17;
                }
                return;
            }
            td_.h(new Object[]{abstractVillager});
            minecraft = l;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = abstractVillager.getBoundingBox();
        objectArray3[0] = minecraft.player.getEyePosition();
        Vec3 vec3 = t3.a(objectArray3);
        Vec3 vec32 = vec3.subtract(abstractVillager.getX(), abstractVillager.getY(), abstractVillager.getZ());
        h = true;
        try {
            td_.l.player.connection.send(new ServerboundInteractPacket(abstractVillager.getId(), InteractionHand.MAIN_HAND, vec32, false));
        }
        finally {
            h = false;
        }
        gH2.a(new Object[0]);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void f(Object[] objectArray) {
        hc_ hc_3;
        hc_ hc_4;
        AbstractVillager abstractVillager;
        long l;
        int n;
        double d;
        hb_ hb_2;
        block13: {
            kd_ kd_2;
            block12: {
                block11: {
                    long l10 = (Long)objectArray[0];
                    hb_2 = (hb_)objectArray[1];
                    d = (Double)objectArray[2];
                    long l11 = l10 = p ^ l10;
                    long l12 = l11 ^ 0xC2D04360681L;
                    long l13 = l11 ^ 0x675D2C895110L;
                    long l14 = l11 ^ 0x50B57CC66843L;
                    n = (int)(l14 >>> 32);
                    l = l14 << 32 >>> 32;
                    CallSite callSite = StringDecryptor.a("r", (long)3886151846760370249L, (long)l10);
                    boolean bl = hb_2.a(new Object[0]);
                    if (callSite != null) {
                        if (bl) {
                            return;
                        }
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l13;
                        bl = td_.c(objectArray2);
                    }
                    if (!bl) {
                        return;
                    }
                    Object[] objectArray3 = new Object[1];
                    objectArray3[0] = l12;
                    j = abstractVillager = td_.a(objectArray3);
                    if (abstractVillager == null) {
                        return;
                    }
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = td_.a(new Object[]{abstractVillager});
                    objectArray4[0] = td_.l.player.getEyePosition();
                    hc_4 = hd_.a(objectArray4);
                    kd_2 = kd_.x;
                    if (callSite == null) break block12;
                    try {
                        if (kd_2.O != null) break block11;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    hc_3 = new hc_(td_.l.player);
                    break block13;
                }
                kd_2 = kd_.x;
            }
            hc_3 = kd_2.O;
        }
        hc_ hc_5 = hc_3;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = d;
        objectArray5[0] = hc_4;
        hc_ hc_6 = hc_5.f(objectArray5);
        AbstractVillager abstractVillager2 = abstractVillager;
        Object[] objectArray6 = new Object[3];
        objectArray6[2] = l;
        objectArray6[1] = n;
        objectArray6[0] = hc_2 -> {
            long l = p ^ 0x2AE213C79B5AL;
            long l10 = l ^ 0x10429727F74BL;
            Object[] objectArray = new Object[3];
            objectArray[2] = abstractVillager2;
            objectArray[1] = l10;
            objectArray[0] = hc_2;
            return td_.e(objectArray);
        };
        hb_2.a(new Object[]{hc_6.c(objectArray6)});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void g(Object[] objectArray) {
        long l;
        AbstractVillager abstractVillager;
        block29: {
            EntityHitResult entityHitResult;
            long l10;
            int n;
            int n10;
            block31: {
                block30: {
                    block28: {
                        gH gH2 = (gH)objectArray[0];
                        long l11 = (Long)objectArray[1];
                        n10 = (Integer)objectArray[2];
                        n = (Integer)objectArray[3];
                        long l12 = l11 = p ^ l11;
                        l10 = l12 ^ 0x6A4AF1615DEDL;
                        long l13 = l12 ^ 0x6F960D6787AFL;
                        CallSite callSite = StringDecryptor.a("r", (long)-2066753892480219402L, (long)l11);
                        if (gH2.b != a__.Vanilla) {
                            return;
                        }
                        abstractVillager = j;
                        if (callSite == null) break block30;
                        try {
                            if (abstractVillager == null) break block28;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        boolean bl = abstractVillager.isAlive();
                        if (!bl) break block28;
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l13;
                        if (td_.c(objectArray2)) break block31;
                    }
                    k = 0L;
                }
                return;
            }
            HitResult hitResult = td_.l.hitResult;
            if (!(hitResult instanceof EntityHitResult) || (entityHitResult = (EntityHitResult)hitResult).getEntity() != abstractVillager) {
                k = 0L;
                return;
            }
            l = System.currentTimeMillis();
            try {
                if (k != 0L) break block29;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            k = l;
            Object[] objectArray3 = new Object[3];
            objectArray3[2] = l10;
            objectArray3[1] = n;
            objectArray3[0] = n10;
            m = td_.a(objectArray3);
        }
        if (l - k < m) {
            return;
        }
        j = null;
        k = 0L;
        td_.h(new Object[]{abstractVillager});
        i = abstractVillager.getId();
        ((KeyBindingAccessor)((Object)td_.l.options.keyUse)).setClickCount(1);
    }

    private static void h(Object[] objectArray) {
        AbstractVillager abstractVillager = (AbstractVillager)objectArray[0];
        b.put(abstractVillager.getUUID(), System.currentTimeMillis());
        d = abstractVillager.getUUID();
        e = abstractVillager.getId();
        g = System.currentTimeMillis();
        c.a(new Object[0]);
    }

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void i(Object[] objectArray) {
        block23: {
            ServerboundInteractPacket serverboundInteractPacket;
            Object object;
            long l;
            block22: {
                block21: {
                    l = (Long)objectArray[0];
                    fW fW2 = (fW)objectArray[1];
                    l = p ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)-7231797021816979964L, (long)l);
                    if (h) {
                        return;
                    }
                    object = fW2.c;
                    try {
                        if (!(object instanceof ServerboundInteractPacket)) break block21;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    serverboundInteractPacket = (ServerboundInteractPacket)object;
                    try {
                        if (StringDecryptor.a("\u00fd", (Object)serverboundInteractPacket, (long)-7460485823700975729L, (long)l) == i) {
                        }
                        break block22;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                }
                return;
                i = -1;
                return;
            }
            if (td_.l.level == null) {
                return;
            }
            Entity entity = td_.l.level.getEntity((int)StringDecryptor.a("\u00fd", (Object)serverboundInteractPacket, (long)-7460485823700975729L, (long)l));
            try {
                if (!(entity instanceof AbstractVillager)) break block23;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = (AbstractVillager)entity;
            td_.b(new Object[0]);
            j = null;
            d = ((Entity)object).getUUID();
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void j(Object[] objectArray) {
        Object v8 = null;
        fV fV2 = (fV)objectArray[0];
        int n = (Integer)objectArray[1];
        long l = (Long)objectArray[2];
        int n10 = (Integer)objectArray[3];
        long l10 = (l = p ^ l) ^ 0x28508803EA15L;
        Object object = fV2.c;
        CallSite callSite = StringDecryptor.a("r", (long)6100451505216499982L, (long)l);
        if (object instanceof ClientboundOpenScreenPacket) {
            ClientboundOpenScreenPacket clientboundOpenScreenPacket;
            ClientboundOpenScreenPacket clientboundOpenScreenPacket2 = (ClientboundOpenScreenPacket)object;
            if (e == -1) return;
            try {
                clientboundOpenScreenPacket = clientboundOpenScreenPacket2;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (StringDecryptor.a("\u00fd", (Object)clientboundOpenScreenPacket, (long)6243435654241613426L, (long)l) != MenuType.MERCHANT) {
                return;
            }
            f = (int)StringDecryptor.a("\u00fd", (Object)clientboundOpenScreenPacket2, (long)6111567788360123701L, (long)l);
            fV2.b(new Object[]{true});
            return;
        }
        object = fV2.c;
        if (!(object instanceof ClientboundMerchantOffersPacket)) return;
        ClientboundMerchantOffersPacket clientboundMerchantOffersPacket = (ClientboundMerchantOffersPacket)object;
        object = d;
        if (object == null) {
            return;
        }
        a.put(object, new v8(((MerchantOffers)((Object)StringDecryptor.a("\u00fd", (Object)clientboundMerchantOffersPacket, (long)6143947519910201126L, (long)l))).copy(), (int)StringDecryptor.a("\u00fd", (Object)clientboundMerchantOffersPacket, (long)6244757214966231649L, (long)l), System.currentTimeMillis()));
        try {
            if (f == -1) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        if (StringDecryptor.a("\u00fd", (Object)clientboundMerchantOffersPacket, (long)6140534867151562052L, (long)l) != f) return;
        fV2.b(new Object[]{true});
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l10;
        objectArray2[1] = n10;
        objectArray2[0] = n;
        o = td_.a(objectArray2);
        td_.n = System.currentTimeMillis();
    }

    static {
        p = 139986449979159L;
        s = new HashMap(13);
        a = new ConcurrentHashMap();
        b = new HashMap();
        c = new Timer();
        d = null;
        e = -1;
        f = -1;
        g = 0L;
        h = false;
        i = -1;
        j = null;
        k = 0L;
        m = 0L;
        n = 0L;
        o = 0L;
    }
}

