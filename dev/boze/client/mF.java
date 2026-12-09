/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.b8;
import dev.boze.client.gh_;
import dev.boze.client.mC;
import dev.boze.client.r1;
import dev.boze.client.s6;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.wolf.Wolf;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.zombie.ZombifiedPiglin;

public class mF
extends Module {
    public static final mF x;
    private BooleanOption y;
    private BooleanOption z;
    private BooleanOption A;
    private static final long B;
    private static final Map E;

    public mF() {
        long l = B ^ 0x30D9D638762AL;
        long l10 = l ^ 0x1BBE6A361A40L;
        super("NoEntityTrace", "Skip entity tracing", ModuleCategory.Misc, l10);
        this.y = new BooleanOption("PickaxeOnly", true, "Only skip trace when holding a pickaxe");
        this.z = new BooleanOption("SwordOnly", false, "Only skip trace when holding a sword");
        this.A = new BooleanOption("AntiAnger", false, "Only skip trace for non-angered neutral mobs");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        boolean bl;
        long l = (Long)objectArray[0];
        long l10 = (l = B ^ l) ^ 0x1F54B46B3FCCL;
        CallSite callSite = StringDecryptor.a("r", (long)-800022794068314422L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        boolean bl2 = r1.a(objectArray2);
        if (callSite != null) {
            try {
                if (!bl2) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            bl2 = mF.l.options.keyPickItem.isDown();
        }
        if (callSite != null) {
            block50: {
                try {
                    if (!bl2) break block50;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)mC.x, (Object)new Object[0], (long)-771340130332320554L, (long)l);
                if (callSite2 != false) {
                    return false;
                }
            }
            bl2 = this.y.a();
        }
        boolean bl3 = bl2;
        boolean bl4 = this.z.a();
        boolean bl5 = bl3;
        if (callSite != null) {
            block51: {
                try {
                    if (bl5) break block51;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                boolean bl6 = bl4;
                if (!bl6) return true;
            }
            bl5 = mF.l.player.getMainHandItem().is(ItemTags.MINING_ENCHANTABLE);
        }
        boolean bl7 = bl5;
        boolean bl8 = mF.l.player.getMainHandItem().is(ItemTags.SWORDS);
        boolean bl9 = bl3;
        CallSite callSite3 = callSite;
        if (l > 0L) {
            if (callSite3 != null) {
                block52: {
                    try {
                        if (!bl9) break block52;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl = bl7;
                    if (callSite == null) return bl;
                    if (bl) return true;
                }
                bl9 = bl4;
            }
            callSite3 = callSite;
        }
        if (callSite3 == null) return bl9;
        try {
            if (!bl9) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        bl = bl8;
        if (callSite == null) return bl;
        if (bl) return true;
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean b(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = B ^ l;
        long l11 = l10 ^ 0x3A5C8092D3EDL;
        long l12 = l10 ^ 0x1FF3E2C3C4CBL;
        CallSite callSite = StringDecryptor.a("r", (long)-7095143230171127897L, (long)l);
        Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-7194811085629704773L, (long)l);
        if (callSite != null) {
            try {
                if (object == false) {
                    return false;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            object = this.A.a();
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 != null) {
                try {
                    if (object == false) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l12;
                object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-7015931452373375538L, (long)l);
            }
            callSite2 = callSite;
        }
        if (callSite2 == null) return (boolean)object;
        try {
            if (object == false) {
                return false;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray3 = new Object[2];
        objectArray3[1] = l11;
        objectArray3[0] = entity;
        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-7177226265199511759L, (long)l);
        return (boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean c(Object[] objectArray) {
        Entity entity = (Entity)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l = B ^ l;
        long l11 = l10 ^ 0xCA5FBC727BBL;
        long l12 = l10 ^ 0xA38917C8644L;
        CallSite callSite = StringDecryptor.a("r", (long)-2034613081983245844L, (long)l);
        boolean bl = entity instanceof ZombifiedPiglin;
        if (callSite != null) {
            if (bl) {
                ZombifiedPiglin zombifiedPiglin = (ZombifiedPiglin)entity;
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l11;
                objectArray2[0] = zombifiedPiglin;
                if (s6.b(objectArray2)) return false;
                return true;
            }
            bl = entity instanceof EnderMan;
        }
        CallSite callSite2 = callSite;
        if (l > 0L) {
            if (callSite2 != null) {
                if (bl) {
                    EnderMan enderMan = (EnderMan)entity;
                    boolean bl2 = s6.a(new Object[]{enderMan});
                    if (callSite == null) return bl2;
                    if (bl2) return false;
                    return true;
                }
                bl = entity instanceof IronGolem;
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 != null) {
                if (bl) {
                    IronGolem ironGolem = (IronGolem)entity;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = ironGolem;
                    objectArray3[0] = l12;
                    boolean bl3 = s6.c(objectArray3);
                    if (callSite == null) return bl3;
                    if (bl3) return false;
                    return true;
                }
                bl = entity instanceof Wolf;
            }
            callSite2 = callSite;
        }
        if (l > 0L) {
            if (callSite2 != null) {
                if (bl) {
                    Wolf wolf = (Wolf)entity;
                    boolean bl4 = s6.d(new Object[]{wolf});
                    if (callSite == null) return bl4;
                    if (bl4) return false;
                    return true;
                }
                bl = entity instanceof Llama;
            }
            callSite2 = callSite;
        }
        if (callSite2 == null) return bl;
        if (!bl) {
            return false;
        }
        Llama llama = (Llama)entity;
        boolean bl5 = llama.isAggressive();
        if (callSite == null) return bl5;
        if (bl5) return false;
        return true;
    }

    @EventHandler
    public void a(gh_ gh_2) {
        block3: {
            long l = B ^ 0x5877E7839A33L;
            long l10 = l ^ 0x1B6E536669E7L;
            String string = b8.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (this.a(objectArray)) break block3;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return;
        }
        if (this.A.a().booleanValue()) {
            return;
        }
        gh_2.b(new Object[]{true});
    }

    static {
        B = 101846269406630L;
        E = new HashMap(13);
        x = new mF();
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

