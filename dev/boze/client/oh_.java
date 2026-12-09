/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.aA;
import dev.boze.client.a__;
import dev.boze.client.az_;
import dev.boze.client.dP;
import dev.boze.client.d__;
import dev.boze.client.gH;
import dev.boze.client.j3;
import dev.boze.client.lK;
import dev.boze.client.lL;
import dev.boze.client.lN;
import dev.boze.client.lc_;
import dev.boze.client.lg_;
import dev.boze.client.mixin.ClientPlayerEntityAccessor;
import dev.boze.client.oA;
import dev.boze.client.or_;
import dev.boze.client.os_;
import dev.boze.client.ou_;
import dev.boze.client.oz_;
import dev.boze.client.t6;
import dev.boze.client.tB;
import dev.boze.client.v__;
import dev.boze.client.z_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oh_
implements MinecraftAccess,
j3,
os_ {
    public final ModeOption a;
    private final BooleanOption b;
    public final BooleanOption c;
    private final ModeOption d;
    private final FloatOption e;
    public final BooleanOption f;
    public final BooleanOption g;
    public final ModeOption h;
    public final ModeOption i;
    public final ModeOption j;
    public final BooleanOption k;
    public final IntOption m;
    public final BooleanOption n;
    public final IntOption o;
    private final Option[] p;
    private final lK q;
    private int r;
    private float s;
    private float t;
    private final Timer u;
    private boolean v;
    private static final Random w;
    public final or_ x;
    public final ou_ y;
    private static final long z;
    private static final Map C;

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void a(Object[] objectArray) {
        String string;
        block5: {
            long l = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = z ^ l;
            if (!lK.z) return;
            if (oh_.l.player != null) break block5;
            return;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/oh_.a>" + oh_.l.player.tickCount + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh_.a>" + string);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean g(Object[] objectArray) {
        Object object;
        block9: {
            block8: {
                long l = (Long)objectArray[0];
                long l10 = (l = z ^ l) ^ 0x56D89B49848AL;
                CallSite callSite = StringDecryptor.a("r", (long)7254390687145927418L, (long)l);
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                object = StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)7254193928194650541L, (long)l);
                if (callSite == false) return (boolean)object;
                try {
                    if (object != false) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (this.a.a() != d__.Ghost) break block9;
            }
            object = true;
            return (boolean)object;
        }
        object = false;
        return (boolean)object;
    }

    public boolean h() {
        boolean bl;
        block2: {
            block3: {
                long l = z ^ 0x3B4DC45DF8AAL;
                long l10 = l ^ 0x374540799A21L;
                int n = oz_.b();
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    bl = this.g(objectArray);
                    if (n != 0) break block2;
                    if (bl) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl = true;
                break block2;
            }
            bl = false;
        }
        return bl;
    }

    // removed duplicate method

    public oh_(long l, lK lK2) {
        long l10 = l = z ^ l;
        long l11 = l10 ^ 0x2412098DDA4EL;
        long l12 = l10 ^ 0x12E33F7171FDL;
        long l13 = l10 ^ 0x5F9B4A5BF001L;
        long l14 = l10 ^ 0x3B827935B6BDL;
        long l15 = l10 ^ 0xFF5420B8158L;
        this.a = new ModeOption("AntiCheat", d__.Grim, "The anti-cheat mode to use\n - Grim: For 2b2t, grim cc, etc.\n - NCP: For cc, 6b6t, etc.\n - Ghost: Undetectable vanilla-pipeline mode", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = z ^ 0x2CF2FE205CEBL;
                    long l10 = l ^ 0x24EA49460107L;
                    int n = oz_.c();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        bl = lc_.x.b(objectArray);
                        if (n == 0) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.b = new BooleanOption("MultiTask", false, "Whether or not to multi-task", l15, this::h, this.a);
        this.c = new BooleanOption("Rotate", true, "Rotate\nOn NCP, toggles place and break\nOn Grim, toggles place (break is always on)\n", l15, this::h, this.a);
        this.d = new ModeOption(l13, "YawStep", aA.Off, "Mode for slowing down rotations", () -> {
            oh_ oh_2;
            block7: {
                long l = z ^ 0xB137919D7E3L;
                int n = oz_.b();
                try {
                    oh_2 = this;
                    if (n != 0) break block7;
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
                    if (!oh_2.h()) return false;
                }
                oh_2 = this;
            }
            try {
                if (oh_2.a(new Object[0]) != RotationMode.NCP) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.a);
        this.e = new FloatOption("YawAngle", 0.3f, 0.1f, 1.0f, 0.05f, "Maximum angle fraction to rotate by per tick", () -> {
            Enum enum_;
            block13: {
                oh_ oh_2;
                int n;
                block12: {
                    long l = z ^ 0x5576BA9AF33CL;
                    n = oz_.c();
                    try {
                        oh_2 = this;
                        if (n == 0) break block12;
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
                        if (!oh_2.h()) return false;
                    }
                    oh_2 = this;
                }
                try {
                    enum_ = oh_2.a(new Object[0]);
                    if (n == 0) break block13;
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
                    if (enum_ != RotationMode.NCP) return false;
                }
                enum_ = this.d.a();
            }
            try {
                if (enum_ == aA.Off) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, l12, this.a);
        this.f = new BooleanOption("StrictDirection", true, "Ensure placements pass Strict Direction check\nMost servers check for this\n", l15, this::h, this.a);
        this.g = new BooleanOption("AssumeMaxArmor", true, "Assume armor has max enchants\n2b2t hides this\n", l15, () -> {
            oh_ oh_2;
            block7: {
                long l = z ^ 0xDA9F148CAD5L;
                int n = oz_.c();
                try {
                    oh_2 = this;
                    if (n == 0) break block7;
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
                    if (!oh_2.h()) return false;
                }
                oh_2 = this;
            }
            try {
                if (oh_2.a(new Object[0]) != RotationMode.Grim) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.a);
        this.h = new ModeOption(l13, "Check", v__.Strict, "How AutoCrystal interacts with the spigot interaction limit\n - Strict: Normal behavior, respects limit fully\n - Count: Adds to limit counter but doesn't skip if limit reached\n - Check: Checks limit but doesn't add to counter\n - Off: Ignores limit completely\n", () -> {
            long l = z ^ 0x24C3D6E7B9F6L;
            try {
                if (!this.h()) return false;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    throw new RuntimeException(matchException2);
                }
            }
            if (lg_.x.y.a() == z_.Off) return false;
            return true;
        }, this.a);
        this.i = new ModeOption("React", az_.Packet, "When to react to changes in the world\n - Tick: React to everything during game ticks, most consistent\n - Spawn: Same as tick, but reacts to entity spawns right away\n - Packet: Reacts to everything instantly, as soon as it's received from the server\nSpawn/Packet may crash sound engine at very high CPS\nIf this happens to you, enable NoRender -> Misc -> ExplodeSounds\n");
        this.j = new ModeOption("Swap", dP.Alt, "Auto Swap mode\n - Off: Don't auto swap\nHot-bar only modes:\n - Normal: Vanilla swap\n - Silent: Instantaneously swap to crystal/sword and back\nWhole inventory modes (you don't need to keep the tool in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n");
        this.k = new BooleanOption("AntiWeakness", false, l14, "Auto swap to a sword (or best weapon) to break crystals when weak or holding a spear", (Option)this.j);
        this.m = new IntOption("Penalty", 10, 0, 20, 1, "Tick penalty for swapping\n10 on most NCP servers", () -> {
            dP dP2;
            Enum enum_;
            block19: {
                int n;
                block18: {
                    oh_ oh_2;
                    block17: {
                        long l = z ^ 0x65ED32D692E0L;
                        n = oz_.b();
                        try {
                            oh_2 = this;
                            if (n != 0) break block17;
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
                            if (!oh_2.h()) return false;
                        }
                        oh_2 = this;
                    }
                    try {
                        enum_ = oh_2.a(new Object[0]);
                        if (n != 0) break block18;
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
                        if (enum_ != RotationMode.NCP) return false;
                    }
                    enum_ = this.j.a();
                }
                try {
                    dP2 = dP.Normal;
                    if (n != 0) break block19;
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
                    if (enum_ == dP2) return true;
                }
                enum_ = this.j.a();
                dP2 = dP.Silent;
            }
            try {
                if (enum_ != dP2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.j, l11);
        this.n = new BooleanOption("GrimBypass", true, "Bypass 2b2t/Grim's swap patch", l15, () -> {
            dP dP2;
            Enum enum_;
            block19: {
                int n;
                block18: {
                    oh_ oh_2;
                    block17: {
                        long l = z ^ 0x719C5F3A32C0L;
                        n = oz_.c();
                        try {
                            oh_2 = this;
                            if (n == 0) break block17;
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
                            if (!oh_2.h()) return false;
                        }
                        oh_2 = this;
                    }
                    try {
                        enum_ = oh_2.a(new Object[0]);
                        if (n == 0) break block18;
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
                        if (enum_ != RotationMode.Grim) return false;
                    }
                    enum_ = this.j.a();
                }
                try {
                    dP2 = dP.Normal;
                    if (n == 0) break block19;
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
                    if (enum_ == dP2) return true;
                }
                enum_ = this.j.a();
                dP2 = dP.Silent;
            }
            try {
                if (enum_ != dP2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.j);
        this.o = new IntOption("Delay", 0, 0, 20, 1, "Ticks to hold the swapped item before swapping back\nKeeps the crystal in hand even if there's nothing to do\n", () -> {
            boolean bl;
            long l = z ^ 0xFFCDE8F9D22L;
            try {
                bl = this.j.a() == dP.Alt;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.j, l11);
        this.s = Float.NaN;
        this.t = Float.NaN;
        this.u = new Timer();
        this.v = false;
        this.x = new or_();
        this.q = lK2;
        this.y = new ou_(lK2, this);
        this.p = new Option[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n, this.o};
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void b(Object[] objectArray) {
        int n;
        Object[] objectArray2;
        String string;
        block7: {
            block6: {
                string = (String)objectArray[0];
                objectArray2 = (Object[])objectArray[1];
                long l = (Long)objectArray[2];
                l = z ^ l;
                CallSite callSite = StringDecryptor.a("r", (long)6007162650639209739L, (long)l);
                LocalPlayer localPlayer = oh_.l.player;
                if (callSite != false) {
                    try {
                        if (localPlayer == null) break block6;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    localPlayer = oh_.l.player;
                }
                n = localPlayer.tickCount;
                break block7;
            }
            n = -1;
        }
        System.out.println("<UNRESOLVED_ZKM_STRING:dev/boze/client/oh_.b>" + n + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh_.b>" + String.format(string, objectArray2));
    }

    public void c(Object[] objectArray) {
        this.u.a(new Object[0]);
        this.v = true;
    }

    public void d(Object[] objectArray) {
        this.v = false;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean i(Object[] objectArray) {
        long l;
        block24: {
            oh_ oh_2;
            CallSite callSite;
            long l10;
            long l11;
            long l12;
            block26: {
                int n;
                block25: {
                    l12 = (Long)objectArray[0];
                    long l13 = l12 = z ^ l12;
                    l11 = l13 ^ 0x3C090E402462L;
                    l10 = l13 ^ 0x2788C68E5948L;
                    l = l13 ^ 0x4FD4AB8C265L;
                    callSite = StringDecryptor.a("r", (long)-7912601816151885447L, (long)l12);
                    n = this.v;
                    if (callSite != false) break block25;
                    try {
                        if (n == 0) {
                            return false;
                        }
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    oh_2 = this;
                    if (l12 <= 0L) break block26;
                    n = oh_2.o.a(new Object[0]);
                }
                if (l12 < 0L) return n != 0;
                if (n == 0) {
                    return 0 != 0;
                }
                oh_2 = this;
            }
            if (oh_2.j.a() != dP.Alt) {
                return false;
            }
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l10;
            boolean bl = tB.c(objectArray2);
            if (callSite != false) return bl;
            try {
                if (!bl) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (l12 < 0L) break block24;
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l11;
            if (tB.a(objectArray3) == this.q) break block24;
            return false;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = (double)((float)this.o.a(new Object[0]).intValue() * 50.0f * this.q.ah.b);
        objectArray4[0] = l;
        if (this.u.a(objectArray4)) return false;
        return true;
    }

    @Override
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean h(Object[] objectArray) {
        RotationEvent rotationEvent = (RotationEvent)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = z ^ l) ^ 0x428C314F7B05L;
        CallSite callSite = StringDecryptor.a("r", (long)-251150241419978806L, (long)l);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = false;
        objectArray2[1] = l10;
        objectArray2[0] = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-87170071969913237L, (long)l);
        boolean bl = rotationEvent.b(objectArray2);
        if (callSite != false) return bl;
        if (!bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean j(Object[] objectArray) {
        long l;
        block13: {
            Object object;
            long l10;
            long l11;
            long l12;
            block12: {
                l12 = (Long)objectArray[0];
                RotationEvent rotationEvent = (RotationEvent)objectArray[1];
                long l13 = l12 = z ^ l12;
                long l14 = l13 ^ 0x3877E162C088L;
                long l15 = l13 ^ 0x42D25B25EDC8L;
                l11 = l13 ^ 0x6B5F8D09B811L;
                l = l13 ^ 0x4AEAEDE5DC1CL;
                long l16 = l13 ^ 0x698431CF78D4L;
                l10 = l13 ^ 0x4259BEB05201L;
                CallSite callSite = StringDecryptor.a("r", (long)7663336714392972303L, (long)l12);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l14;
                objectArray2[0] = (boolean)this.b.a();
                object = StringDecryptor.a("r", (Object)objectArray2, (long)7721941516969375405L, (long)l12);
                if (callSite == false) return (boolean)object;
                try {
                    if (object != false) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[1];
                objectArray3[0] = l16;
                Object[] objectArray4 = new Object[3];
                objectArray4[2] = (boolean)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)7736288712362003872L, (long)l12);
                objectArray4[1] = l15;
                objectArray4[0] = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)7496047062356242598L, (long)l12);
                boolean bl = rotationEvent.b(objectArray4);
                if (!bl) break block13;
            }
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = "Skipping due to other module rotating with higher priority";
            objectArray5[0] = l10;
            StringDecryptor.a("r", (Object)objectArray5, (long)7741180842103957707L, (long)l12);
            Object[] objectArray6 = new Object[1];
            objectArray6[0] = l11;
            StringDecryptor.a("r", (Object)objectArray6, (long)7541744411092806169L, (long)l12);
            object = true;
            return (boolean)object;
        }
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l;
        if (tB.a(objectArray7) != lL.x) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean k(Object[] objectArray) {
        long l;
        long l10;
        long l11;
        block13: {
            long l12;
            long l13;
            gH gH2;
            block12: {
                l11 = (Long)objectArray[0];
                gH2 = (gH)objectArray[1];
                long l14 = l11 = z ^ l11;
                l13 = l14 ^ 0x7B353370563BL;
                l12 = l14 ^ 0x7138023FBC29L;
                l10 = l14 ^ 0x3A50EB8A0BDL;
                l = l14 ^ 0xB165DED2EA0L;
                CallSite callSite = StringDecryptor.a("r", (long)1652809235641105830L, (long)l11);
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l13;
                objectArray2[0] = a__.Sequential;
                boolean bl = gH2.a(objectArray2);
                if (callSite != false) return bl;
                try {
                    if (bl) break block12;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = (boolean)this.b.a();
                CallSite callSite2 = StringDecryptor.a("r", (Object)objectArray3, (long)1695765420177459724L, (long)l11);
                if (callSite2 == false) break block13;
            }
            Object[] objectArray4 = new Object[3];
            Object[] objectArray5 = new Object[2];
            objectArray5[1] = l13;
            objectArray5[0] = a__.Sequential;
            objectArray4[0] = gH2.a(objectArray5);
            objectArray4[1] = gH2.f(new Object[0]);
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = l12;
            objectArray6[0] = (boolean)this.b.a();
            objectArray4[2] = (boolean)StringDecryptor.a("r", (Object)objectArray6, (long)1695765420177459724L, (long)l11);
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = "skip(InteractEvent): true (shouldSkip=%b, dirty=%b, multiTask=%b)".formatted(objectArray4);
            objectArray7[0] = l;
            StringDecryptor.a("r", (Object)objectArray7, (long)1715726021727556714L, (long)l11);
            return true;
        }
        Object[] objectArray8 = new Object[1];
        objectArray8[0] = l10;
        if (tB.a(objectArray8) != lL.x) return false;
        Object[] objectArray9 = new Object[2];
        objectArray9[1] = "skip(InteractEvent): true (AutoMine swapped)";
        objectArray9[0] = l;
        StringDecryptor.a("r", (Object)objectArray9, (long)1715726021727556714L, (long)l11);
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object[] v26 = new Object[0];
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object v39 = null;
        Object[] v4 = new Object[0];
        Object v40 = null;
        Object v41 = null;
        Object[] v44 = new Object[0];
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object[] v48 = new Object[0];
        Object[] v49 = new Object[0];
        Object[] v5 = new Object[0];
        Object[] v50 = new Object[0];
        Object[] v51 = new Object[0];
        Object[] v52 = new Object[0];
        Object[] v53 = new Object[0];
        Object v54 = null;
        Object v55 = null;
        Object[] v56 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var11_7 = 0L;
        long var13_8 = 0L;
        long var15_9 = 0L;
        long var17_10 = 0L;
        long var19_11 = 0L;
        Object var21_13 = null;
        Object var22_12 = null;
        Object var23_14 = null;
        Object var23_15 = null;
        Object var24_16 = null;
        Object var24_17 = null;
        Object var25_18 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block95: {
            block121: {
                block122: {
                    block118: {
                        block104: {
                            block119: {
                                block120: {
                                    block106: {
                                        block107: {
                                            block105: {
                                                block108: {
                                                    block109: {
                                                        block98: {
                                                            block117: {
                                                                block116: {
                                                                    block102: {
                                                                        block115: {
                                                                            block113: {
                                                                                block114: {
                                                                                    block112: {
                                                                                        block111: {
                                                                                            block101: {
                                                                                                block110: {
                                                                                                    block99: {
                                                                                                        block100: {
                                                                                                            block96: {
                                                                                                                block97: {
                                                                                                                    var2_2 = (Long)var1_1[0];
                                                                                                                    var4_3 = (RotationEvent)var1_1[1];
                                                                                                                    v0 = var2_2 = oh_.z ^ var2_2;
                                                                                                                    var5_4 = v0 ^ 136917150050619L;
                                                                                                                    var7_5 = v0 ^ 88649399304721L;
                                                                                                                    var9_6 = v0 ^ 38424329008891L;
                                                                                                                    var11_7 = v0 ^ 80919316069262L;
                                                                                                                    var13_8 = v0 ^ 59334723545040L;
                                                                                                                    var15_9 = v0 ^ 106500472793996L;
                                                                                                                    var17_10 = v0 ^ 36556521855509L;
                                                                                                                    var19_11 = v0 ^ 65825262761784L;
                                                                                                                    v1 = new Object[1];
                                                                                                                    v1[0] = var9_6;
                                                                                                                    var22_12 = StringDecryptor.a("\u00fd", (Object)this, (Object)v1, (long)5616468064267891486L, (long)var2_2);
                                                                                                                    var21_13 = StringDecryptor.a("r", (long)5726263113009144894L, (long)var2_2);
                                                                                                                    if (var21_13 == false) {
                                                                                                                        try {
                                                                                                                            if (var22_12 == null) break block95;
                                                                                                                        }
                                                                                                                        catch (MatchException v2) {
                                                                                                                            throw v2;
                                                                                                                        }
                                                                                                                        catch (MatchException v3) {
                                                                                                                            throw v3;
                                                                                                                        }
                                                                                                                        v4 = new Object[2];
                                                                                                                        v4[1] = var22_12;
                                                                                                                        v4[0] = var7_5;
                                                                                                                        StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)5529825144844341226L, (long)var2_2);
                                                                                                                    }
                                                                                                                    if (StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)5565946190145361311L, (long)var2_2) == RotationMode.Grim) {
                                                                                                                        try {
                                                                                                                            v5 = new Object[1];
                                                                                                                            v5[0] = var11_7;
                                                                                                                            v6 = StringDecryptor.a("\u00fd", (Object)lg_.x, (Object)v5, (long)5719651104628734917L, (long)var2_2);
                                                                                                                            v7 = var21_13;
                                                                                                                            if (var2_2 <= 0L) break block96;
                                                                                                                            if (v7 != false) break block97;
                                                                                                                        }
                                                                                                                        catch (MatchException v8) {
                                                                                                                            throw v8;
                                                                                                                        }
                                                                                                                        catch (MatchException v9) {
                                                                                                                            throw v9;
                                                                                                                        }
                                                                                                                        if (v6 != false) {
                                                                                                                            var22_12 = new float[]{(float)(var22_12[0] + oh_.w.nextFloat(-0.01f, 0.01f)), (float)(var22_12[1] + oh_.w.nextFloat(-0.01f, 0.01f))};
                                                                                                                        }
                                                                                                                    }
                                                                                                                    v10 = new Object[1];
                                                                                                                    v10[0] = var17_10;
                                                                                                                    v6 = StringDecryptor.a("\u00fd", (Object)lN.x, (Object)v10, (long)5572332375406312284L, (long)var2_2);
                                                                                                                }
                                                                                                                v7 = var21_13;
                                                                                                            }
                                                                                                            if (var2_2 > 0L) {
                                                                                                                if (v7 == false) {
                                                                                                                    if (v6 != false) {
                                                                                                                        var23_14 = (float)(this.r++ % 0) * 0.31415927f;
                                                                                                                        var22_12 = new float[]{(float)(var22_12[0] + 5.0E-4f * (float)Math.cos(var23_14)), (float)(var22_12[1] + 5.0E-4f * (float)Math.sin(var23_14))};
                                                                                                                    }
                                                                                                                    var4_3.b(new Object[]{true});
                                                                                                                    var4_3.e = (float)var22_12[0];
                                                                                                                    var4_3.f = (float)var22_12[1];
                                                                                                                    v11 = new Object[1];
                                                                                                                    v11[0] = var17_10;
                                                                                                                    v6 = StringDecryptor.a("\u00fd", (Object)lN.x, (Object)v11, (long)5572332375406312284L, (long)var2_2);
                                                                                                                }
                                                                                                                v7 = var21_13;
                                                                                                            }
                                                                                                            if (var2_2 <= 0L) break block108;
                                                                                                            if (v7 != false) break block109;
                                                                                                            try {
                                                                                                                if (v6 == false) break block98;
                                                                                                            }
                                                                                                            catch (MatchException v12) {
                                                                                                                throw v12;
                                                                                                            }
                                                                                                            catch (MatchException v13) {
                                                                                                                throw v13;
                                                                                                            }
                                                                                                            v14 /* !! */  = this.s;
                                                                                                            if (var21_13 != false) break block99;
                                                                                                            if (!Float.isNaN(v14 /* !! */ )) break block100;
                                                                                                            v17 = NaNf;
                                                                                                            break block110;
                                                                                                        }
                                                                                                        v14 /* !! */  = (float)var22_12[0];
                                                                                                    }
                                                                                                    v17 = v14 /* !! */  - this.s;
                                                                                                }
                                                                                                var23_14 = v17;
                                                                                                v18 /* !! */  = this.t;
                                                                                                if (var21_13 != false) break block111;
                                                                                                try {
                                                                                                    if (!Float.isNaN(v18 /* !! */ )) break block101;
                                                                                                }
                                                                                                catch (MatchException v19) {
                                                                                                    throw v19;
                                                                                                }
                                                                                                catch (MatchException v20) {
                                                                                                    throw v20;
                                                                                                }
                                                                                                v21 = NaNf;
                                                                                                break block112;
                                                                                            }
                                                                                            v18 /* !! */  = (float)var22_12[1];
                                                                                        }
                                                                                        v21 = v18 /* !! */  - this.t;
                                                                                    }
                                                                                    var24_16 = v21;
                                                                                    cfr_temp_0 = var22_12[0] - this.s;
                                                                                    v22 = cfr_temp_0 == 0 ? 0 : (cfr_temp_0 > 0 ? 1 : -1);
                                                                                    v23 = var21_13;
                                                                                    if (var2_2 <= 0L) break block113;
                                                                                    if (v23 != false) break block114;
                                                                                    try {
                                                                                        if (v22 == false) {
                                                                                        }
                                                                                        // pseudo: GOTO lbl_1000
                                                                                    }
                                                                                    catch (MatchException v24) {
                                                                                        throw v24;
                                                                                    }
                                                                                    catch (MatchException v25) {
                                                                                        throw v25;
                                                                                    }
                                                                                    cfr_temp_1 = var22_12[1] - this.t;
                                                                                    v22 = cfr_temp_1 == 0 ? 0 : (cfr_temp_1 > 0 ? 1 : -1);
                                                                                }
                                                                                v23 = var21_13;
                                                                            }
                                                                            if (v23 == false) {
                                                                                // pseudo: if (v22 != false) goto lbl_1000
lbl_1000:
                                                                                // 1 sources

                                                                                {
                                                                                    v22 = (reference)true;
                                                                                    // pseudo: GOTO lbl137
                                                                                }
                                                                            }
                                                                            break block115;
lbl_1000:
                                                                            // 2 sources

                                                                            {
                                                                                v22 = (reference)false;
                                                                            }
                                                                        }
                                                                        var25_18 /* !! */  = v22;
                                                                        v26 = new Object[]{};
                                                                        v26[0] = Float.valueOf((float)var22_12[0]);
                                                                        v26[1] = Float.valueOf((float)var22_12[1]);
                                                                        v26[2] = Float.valueOf(var23_14);
                                                                        v26[3] = Float.valueOf(var24_16);
                                                                        v26[4] = (boolean)var25_18 /* !! */ ;
                                                                        v27 = v26;
                                                                        v28 = v26;
                                                                        v29 = 5;
                                                                        v30 = this.q.ah.k;
                                                                        if (var21_13 == false) {
                                                                            try {
                                                                                if (v30 == null) break block102;
                                                                            }
                                                                            catch (MatchException v31) {
                                                                                throw v31;
                                                                            }
                                                                            catch (MatchException v32) {
                                                                                throw v32;
                                                                            }
                                                                            v30 = this.q.ah.k;
                                                                        }
                                                                        v33 = StringDecryptor.a("\u00fd", (Object)v30, (long)5517109636460416338L, (long)var2_2).toShortString();
                                                                        break block116;
                                                                    }
                                                                    v33 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh_.e>";
                                                                }
                                                                if (var2_2 > 0L) {
                                                                    block103: {
                                                                        v27[v29] = v33;
                                                                        v27 = v28;
                                                                        v28 = v28;
                                                                        v29 = 0;
                                                                        v34 = this.q.ah.f;
                                                                        if (var21_13 == false) {
                                                                            try {
                                                                                if (v34 == null) break block103;
                                                                            }
                                                                            catch (MatchException v35) {
                                                                                throw v35;
                                                                            }
                                                                            catch (MatchException v36) {
                                                                                throw v36;
                                                                            }
                                                                            v34 = this.q.ah.f;
                                                                        }
                                                                        v33 = v34.blockPosition().toShortString();
                                                                        break block117;
                                                                    }
                                                                    v33 = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh_.e>";
                                                                }
                                                            }
                                                            v27[v29] = v33;
                                                            v37 = new Object[3];
                                                            v37[2] = var13_8;
                                                            v37[1] = v28;
                                                            v37[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh_.e>";
                                                            StringDecryptor.a("r", (Object)v37, (long)5488449268255914079L, (long)var2_2);
                                                            this.s = (float)var22_12[0];
                                                            this.t = (float)var22_12[1];
                                                        }
                                                        v38 = new Object[1];
                                                        v38[0] = var17_10;
                                                        v6 = StringDecryptor.a("\u00fd", (Object)lN.x, (Object)v38, (long)5572332375406312284L, (long)var2_2);
                                                    }
                                                    if (var2_2 < 0L) break block118;
                                                    v7 = var21_13;
                                                }
                                                if (v7 != false) break block118;
                                                try {
                                                    if (v6 == false) break block104;
                                                }
                                                catch (MatchException v39) {
                                                    throw v39;
                                                }
                                                catch (MatchException v40) {
                                                    throw v40;
                                                }
                                                v41 = this.q.ah.k;
                                                if (var21_13 != false) break block105;
                                                if (v41 == null) break block104;
                                                v41 = this.q.ah.k;
                                            }
                                            var23_15 = StringDecryptor.a("\u00fd", (Object)v41, (long)5517109636460416338L, (long)var2_2);
                                            var24_17 = new Vec3((double)var23_15.getX() + 0.5, (double)var23_15.getY() + 1.0, (double)var23_15.getZ() + 0.5);
                                            v6 = var21_13;
                                            if (var2_2 > 0L) {
                                                if (v6 == false) {
                                                    try {
                                                        v44 = new Object[3];
                                                        v44[2] = oh_.l.player.position();
                                                        v44[1] = var15_9;
                                                        v44[0] = var24_17;
                                                        v45 /* !! */  = (int)StringDecryptor.a("\u00fd", (Object)this, (Object)v44, (long)5538426834210197839L, (long)var2_2);
                                                        if (var2_2 <= 0L) break block106;
                                                        if (v45 /* !! */  == 0) break block107;
                                                    }
                                                    catch (MatchException v46) {
                                                        throw v46;
                                                    }
                                                    catch (MatchException v47) {
                                                        throw v47;
                                                    }
                                                    v48 = new Object[2];
                                                    v48[1] = var23_15;
                                                    v48[0] = var5_4;
                                                    StringDecryptor.a("\u00fd", (Object)lN.x, (Object)v48, (long)5729759605405596090L, (long)var2_2);
                                                }
                                                v6 = var21_13;
                                            }
                                            if (var2_2 < 0L) break block119;
                                            if (v6 == false) break block120;
                                        }
                                        v45 /* !! */  = 14868;
                                    }
                                    v49 = new Object[3];
                                    v49[2] = var13_8;
                                    v49[1] = new Object[]{var23_15.toShortString()};
                                    v49[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh_.e>";
                                    StringDecryptor.a("r", (Object)v49, (long)5488449268255914079L, (long)var2_2);
                                }
                                v6 = var21_13;
                            }
                            if (var2_2 < 0L) break block121;
                            if (v6 == false) break block122;
                        }
                        v50 = new Object[1];
                        v50[0] = var17_10;
                        v6 = StringDecryptor.a("\u00fd", (Object)lN.x, (Object)v50, (long)5572332375406312284L, (long)var2_2);
                    }
                    if (var2_2 < 0L) break block121;
                    if (v6 != false) {
                        v51 = new Object[3];
                        v51[2] = var13_8;
                        v51[1] = new Object[0];
                        v51[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh_.e>";
                        StringDecryptor.a("r", (Object)v51, (long)5488449268255914079L, (long)var2_2);
                    }
                }
                v52 = new Object[2];
                v52[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh_.e>";
                v52[0] = var19_11;
                StringDecryptor.a("r", (Object)v52, (long)5645063608891952626L, (long)var2_2);
                v6 = var21_13;
            }
            if (var2_2 < 0L) { /* pseudo: GOTO lbl294 */ }
            if (v6 == false) return;
        }
        try {
            v53 = new Object[1];
            v53[0] = var17_10;
            v6 = StringDecryptor.a("\u00fd", (Object)lN.x, (Object)v53, (long)5572332375406312284L, (long)var2_2);
lbl294:
            // 2 sources

            if (v6 == false) return;
        }
        catch (MatchException v54) {
            throw v54;
        }
        catch (MatchException v55) {
            throw v55;
        }
        v56 = new Object[3];
        v56[2] = var13_8;
        v56[1] = new Object[0];
        v56[0] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oh_.e>";
        StringDecryptor.a("r", (Object)v56, (long)5488449268255914079L, (long)var2_2);
    }

    public void f(Object[] objectArray) {
        this.r = 0;
        this.s = Float.NaN;
        this.t = Float.NaN;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method
    // removed duplicate method

    @Override
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean l(Object[] objectArray) {
        block8: {
            long l = (Long)objectArray[0];
            long l10 = (l = z ^ l) ^ 0x7627D26AC659L;
            v__ v__2 = (v__)this.h.a();
            CallSite callSite = StringDecryptor.a("r", (long)-2777995292510473669L, (long)l);
            v__ v__3 = v__2;
            v__ v__4 = v__.Count;
            if (callSite == false) {
                try {
                    if (v__3 == v__4) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                v__3 = v__2;
                v__4 = v__.Off;
            }
            if (v__3 != v__4) {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                return (boolean)StringDecryptor.a("r", (Object)objectArray2, (long)-2601526349083475785L, (long)l);
            }
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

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
    public boolean m(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = z ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)-6241813783801565386L, (long)l);
        oh_ oh_2 = this;
        if (callSite != false) {
            try {
                if (StringDecryptor.a("\u00fd", (Object)oh_2, (Object)new Object[0], (long)-6107316110567246945L, (long)l) == RotationMode.Grim) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            oh_2 = this;
        }
        boolean bl = oh_2.c.a();
        if (callSite == false) return bl;
        if (bl) return true;
        return false;
    }

    public boolean n(Object[] objectArray) {
        return this.c.a();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        z = 91021766278125L;
        C = new HashMap(13);
        w = new Random();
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

