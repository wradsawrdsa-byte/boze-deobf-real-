/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.d0;
import dev.boze.client.d1;
import dev.boze.client.dN;
import dev.boze.client.dY;
import dev.boze.client.dZ;
import dev.boze.client.j3;
import dev.boze.client.jY;
import dev.boze.client.lc_;
import dev.boze.client.rP;
import dev.boze.client.rv_;
import dev.boze.client.sB;
import dev.boze.client.sC;
import dev.boze.client.sD;
import dev.boze.client.sv_;
import dev.boze.client.uE;
import dev.boze.client.uK;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uC
implements j3,
MinecraftAccess {
    public final rP a;
    public final ModeOption b;
    public final BooleanOption c;
    public final ModeOption d;
    public final ModeOption e;
    public final rv_ f;
    public final rv_ g;
    public final IntOption h;
    public final rv_ i;
    public final rv_ j;
    public final rv_ k;
    public final rv_ m;
    public final BooleanOption n;
    public final DoubleOption o;
    public final DoubleOption p;
    public final BooleanOption q;
    public final BooleanOption r;
    public final IntOption s;
    public final IntOption t;
    public final ModeOption u;
    public final BooleanOption v;
    public final BooleanOption w;
    private final Option[] x;
    private d0 y;
    private final Timer z;
    private final Timer A;
    private static final long R = 117189196960287L;
    private static final Map U;

    public uC() {
        long l;
        long l10 = l = R ^ 0x69356528A1AEL;
        long l11 = l10 ^ 0x29B2596C059EL;
        long l12 = l10 ^ 0x523B1ABA2FD1L;
        long l13 = l10 ^ 0x5A2C05EA23EL;
        long l14 = l10 ^ 0x90894390433L;
        int n = (int)(l14 >>> 48);
        int n10 = (int)(l14 << 16 >>> 48);
        int n11 = (int)(l14 << 32 >>> 32);
        long l15 = l10 ^ 0x25512EA5E88L;
        this.a = new rP("AntiCheat", "AntiCheat settings");
        this.b = new ModeOption(l12, "Mode", d1.Grim, "The anti-cheat mode to use\n - NCP: For cc, 6b6t, etc.\n - Grim: For 2b2t, grim cc, etc.\n - Ghost: For legit servers\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = R ^ 0x30A7803C0187L;
                    long l10 = l ^ 0xE2A3253599L;
                    boolean bl2 = uC.f();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        bl = lc_.x.b(objectArray);
                        if (bl2) break block2;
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
        }, this.a);
        this.c = new BooleanOption("MultiTask", false, "Place while already using items", l15, this::a, this.a);
        this.d = new ModeOption(l12, "GhostRotate", dZ.Normal, "Ghost rotation mode\n - Normal: Rotate normally\n - Mouse: Rotate like AimAssist, using mouse\n", this::b, this.a);
        this.e = new ModeOption(l12, "AimPoint", dY.Distance, "Aim point to use\n - Distance: Point closest to you\n - Angle: Point with the smallest angle to you\n", this::b, this.a);
        this.f = new rv_("AimSpeed", new double[]{2.0, 4.0}, 0.1, (char)n, 5.0, 0.1, "Aim speed", (char)n10, this::b, this.a, n11);
        this.g = new rv_("BoxScale", new double[]{0.87, 0.93}, 0.1, (char)n, 0.95, 0.01, "Scale block's bounding box to aim within\nRecommended to keep close to max\n", (char)n10, this::b, this.a, n11);
        this.h = new IntOption("Resolution", 3, 2, 8, 1, "Resolution of ray casting checks\nHigher = better, but more CPU usage\n", this::b, this.a, l11);
        this.i = new rv_("SwapDelay", new double[]{1.5, 3.0}, 0.0, (char)n, 10.0, 0.1, "Delay to swap in ticks", (char)n10, this::b, this.a, n11);
        this.j = new rv_("PlaceDelay", new double[]{1.5, 3.0}, 0.0, (char)n, 10.0, 0.1, "Delay to place in ticks", (char)n10, this::b, this.a, n11);
        this.k = new rv_("SneakDelay", new double[]{1.0, 2.0}, 0.0, (char)n, 10.0, 0.1, "Delay (ticks) to hold sneak before placing on interactable blocks\nOnly applies in Ghost mode when placing against chests, ender chests, etc.\n", (char)n10, this::b, this.a, n11);
        this.m = new rv_("UnsneakDelay", new double[]{1.0, 2.0}, 0.0, (char)n, 10.0, 0.1, "Delay (ticks) to wait after placing before releasing sneak\nOnly applies in Ghost mode when placing against interactable blocks\n", (char)n10, this::b, this.a, n11);
        this.n = new BooleanOption("Rotate", true, "Rotate to place blocks", l15, this::a, this.a);
        this.o = new DoubleOption("Reach", 4.5, 3.0, 6.0, 0.1, "Reach to place blocks within\n4.5 is vanilla\n5-6 may work on some servers\n", this::a, this.a, l13);
        this.p = new DoubleOption("WallsReach", 0.0, 0.0, 6.0, 0.1, "Reach to place through walls within", () -> {
            boolean bl;
            long l = R ^ 0x155B6F0B4FF7L;
            long l10 = l ^ 0x45CAE96F80F8L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) == d1.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a, l13);
        this.q = new BooleanOption("StrictDirection", true, "Strict direction check\nNeeded on most servers\n", l15, () -> {
            boolean bl;
            long l = R ^ 0x63B5E7534E1DL;
            long l10 = l ^ 0x332461378112L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) != d1.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a);
        this.r = new BooleanOption("AirPlace", false, "Place blocks against air\nWorks on 2b2t\n", l15, () -> {
            boolean bl;
            long l = R ^ 0x244D597544FL;
            long l10 = l ^ 0x52D553F39B40L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) != d1.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a);
        this.s = new IntOption("PlaceRate", 4, 1, 8, 1, "Maximum blocks to place per tick\n1 is most consistent, but 3-4 tends to work on most servers\n", this::a);
        this.t = new IntOption("Delay", 0, 0, 20, 1, "Ticks to wait between placement rounds\n0 means no delay\n", this::a);
        this.u = new ModeOption("Swap", dN.Silent, "Mode for swapping to blocks\nHot-bar only modes:\n - Normal: Vanilla swap, hot-bar only\n - Silent: Instantaneously swap to block and back\nWhole inventory modes (you don't need to keep the block(s) in your hot-bar):\n - Alt: Alternative silent swap mode, may work where mode silent is patched\nNote: Whole inventory modes may not work on some servers\n", this::a);
        this.v = new BooleanOption("GrimBypass", false, "Bypass grim's item use check by sending a use item packet after swapping", l15, () -> {
            dN dN2;
            Enum enum_;
            block13: {
                boolean bl;
                block12: {
                    long l = R ^ 0x3758CAB7FA75L;
                    long l10 = l ^ 0x67C94CD3357AL;
                    bl = uC.f();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        enum_ = this.a(objectArray);
                        if (bl) break block12;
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
                        if (enum_ != d1.Grim) return false;
                    }
                    enum_ = this.u.a();
                }
                try {
                    dN2 = dN.Normal;
                    if (bl) break block13;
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
                    if (enum_ == dN2) return true;
                }
                enum_ = this.u.a();
                dN2 = dN.Silent;
            }
            try {
                if (enum_ != dN2) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        }, this.u);
        this.w = new BooleanOption("VanillaPlace", false, "Use vanilla interactBlock instead of packet place", l15, () -> false, this.a);
        this.x = new Option[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w};
        this.y = d0.IDLE;
        this.z = new Timer();
        this.A = new Timer();
    }

    public d1 a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = R ^ l) ^ 0xA419909290EL;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)-3951822462293451735L, (long)l) != false) {
            return d1.Ghost;
        }
        return (d1)this.b.a();
    }

    public boolean a() {
        boolean bl;
        long l = R ^ 0x3597F89169BL;
        long l10 = l ^ 0x53C8F9EDD994L;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            bl = this.a(objectArray) != d1.Ghost;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    public boolean b() {
        boolean bl;
        long l = R ^ 0x1A8E757D9A30L;
        long l10 = l ^ 0x4A1FF319553FL;
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            bl = this.a(objectArray) == d1.Ghost;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        return bl;
    }

    public boolean c() {
        return this.r.a();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    public int b(Object[] objectArray) {
        return this.t.a(new Object[0]);
    }

    @Override
    // removed duplicate method

    public boolean d(Object[] objectArray) {
        return this.n.a();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * WARNING - void declaration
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    public boolean c(Object[] var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [11[CATCHBLOCK]], but top level block is 6[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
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

    public boolean e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = R ^ l;
        boolean bl = this.y == d0.UNSNEAK;
        return bl;
    }

    static {
        long l = R ^ 0x37157A3D47ADL;
        U = new HashMap(13);
        uC.b((boolean)false);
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

