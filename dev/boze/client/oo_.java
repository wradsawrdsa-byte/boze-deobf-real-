/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.FloatOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.aC;
import dev.boze.client.aH;
import dev.boze.client.aK;
import dev.boze.client.dP;
import dev.boze.client.j3;
import dev.boze.client.lK;
import dev.boze.client.lL;
import dev.boze.client.lN;
import dev.boze.client.mY;
import dev.boze.client.mixininterfaces.IEndCrystalEntity;
import dev.boze.client.mixininterfaces.ILivingEntity;
import dev.boze.client.oB;
import dev.boze.client.od_;
import dev.boze.client.oz_;
import dev.boze.client.rP;
import dev.boze.client.sL;
import dev.boze.client.tB;
import dev.boze.client.tr_;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.game.ServerboundAttackPacket;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oo_
implements MinecraftAccess,
j3 {
    private final rP a;
    public final FloatOption b;
    public final FloatOption c;
    public final FloatOption d;
    public final ModeOption e;
    public final BooleanOption f;
    private final Option[] g;
    private final lK h;
    public final Timer i;
    private boolean j;
    private static boolean k;
    private static final long m;
    private static final Map p;

    public oo_(lK lK2, int n, short s, int n10) {
        long l;
        long l10 = l = ((long)n << 32 | (long)s << 48 >>> 32 | (long)n10 << 48 >>> 48) ^ m;
        long l11 = l10 ^ 0x71289E55B70L;
        long l12 = l10 ^ 0x552CADE4C904L;
        int n11 = (int)(l12 >>> 32);
        int n12 = (int)(l12 << 32 >>> 48);
        int n13 = (int)(l12 << 48 >>> 48);
        long l13 = l10 ^ 0x77E684EC154FL;
        this.a = new rP("Break", "Break settings\nDelays, ranges, etc.\n");
        this.b = new FloatOption("Range", 3.0f, 1.0f, 6.0f, n11, 0.1f, "Break range for breaking visible crystals", (short)n12, this.a, n13);
        this.c = new FloatOption("WallsRange", 3.0f, 0.0f, 6.0f, n11, 0.1f, "Break range for breaking crystals through walls", (short)n12, this.a, n13);
        this.d = new FloatOption("BreakDelay", 0.0f, 0.0f, 10.0f, n11, 0.05f, "Break delay (in ticks)", (short)n12, this.a, n13);
        this.e = new ModeOption("Inhibit", aC.On, "Avoid unnecessary attacks\n - Off: Don't inhibit attacks, not recommended\n - On: Inhibit attacks\n - Strict: Inhibit attacks, and abandon failed attacks\n", l11, (Option)this.a);
        this.f = new BooleanOption("Fast", false, l13, "Fast break\nIncreases speed by a tiny bit\n", (Option)this.a);
        this.i = new Timer();
        this.j = false;
        this.h = lK2;
        lK lK3 = lK2;
        this.b.d(new Object[]{() -> {
            boolean bl;
            long l = m ^ 0x70CCF3901F0EL;
            try {
                bl = lK2.C.a(new Object[0]) == RotationMode.NCP;
            }
            catch (MatchException matchException) {
                throw oo_.a((Exception)matchException);
            }
            return bl;
        }});
        lK lK4 = lK2;
        this.c.d(new Object[]{() -> {
            boolean bl;
            long l = m ^ 0x64A0B6507A12L;
            try {
                bl = lK2.C.a(new Object[0]) == RotationMode.NCP;
            }
            catch (MatchException matchException) {
                throw oo_.a((Exception)matchException);
            }
            return bl;
        }});
        this.g = new Option[]{this.a, this.b, this.c, this.d, this.e, this.f};
    }

    @Override
    public Option[] a(Object[] objectArray) {
        return this.g;
    }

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
    // removed duplicate method

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public void b(Object[] objectArray) {
        this.j = true;
    }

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
    public boolean c(Object[] objectArray) {
        CallSite callSite;
        boolean bl;
        CallSite callSite2;
        long l;
        Entity[] entityArray;
        long l10;
        block55: {
            BlockPos blockPos;
            int n;
            block57: {
                Object object;
                block56: {
                    block54: {
                        CallSite callSite3;
                        long l11;
                        block53: {
                            l10 = (Long)objectArray[0];
                            Vec3 vec3 = (Vec3)objectArray[1];
                            n = (Integer)objectArray[2];
                            entityArray = (Entity[])objectArray[3];
                            long l12 = l10 = m ^ l10;
                            long l13 = l12 ^ 0x3F777B4E6526L;
                            long l14 = l12 ^ 0x6738805DE349L;
                            l11 = l12 ^ 0x43B636FC2D0FL;
                            l = l12 ^ 0x266103FD888AL;
                            callSite2 = StringDecryptor.a("r", (long)-6519825055827046707L, (long)l10);
                            Object[] objectArray2 = new Object[1];
                            objectArray2[0] = l13;
                            Object object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6505597910245721431L, (long)l10);
                            if (callSite2 != false) return (boolean)object2;
                            if (object2 != false) {
                                Object[] objectArray3 = new Object[1];
                                objectArray3[0] = l14;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-6507769241472015520L, (long)l10);
                                object2 = false;
                                return (boolean)object2;
                            }
                            blockPos = BlockPos.containing(vec3).below();
                            if (this.h.D.j.a().booleanValue() && this.h.ah.k != null && blockPos.equals(StringDecryptor.a("\u00fd", (Object)this.h.ah.k, (long)-6457144086495074399L, (long)l10)) && this.h.ah.n < this.h.ah.o) {
                                return false;
                            }
                            bl = false;
                            Object[] objectArray4 = new Object[1];
                            objectArray4[0] = l14;
                            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-6507769241472015520L, (long)l10);
                            callSite3 = callSite2;
                            if (l10 <= 0L) break block53;
                            if (callSite3 == false) {
                                if (object != false) {
                                    bl = true;
                                }
                                Object[] objectArray5 = new Object[1];
                                objectArray5[0] = l13;
                                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-6505597910245721431L, (long)l10);
                            }
                            if (l10 <= 0L) break block54;
                            callSite3 = callSite2;
                        }
                        if (callSite3 != false) break block54;
                        if (object != false) {
                            return false;
                        }
                        if (l10 <= 0L) break block55;
                        Object[] objectArray6 = new Object[1];
                        objectArray6[0] = l11;
                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-6517156550339476840L, (long)l10);
                    }
                    if (l10 <= 0L) break block56;
                    if (object == false) break block57;
                    object = bl;
                }
                if (object == false) return false;
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = l;
                objectArray7[0] = this.h;
                tB.i(objectArray7);
                return false;
            }
            try {
                oo_.l.player.connection.send(new ServerboundAttackPacket(n));
                mY.D = System.currentTimeMillis();
                oo_.l.player.swing(InteractionHand.MAIN_HAND);
                Object[] objectArray8 = new Object[2];
                objectArray8[1] = n;
                objectArray8[0] = blockPos;
                StringDecryptor.a("\u00fd", (Object)this.h.ah, (Object)objectArray8, (long)-6348950150115231201L, (long)l10);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        boolean bl2 = bl;
        CallSite callSite4 = callSite2;
        if (l10 >= 0L) {
            if (callSite4 == false) {
                block51: {
                    try {
                        if (!bl2) break block51;
                    }
                    catch (Exception exception) {
                        throw exception;
                    }
                    catch (Exception exception) {
                        throw exception;
                    }
                    Object[] objectArray9 = new Object[2];
                    objectArray9[1] = l;
                    objectArray9[0] = this.h;
                    tB.i(objectArray9);
                }
                bl2 = this.h.Q.a();
            }
            callSite4 = callSite2;
        }
        if (callSite4 != false) return bl2;
        try {
            if (!bl2) return true;
        }
        catch (Exception exception) {
            throw exception;
        }
        catch (Exception exception) {
            throw exception;
        }
        if (entityArray == null) return true;
        int n = 1;
        do {
            block58: {
                block52: {
                    if (n >= entityArray.length) return true;
                    try {
                        if (entityArray[n] == null) break block52;
                    }
                    catch (Exception exception) {
                        throw exception;
                    }
                    catch (Exception exception) {
                        throw exception;
                    }
                    Entity entity = entityArray[n];
                    callSite = callSite2;
                    if (l10 < 0L) continue;
                    if (callSite != false) break block58;
                    if (entity instanceof LivingEntity) {
                        LivingEntity livingEntity = (LivingEntity)entity;
                        ((ILivingEntity)((Object)livingEntity)).boze$setDamageSyncTime(System.currentTimeMillis());
                    }
                }
                ++n;
            }
            callSite = callSite2;
        } while (callSite == false);
        return true;
    }

    /*
     * Unable to fully structure code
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean d(Object[] var1_1) {
        Object v0 = null;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v9 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        long var5_4 = 0L;
        Object var7_5 = null;
        block27: {
            block28: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (EndCrystal)var1_1[1];
                var5_4 = (var2_2 = oo_.m ^ var2_2) ^ 44973471463442L;
                var7_5 = StringDecryptor.a("r", (long)6695038236769007520L, (long)var2_2);
                v0 = this;
                if (var7_5 == false) {
                    try {
                        v1 = new Object[3];
                        v1[2] = oo_.l.player.position();
                        v1[1] = var5_4;
                        v1[0] = var4_3.position();
                        if (StringDecryptor.a("\u00fd", (Object)v0.h.C, (Object)v1, (long)6864112446408491729L, (long)var2_2) == false) {
                            return false;
                        }
                    }
                    catch (MatchException v2) {
                        throw v2;
                    }
                    catch (MatchException v3) {
                        throw v3;
                    }
                    v0 = this;
                }
                if (v0.e.a() == aC.Off) return (boolean)1;
                try {
                    v4 = ((IEndCrystalEntity)var4_3).isAbandoned();
                    v5 /* !! */  = var7_5;
                    if (var2_2 < 0L) break block27;
                    if (v5 /* !! */  != false) break block28;
                }
                catch (MatchException v6) {
                    throw v6;
                }
                catch (MatchException v7) {
                    throw v7;
                }
                if (v4 != 0) {
                    return false;
                }
                v4 = ((IEndCrystalEntity)var4_3).getHitsSinceLastAttack();
            }
            v5 /* !! */  = var7_5;
        }
        if (var2_2 < 0L) { /* pseudo: GOTO lbl49 */ }
        if (v5 /* !! */  != false) return (boolean)v4;
        try {
            v5 /* !! */  = (CallSite)this.h.R.a(new Object[0]);
lbl49:
            // 2 sources

            if (v4 <= v5 /* !! */ ) return (boolean)1;
        }
        catch (MatchException v9) {
            throw v9;
        }
        catch (MatchException v10) {
            throw v10;
        }
        cfr_temp_0 = (double)(System.currentTimeMillis() - ((IEndCrystalEntity)var4_3).getLastAttackTime()) - StringDecryptor.a("r", (Object)new Object[0], (long)6902912293532158634L, (long)var2_2).c.a;
        v4 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
        if (var7_5 != false) return (boolean)v4;
        if (v4 >= 0) return (boolean)1;
        return false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x72D17A973BE7L;
        long l12 = l10 ^ 0x7D5D3E1B1691L;
        long l13 = l10 ^ 0x3BC578AFFFACL;
        long l14 = l10 ^ 0x439DF39074C5L;
        CallSite callSite = StringDecryptor.a("r", (long)-646616841599542193L, (long)l);
        boolean bl = this.h.C.k.a();
        if (callSite == false) {
            try {
                if (!bl) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = oo_.l.player.hasEffect(MobEffects.WEAKNESS);
        }
        if (callSite == false) {
            block26: {
                try {
                    if (bl) break block26;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                boolean bl2 = tB.c(objectArray2).is(ItemTags.SPEARS);
                if (!bl2) {
                    return false;
                }
            }
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            bl = tB.c(objectArray3).is(ItemTags.SWORDS);
        }
        if (callSite != false) return bl;
        if (bl) {
            return false;
        }
        if (this.h.C.j.a() == dP.Off) {
            return false;
        }
        Object[] objectArray4 = new Object[3];
        objectArray4[2] = (dP)this.h.C.j.a();
        objectArray4[1] = oB.b;
        objectArray4[0] = l14;
        int n = tr_.a(objectArray4);
        if (n == -1) {
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = ((dP)this.h.C.j.a()).swapMode;
            objectArray5[1] = oB::a;
            objectArray5[0] = l13;
            n = tr_.h(objectArray5);
        }
        Object[] objectArray6 = new Object[5];
        objectArray6[4] = l12;
        objectArray6[3] = n;
        objectArray6[2] = (dP)this.h.C.j.a();
        objectArray6[1] = 26;
        objectArray6[0] = this.h;
        return tB.e(objectArray6);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = m ^ l;
        long l11 = l10 ^ 0x565FCC36F5A1L;
        long l12 = l10 ^ 0x32FDE9ED75C8L;
        long l13 = l10 ^ 0xFF88DFCDBB2L;
        CallSite callSite = StringDecryptor.a("r", (long)4132050134065577729L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        boolean bl = tB.c(objectArray2).is(ItemTags.SPEARS);
        if (callSite != false) {
            try {
                if (!bl) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl = k;
        }
        if (callSite == false) return bl;
        try {
            if (bl) return true;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        k = true;
        Object[] objectArray3 = new Object[]{};
        String string = "Can't attack crystals fast enough while holding a spear";
        CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)this.h, (long)4069883348960209435L, (long)l);
        Object[] objectArray4 = new Object[4];
        objectArray4[3] = objectArray3;
        objectArray4[2] = string;
        objectArray4[1] = callSite2;
        objectArray4[0] = l12;
        ChatUtility.g(objectArray4);
        objectArray3 = new Object[]{};
        string = this.h.C.k.a() != false ? "No weapon found to swap to while holding the spear" : "Enable AntiWeakness to auto-swap to a weapon for this";
        callSite2 = StringDecryptor.a("\u00fd", (Object)this.h, (long)4069883348960209435L, (long)l);
        Object[] objectArray5 = new Object[4];
        objectArray5[3] = objectArray3;
        objectArray5[2] = string;
        objectArray5[1] = callSite2;
        objectArray5[0] = l13;
        ChatUtility.d(objectArray5);
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l10 = l = m ^ l;
            long l11 = l10 ^ 0x66A09BEB01A2L;
            long l12 = l10 ^ 0x57480820213CL;
            CallSite callSite = StringDecryptor.a("r", (long)8178116313376831272L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l11;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)8091125217330191846L, (long)l);
            if (callSite != false) {
                try {
                    if (object == false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = (double)((float)this.h.C.m.a(new Object[0]).intValue() * 50.0f * this.h.ah.b);
                objectArray3[0] = l12;
                object = ((od_)((Object)StringDecryptor.a("r", (Object)new Object[0], (long)8235965253113898794L, (long)l))).d.c.a(objectArray3);
            }
            if (callSite == false) return (boolean)object;
            if (object == false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean h(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = m ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-4532965237191506111L, (long)l);
        Object object = StringDecryptor.a("\u00fd", (Object)this.h.C, (Object)new Object[0], (long)-4374887394764055576L, (long)l);
        if (callSite != false) {
            try {
                if (object != RotationMode.NCP) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.h.C.j.a();
        }
        dP dP2 = dP.Normal;
        if (l >= 0L && callSite != false) {
            try {
                if (object == dP2) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.h.C.j.a();
            dP2 = dP.Silent;
        }
        if (object == dP2) return true;
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean i(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            long l10 = (l = m ^ l) ^ 0xA6F1C38072DL;
            CallSite callSite = StringDecryptor.a("r", (long)8639863315938155695L, (long)l);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)8558562552000863081L, (long)l);
            if (callSite == false) {
                try {
                    if (object == false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.h.C.m.a(new Object[0]);
            }
            if (callSite != false) return (boolean)object;
            if (object > 0) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    private static /* synthetic */ boolean lambda$findCrystalTarget$0(EndCrystal endCrystal) {
        return true;
    }

    static {
        m = 83527170109899L;
        p = new HashMap(13);
        k = false;
    }

    private static String a(byte[] byArray) {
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

