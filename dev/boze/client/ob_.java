/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.c__;
import dev.boze.client.dq_;
import dev.boze.client.dr_;
import dev.boze.client.fV;
import dev.boze.client.fZ;
import dev.boze.client.gU;
import dev.boze.client.gV;
import dev.boze.client.gW;
import dev.boze.client.gi_;
import dev.boze.client.gm_;
import dev.boze.client.gr_;
import dev.boze.client.pU;
import dev.boze.client.pV;
import dev.boze.client.pW;
import dev.boze.client.pX;
import dev.boze.client.pY;
import dev.boze.client.pZ;
import dev.boze.client.r1;
import dev.boze.client.rQ;
import dev.boze.client.rp_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.NarratorStatus;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.client.particle.Particle;
import net.minecraft.core.Holder;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.protocol.game.ClientboundRemoveEntitiesPacket;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.decoration.ItemFrame;
import net.minecraft.world.entity.item.ItemEntity;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ob_
extends Module {
    public static final ob_ x;
    private final pY y;
    private final pV z;
    private final pZ A;
    private final rp_ B;
    private final pU C;
    private final pX D;
    private final rQ E;
    public final pW F;
    private static final long G;
    private static final Map J;
    private static final long K;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean a(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-8718530090223075990L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-8753126110406201573L, (long)l);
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
                object = ob_.x.y.a.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = G ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-683522449001993651L, (long)l);
        ob_ ob_2 = x;
        if (callSite != false) {
            try {
                if (StringDecryptor.a("\u00fd", (Object)ob_2, (Object)new Object[0], (long)-697272826619043889L, (long)l) == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            ob_2 = x;
        }
        if (ob_2.z.a.a() == dr_.Off) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = G ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-3391836537574937978L, (long)l);
        ob_ ob_2 = x;
        if (callSite == false) {
            try {
                if (StringDecryptor.a("\u00fd", (Object)ob_2, (Object)new Object[0], (long)-3356607114358294281L, (long)l) == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            ob_2 = x;
        }
        if (ob_2.z.a.a() != dr_.All) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean d(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-6746740530744361328L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-6732975170116547822L, (long)l);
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
                object = ob_.x.z.c.a();
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    public static boolean e(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)5765961675885193839L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)5873791942279526430L, (long)l);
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
                object = ob_.x.z.e.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean f(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)4802211294703401167L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)4837930895842372286L, (long)l);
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
                object = ob_.x.z.h.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean g(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-792428379736692274L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-733572801105568692L, (long)l);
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
                object = ob_.x.z.n.a();
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    public static boolean h(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-7259588584562040533L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-7293602016624200870L, (long)l);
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
                object = ob_.x.z.o.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean i(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-3728832931239053781L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-3618731316724374438L, (long)l);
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
                object = ob_.x.z.p.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean j(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-8415634778860424866L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-8452550616439217361L, (long)l);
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
                object = ob_.x.z.k.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean k(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-1154349607898696908L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-1212729581124204874L, (long)l);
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
                object = ob_.x.z.l.a();
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    public static boolean v(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)8046684690054649280L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)7938922731292084145L, (long)l);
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
                object = ob_.x.z.i.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean w(Object[] objectArray) {
        Object object;
        block8: {
            int n = (Integer)objectArray[0];
            int n10 = (Integer)objectArray[1];
            int n11 = (Integer)objectArray[2];
            long l = ((long)n << 48 | (long)n10 << 32 >>> 16 | (long)n11 << 48 >>> 48) ^ G;
            CallSite callSite = StringDecryptor.a("r", (long)7735094120365275030L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)7749000491068572180L, (long)l);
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
                object = ob_.x.z.j.a();
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    public static boolean x(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)7281362443947089767L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)7245079787980344598L, (long)l);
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
                object = ob_.x.z.q.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean q(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            Holder holder = (Holder)objectArray[1];
            long l10 = (l = G ^ l) ^ 0x3D46BCFA78CL;
            CallSite callSite = StringDecryptor.a("r", (long)-1491299023902001277L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-1469089875754827263L, (long)l);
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
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = holder;
                object = StringDecryptor.a("\u00fd", (Object)ob_.x.z, (Object)objectArray2, (long)-1619885741935225055L, (long)l);
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    public static boolean y(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)7371170893407500933L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)7393434104528457479L, (long)l);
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
                object = ob_.x.z.d.a();
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    public static boolean z(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)8934250552449017650L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)8875957631850795696L, (long)l);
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
                object = ob_.x.z.v.a();
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    public static boolean A(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)3536102246476172153L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)3500963206532438280L, (long)l);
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
                object = ob_.x.A.a.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean B(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-1980773925122040087L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-1943925963045286760L, (long)l);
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
                object = ob_.x.A.b.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean C(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)6197114094282181326L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)6256057977324470092L, (long)l);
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
                object = ob_.x.A.c.a();
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    public static boolean D(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)7764974638819905961L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)7657687775969231832L, (long)l);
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
                object = ob_.x.A.d.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean E(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-3555411584120671037L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-3517437483546188110L, (long)l);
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
                object = ob_.x.A.j.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean F(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)3209077339485499462L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)3195734036767311300L, (long)l);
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
                object = ob_.x.A.k.a();
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    public static boolean G(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)2584210635058773778L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)2525846608916712080L, (long)l);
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
                object = ob_.x.A.l.a();
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    public static boolean H(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-4361480694009421898L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-4347801507690321356L, (long)l);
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
                object = ob_.x.A.m.a();
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    public static boolean I(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)767460869720338637L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)802125234387362492L, (long)l);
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
                object = ob_.x.C.d.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean J(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)2434705664878771463L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)2384838649554864261L, (long)l);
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
                object = ob_.x.C.o.a();
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean K(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-578502163058422381L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-684663245475946526L, (long)l);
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
                object = ob_.x.C.g.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean t(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            EquipmentSlot equipmentSlot = (EquipmentSlot)objectArray[1];
            long l10 = (l = G ^ l) ^ 0x7C551245E131L;
            CallSite callSite = StringDecryptor.a("r", (long)-7410716546272664756L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-7448688052903956163L, (long)l);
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
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = equipmentSlot;
                objectArray2[0] = l10;
                object = StringDecryptor.a("\u00fd", (Object)ob_.x.C, (Object)objectArray2, (long)-7481185183132679691L, (long)l);
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean L(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-8620582487824444269L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-8607258374957391599L, (long)l);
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
                object = ob_.x.C.n.a();
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    public static boolean M(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-7462765209490628091L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-7356128983146909580L, (long)l);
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
                object = ob_.x.F.a.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean N(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-7046002320562765063L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-6996628159312775301L, (long)l);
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
                object = ob_.x.F.b.a();
            }
            if (callSite == false) return (boolean)object;
            if (object != false) {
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
    public static boolean O(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)-3348259132567802909L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-3454347561653044846L, (long)l);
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
                object = ob_.x.F.g.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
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
    public static boolean P(Object[] objectArray) {
        Object object;
        block8: {
            long l = (Long)objectArray[0];
            l = G ^ l;
            CallSite callSite = StringDecryptor.a("r", (long)5064477056023936035L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)5174506445883076178L, (long)l);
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
                object = ob_.x.F.f.a();
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean u(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object var1_1 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        block15: {
            block14: {
                var1_1 = (ParticleOptions)var0[0];
                var2_2 = (Long)var0[1];
                var2_2 = ob_.G ^ var2_2;
                var4_3 = StringDecryptor.a("r", (long)6809094080346686128L, (long)var2_2);
                v0 /* !! */  = StringDecryptor.a("\u00fd", (Object)ob_.x, (Object)new Object[0], (long)6822860009922787122L, (long)var2_2);
                if (var4_3 == false) return (boolean)v0 /* !! */ ;
                try {
                    if (v0 /* !! */  == false) break block14;
                }
                catch (MatchException v1) {
                    throw v1;
                }
                catch (MatchException v2) {
                    throw v2;
                }
                if (ob_.x.D.e.a().booleanValue()) break block15;
            }
            while (true) {
                v0 /* !! */  = (CallSite)false;
                return (boolean)v0 /* !! */ ;
            }
        }
        var5_4 = var1_1.getType();
        try {
            if (!ob_.x.E.a(new Object[0]).contains(var5_4)) { /* pseudo: continue */ }
            return true;
        }
        catch (MatchException v3) {
            throw v3;
        }
        catch (MatchException v4) {
            throw v4;
        }
        catch (MatchException v5) {
            throw v5;
        }
    }

    private ob_() {
        long l = G ^ 0x153D126F83BL;
        long l10 = l ^ 0x7B475355F694L;
        super("NoRender", "Removes specified things from rendering", ModuleCategory.Render, l10);
        this.y = new pY();
        this.z = new pV();
        this.A = new pZ();
        this.B = new rp_("BlockEntities", "Don't render these block entities");
        this.C = new pU();
        this.D = new pX();
        this.E = new rQ("Particles", "Don't render these particles");
        this.F = new pW();
        this.A.m.f(new Object[]{bl -> {
            block6: {
                ob_ ob_2;
                long l;
                block5: {
                    long l10 = G ^ 0x34B60324D373L;
                    l = l10 ^ 0x39290976AC34L;
                    int n = dq_.b();
                    try {
                        ob_2 = this;
                        if (n == 0) break block5;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw ob_.a((Exception)matchException);
                        }
                        catch (MatchException matchException2) {
                            throw ob_.a((Exception)matchException2);
                        }
                    }
                    {
                        if (!ob_2.m(new Object[0])) break block6;
                    }
                    ob_2 = this;
                }
                Object[] objectArray = new Object[1];
                objectArray[0] = l;
                ob_2.a(objectArray);
            }
        }});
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
    @Override
    public void l() {
        block6: {
            ob_ ob_2;
            long l;
            block5: {
                long l10 = G ^ 0x7952F5B8CEE3L;
                l = l10 ^ 0x74CDFFEAB1A4L;
                int n = dq_.b();
                try {
                    ob_2 = this;
                    if (n == 0) break block5;
                }
                catch (MatchException matchException) {
                    try {
                        throw ob_.a((Exception)matchException);
                    }
                    catch (MatchException matchException2) {
                        throw ob_.a((Exception)matchException2);
                    }
                }
                {
                    if (!ob_2.A.m.a().booleanValue()) break block6;
                }
                ob_2 = this;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            ob_2.a(objectArray);
        }
    }

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean Q(Object[] objectArray) {
        Object object;
        block27: {
            block28: {
                CallSite callSite;
                block29: {
                    CallSite callSite2;
                    block30: {
                        long l = (Long)objectArray[0];
                        Entity entity = (Entity)objectArray[1];
                        long l10 = l = G ^ l;
                        long l11 = l10 ^ 0x6BFD2888522EL;
                        long l12 = l10 ^ 0x1B28A3B6A479L;
                        callSite2 = StringDecryptor.a("r", (long)-718394059484984212L, (long)l);
                        object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-612232992133358051L, (long)l);
                        if (callSite2 == false) {
                            try {
                                if (object == false) break block27;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray2 = new Object[2];
                            objectArray2[1] = l12;
                            objectArray2[0] = entity;
                            object = StringDecryptor.a("\u00fd", (Object)ob_.x.y, (Object)objectArray2, (long)-863805953402057544L, (long)l);
                        }
                        if (callSite2 != false) return (boolean)object;
                        try {
                            if (object != false) break block28;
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
                        CallSite callSite3 = StringDecryptor.a("\u00fd", (Object)ob_.x.C, (Object)objectArray3, (long)-716430700465798109L, (long)l);
                        if (callSite3 != false) break block28;
                        object = entity instanceof ItemFrame;
                        callSite = callSite2;
                        if (l <= 0L) break block29;
                        if (callSite != false) break block30;
                        if (object == false) break block27;
                        object = ob_.x.A.i.a();
                    }
                    callSite = callSite2;
                }
                if (callSite != false) return (boolean)object;
                if (object == false) break block27;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean R(Object[] objectArray) {
        Object object;
        block8: {
            Entity entity = (Entity)objectArray[0];
            long l = (Long)objectArray[1];
            long l10 = (l = G ^ l) ^ 0x97D3F9C4CCAL;
            CallSite callSite = StringDecryptor.a("r", (long)533379103808453901L, (long)l);
            object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)495915232747990908L, (long)l);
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
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = entity;
                object = StringDecryptor.a("\u00fd", (Object)ob_.x.C, (Object)objectArray2, (long)411284819539140069L, (long)l);
            }
            if (callSite != false) return (boolean)object;
            if (object != false) {
                object = true;
                return (boolean)object;
            }
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean S(Object[] objectArray) {
        Object object;
        block17: {
            block18: {
                Particle particle = (Particle)objectArray[0];
                long l = (Long)objectArray[1];
                long l10 = l = G ^ l;
                long l11 = l10 ^ 0x276490145B76L;
                long l12 = l10 ^ 0x532544A7A9EFL;
                CallSite callSite = StringDecryptor.a("r", (long)-2016804305897808279L, (long)l);
                object = StringDecryptor.a("\u00fd", (Object)x, (Object)new Object[0], (long)-1907848294671594472L, (long)l);
                if (callSite == false) {
                    try {
                        if (object == false) break block17;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    Object[] objectArray2 = new Object[2];
                    objectArray2[1] = l12;
                    objectArray2[0] = particle;
                    object = StringDecryptor.a("\u00fd", (Object)ob_.x.y, (Object)objectArray2, (long)-1838211035855170907L, (long)l);
                }
                if (callSite != false) return (boolean)object;
                try {
                    if (object != false) break block18;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = particle;
                objectArray3[0] = l11;
                CallSite callSite2 = StringDecryptor.a("\u00fd", (Object)ob_.x.D, (Object)objectArray3, (long)-1825179969510261547L, (long)l);
                if (callSite2 == false) break block17;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_8 = null;
        Object var11_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_5 = null;
        Object var7_6 = null;
        Object var8_7 = null;
        Object var9_4 = null;
        block40: {
            var2_2 = ob_.G ^ 69822447269380L;
            var4_3 = var2_2 ^ 121075638515071L;
            var9_4 = var1_1.c;
            var6_5 = dq_.c();
            try {
                if (!(var9_4 instanceof ClientboundAddEntityPacket)) { /* pseudo: break block39 */ }
            }
            catch (MatchException v0) {
                throw ob_.a((Exception)v0);
            }
            var7_6 = (ClientboundAddEntityPacket)var9_4;
            try {
                v1 = var7_6;
            }
            catch (MatchException v2) {
                try {
                    throw ob_.a((Exception)v2);
                }
                catch (MatchException v3) {
                    try {
                        throw ob_.a((Exception)v3);
                    }
                    catch (MatchException v4) {
                        try {
                            throw ob_.a((Exception)v4);
                        }
                        catch (MatchException v5) {
                            try {
                                throw ob_.a((Exception)v5);
                            }
                            catch (MatchException v6) {
                                try {
                                    throw ob_.a((Exception)v6);
                                }
                                catch (MatchException v7) {
                                    throw ob_.a((Exception)v7);
                                }
                            }
                        }
                    }
                }
            }
            {
                if (StringDecryptor.a("\u00fd", (Object)v1, (long)9088960929786108165L, (long)var2_2) != EntityTypes.WARDEN) { /* pseudo: break block39 */ }
                v8 = this.C.a.a();
            }
            if (!v8) { /* pseudo: GOTO lbl_1000 */ }
            v9 = this.C.b.a();
            if (v9) {
                var1_1.a(new Object[0]);
            } else lbl_1000:
            // 4 sources

            {
                var9_4 = var1_1.c;
                try {
                    v10 = var9_4 instanceof ClientboundRemoveEntitiesPacket;
                }
                catch (MatchException v11) {
                    throw ob_.a((Exception)v11);
                }
                if (v10) {
                    var8_7 = (ClientboundRemoveEntitiesPacket)var9_4;
                    try {
                        v12 = this.C.q.a(new Object[0]);
                    }
                    catch (MatchException v13) {
                        try {
                            throw ob_.a((Exception)v13);
                        }
                        catch (MatchException v14) {
                            throw ob_.a((Exception)v14);
                        }
                    }
                    {
                        if (v12 <= 0) break block40;
                    }
                    v15 = new Object[1];
                    v15[0] = var4_3;
                    v16 = r1.a(v15);
                    if (v16) {
                        for (Integer var10_8 : var8_7.getEntityIds()) {
                            var11_9 = ob_.l.level.getEntity(var10_8);
                            try {
                                if (var11_9 == null) continue;
                            }
                            catch (MatchException v17) {
                                throw ob_.a((Exception)v17);
                            }
                            try {
                                try {
                                    if (!(var11_9 instanceof ItemEntity)) continue;
                                }
                                catch (MatchException v18) {
                                    throw ob_.a((Exception)v18);
                                }
                                var1_1.a(new Object[0]);
                                this.C.z.put(var8_7, System.currentTimeMillis());
                            }
                            catch (MatchException v19) {
                                throw ob_.a((Exception)v19);
                            }
                        }
                    }
                }
            }
        }
        try {
            if (Module.t() == false) return;
            dq_.b((int)(++var6_5));
            return;
        }
        catch (MatchException v20) {
            throw ob_.a((Exception)v20);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        block5: {
            long l = G ^ 0x2D320C45D98CL;
            int n = dq_.b();
            try {
                if (n == 0) return;
            }
            catch (MatchException matchException) {
                try {
                    throw ob_.a((Exception)matchException);
                }
                catch (MatchException matchException2) {
                    throw ob_.a((Exception)matchException2);
                }
            }
            if (rotationEvent.a(new Object[0]) != RotationMode.NCP) break block5;
            return;
        }
        this.C.z.entrySet().removeIf(entry -> {
            long l;
            block4: {
                block5: {
                    long l10 = G ^ 0x28D9D1CA5236L;
                    int n = dq_.c();
                    try {
                        long l11 = System.currentTimeMillis() - (Long)entry.getValue() - (long)(this.C.q.a(new Object[0]) * (int)K);
                        l = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                        if (n != 0) break block4;
                        if (l <= 0) break block5;
                    }
                    catch (Exception exception) {
                        throw ob_.a((Exception)exception);
                    }
                    try {
                        ((ClientboundRemoveEntitiesPacket)entry.getKey()).handle(ob_.l.player.connection);
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    return true;
                }
                l = 0;
            }
            return (boolean)l;
        });
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gm_ gm_2) {
        block12: {
            long l;
            block13: {
                ob_ ob_2;
                long l10 = G ^ 0x2570EF4A8157L;
                l = l10 ^ 0x591A96666F7DL;
                int n = dq_.b();
                try {
                    if (n == 0) break block12;
                }
                catch (MatchException matchException) {
                    try {
                        throw ob_.a((Exception)matchException);
                    }
                    catch (MatchException matchException2) {
                        try {
                            throw ob_.a((Exception)matchException2);
                        }
                        catch (MatchException matchException3) {
                            try {
                                throw ob_.a((Exception)matchException3);
                            }
                            catch (MatchException matchException4) {
                                throw ob_.a((Exception)matchException4);
                            }
                        }
                    }
                }
                {
                    if (gm_2.d != c__.Liquid) break block13;
                    ob_2 = this;
                }
                if (ob_2.A.m.a().booleanValue()) {
                    gm_2.a(new Object[0]);
                    return;
                }
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = gm_2;
            this.z.a(objectArray);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gi_ var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        Object var5_4 = null;
        Object var7_5 = null;
        Object var9_6 = null;
        block27: {
            block28: {
                block25: {
                    block26: {
                        block23: {
                            block24: {
                                block22: {
                                    var2_2 = ob_.G ^ 135837048364484L;
                                    var4_3 = dq_.b();
                                    try {
                                        v0 = this.A.e.a();
                                        if (var4_3 == 0) break block22;
                                    }
                                    catch (MatchException v1) {
                                        try {
                                            throw ob_.a((Exception)v1);
                                        }
                                        catch (MatchException v2) {
                                            throw ob_.a((Exception)v2);
                                        }
                                    }
                                    {
                                        if (v0) break block23;
                                    }
                                    v0 = this.A.f.a();
                                }
                                try {
                                    if (var4_3 == 0) break block24;
                                }
                                catch (MatchException v3) {
                                    try {
                                        throw ob_.a((Exception)v3);
                                    }
                                    catch (MatchException v4) {
                                        throw ob_.a((Exception)v4);
                                    }
                                }
                                {
                                    if (v0 == false) return;
                                }
                                v0 = this.B.a(new Object[0]).contains(var1_1.d.blockEntityType);
                            }
                            if (v0 == false) return;
                        }
                        var5_4 = ob_.l.player.distanceToSqr((double)var1_1.d.blockPos.getX() + 0.5, (double)var1_1.d.blockPos.getY() + 0.5, (double)var1_1.d.blockPos.getZ() + 0.5);
                        var7_5 = this.A.g.a(new Object[0]) * this.A.g.a(new Object[0]);
                        try {
                            v5 = var5_4 == var7_5 ? 0 : (var5_4 < var7_5 ? -1 : 1);
                            if (var4_3 == 0) break block25;
                            if (v5 > 0) break block26;
                        }
                        catch (MatchException v6) {
                            throw ob_.a((Exception)v6);
                        }
                        v5 = (double)true;
                        break block25;
                    }
                    v5 = (double)false;
                }
                var9_6 = v5;
                try {
                    v7 = this.A.h.a();
                    if (var4_3 == 0) break block27;
                }
                catch (MatchException v8) {
                    try {
                        throw ob_.a((Exception)v8);
                    }
                    catch (MatchException v9) {
                        try {
                            throw ob_.a((Exception)v9);
                        }
                        catch (MatchException v10) {
                            throw ob_.a((Exception)v10);
                        }
                    }
                }
                {
                    if (!v7) break block28;
                    if (var9_6 != false) return;
                    // pseudo: GOTO lbl81
                }
            }
            v7 = var9_6;
        }
        try {
            if (v7 == false) return;
lbl81:
            // 2 sources

            var1_1.a(new Object[0]);
            return;
        }
        catch (MatchException v11) {
            throw ob_.a((Exception)v11);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gW gW2) {
        boolean bl;
        block15: {
            block16: {
                int n;
                block14: {
                    long l = G ^ 0x702221F23474L;
                    n = dq_.b();
                    try {
                        bl = this.z.f.a();
                        if (n == 0) break block14;
                        if (!bl) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw ob_.a((Exception)matchException);
                    }
                    bl = this.z.g.a();
                }
                try {
                    if (n == 0) break block15;
                }
                catch (MatchException matchException) {
                    try {
                        throw ob_.a((Exception)matchException);
                    }
                    catch (MatchException matchException2) {
                        throw ob_.a((Exception)matchException2);
                    }
                }
                {
                    if (!bl) break block16;
                }
                gW2.c = Component.nullToEmpty("");
                return;
            }
            bl = pV.b.isEmpty();
        }
        if (bl) {
            return;
        }
        LerpingBossEvent lerpingBossEvent = gW2.b;
        Integer n = (Integer)pV.b.get(lerpingBossEvent);
        try {
            pV.b.remove(lerpingBossEvent);
            if (n == null) return;
        }
        catch (MatchException matchException) {
            try {
                throw ob_.a((Exception)matchException);
            }
            catch (MatchException matchException3) {
                throw ob_.a((Exception)matchException3);
            }
        }
        {
            if (this.z.g.a() != false) return;
        }
        gW2.c = gW2.c.plainCopy().append(" (" + n + ")");
    }

    @EventHandler
    private void a(gV gV2) {
        long l = G ^ 0x63CD2F0AB0CBL;
        try {
            if (this.z.g.a().booleanValue()) {
                gV2.b = 0;
            }
        }
        catch (MatchException matchException) {
            throw ob_.a((Exception)matchException);
        }
    }

    @EventHandler
    private void a(gU gU2) {
        HashMap hashMap;
        long l = G ^ 0x47001A4450D2L;
        try {
            if (!this.z.f.a().booleanValue()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw ob_.a((Exception)matchException);
        }
        HashMap hashMap2 = hashMap = new HashMap();
        gU2.b.forEachRemaining(lerpingBossEvent2 -> {
            String string;
            HashMap hashMap2;
            block7: {
                String string2;
                block8: {
                    long l = G ^ 0x53905514E39DL;
                    string2 = lerpingBossEvent2.getName().getString();
                    int n10 = dq_.c();
                    try {
                        hashMap2 = hashMap2;
                        string = string2;
                        if (n10 != 0) break block7;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw ob_.a((Exception)matchException);
                        }
                        catch (MatchException matchException2) {
                            try {
                                throw ob_.a((Exception)matchException2);
                            }
                            catch (MatchException matchException3) {
                                throw ob_.a((Exception)matchException3);
                            }
                        }
                    }
                    {
                        if (!hashMap2.containsKey(string)) break block8;
                    }
                    pV.b.compute((LerpingBossEvent)hashMap2.get(string2), (lerpingBossEvent, n) -> {
                        int n10;
                        Integer n11;
                        block5: {
                            block6: {
                                long l = G ^ 0x70D98DBB565L;
                                int n12 = dq_.c();
                                try {
                                    n11 = n;
                                    if (n12 != 0) break block5;
                                }
                                catch (MatchException matchException) {
                                    try {
                                        throw ob_.a((Exception)matchException);
                                    }
                                    catch (MatchException matchException2) {
                                        throw ob_.a((Exception)matchException2);
                                    }
                                }
                                {
                                    if (n11 != null) break block6;
                                }
                                n10 = 2;
                                return n10;
                            }
                            n11 = n;
                        }
                        n10 = n11 + 1;
                        return n10;
                    });
                    return;
                }
                hashMap2 = hashMap2;
                string = string2;
            }
            hashMap2.put(string, lerpingBossEvent2);
        });
        gU2.b = hashMap.values().iterator();
    }

    @EventHandler
    public void a(fZ fZ2) {
        long l = G ^ 0x1174E2D88D0FL;
        long l10 = l ^ 0x6E5DC410508DL;
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = fZ2;
        this.F.a(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gr_ gr_2) {
        block11: {
            OptionInstance<NarratorStatus> optionInstance;
            Object object;
            block10: {
                long l = G ^ 0x3971BEB266EBL;
                int n = dq_.b();
                try {
                    object = this.F.h.a();
                    if (n == 0) break block10;
                }
                catch (MatchException matchException) {
                    try {
                        throw ob_.a((Exception)matchException);
                    }
                    catch (MatchException matchException2) {
                        try {
                            throw ob_.a((Exception)matchException2);
                        }
                        catch (MatchException matchException3) {
                            throw ob_.a((Exception)matchException3);
                        }
                    }
                }
                {
                    if (!object.booleanValue()) break block11;
                    object = ob_.l.options.narrator().get();
                }
            }
            try {
                if (object == NarratorStatus.OFF) break block11;
                optionInstance = ob_.l.options.narrator();
            }
            catch (MatchException matchException) {
                throw ob_.a((Exception)matchException);
            }
            optionInstance.set(NarratorStatus.OFF);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        G = 15203392081763L;
        J = new HashMap(13);
        long l = G ^ 0x6FD3153D54A9L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -3798694679597973594L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                K = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new ob_();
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

