/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dx_;
import dev.boze.client.gT;
import dev.boze.client.j3;
import dev.boze.client.qX;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.uB;
import dev.boze.client.uC;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class uA
implements j3,
MinecraftAccess {
    private static final List a;
    public final BooleanOption b;
    public final rt_ c;
    public final FloatOption d;
    public final qX e;
    public final IntOption f;
    public final FloatOption g;
    public final FloatOption h;
    public final FloatOption i;
    private final HashMap j;
    public final Option[] k;
    private static final long m;
    private static final Map p;

    public uA() {
        long l;
        long l10 = l = m ^ 0x2324CF506D8CL;
        long l11 = l10 ^ 0x3A41E9B03B1L;
        long l12 = l10 ^ 0x61A487BE5CD9L;
        int n = (int)(l12 >>> 32);
        int n10 = (int)(l12 << 32 >>> 48);
        int n11 = (int)(l12 << 48 >>> 48);
        long l13 = l10 ^ 0x2A19547B5A8FL;
        int n12 = (int)(l13 >>> 32);
        int n13 = (int)(l13 << 32 >>> 48);
        int n14 = (int)(l13 << 48 >>> 48);
        this.b = new BooleanOption("Render", true, "Enable placement rendering");
        this.c = new rt_(l11, "Color", qx_.i, "Color for placement rendering", (Option)this.b);
        this.d = new FloatOption("Fade", 0.0f, -1.0f, 1.0f, n, 0.05f, "Fade out render\nPositive for upwards\nNegative for downwards\n", (short)n10, this.b, n11);
        this.e = new qX();
        this.f = new IntOption(n12, (short)n13, "RenderTicks", 10, (char)n14, 1, 20, 1, "Amount of ticks to render placements for", this.b);
        this.g = new FloatOption("AnimOpacity", 0.1f, 0.0f, 1.0f, n, 0.01f, "Opacity animation duration (0 = no fade, 1 = fade over entire time)", (short)n10, this.b, n11);
        this.h = new FloatOption("AnimGrow", 0.1f, 0.0f, 0.5f, n, 0.01f, "Grow animation duration (starts at beginning)", (short)n10, this.b, n11);
        this.i = new FloatOption("AnimShrink", 0.1f, 0.0f, 0.5f, n, 0.01f, "Shrink animation duration (starts near end)", (short)n10, this.b, n11);
        this.j = new HashMap();
        this.k = new Option[]{this.b, this.c, this.d, this.e.a, this.f, this.g, this.h, this.i};
        this.e.b(new Object[]{this.b});
        a.add(this);
    }

    @EventHandler
    public void a(gT gT2) {
        boolean bl;
        long l;
        block3: {
            boolean bl2;
            block4: {
                long l10 = m ^ 0x137605BE455BL;
                l = l10 ^ 0x5CB352602CA6L;
                bl = uC.f();
                try {
                    bl2 = this.b.a();
                    if (bl) break block3;
                    if (bl2) break block4;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                return;
            }
            bl2 = this.j.entrySet().removeIf(entry -> {
                long l;
                block2: {
                    block3: {
                        long l10 = m ^ 0x449BCFBADCEFL;
                        long l11 = l10 ^ 0x1D2200EB87A5L;
                        boolean bl = uC.f();
                        try {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l11;
                            long l12 = System.currentTimeMillis() - ((uB)entry.getValue()).a(new Object[0]) - (long)this.a(objectArray);
                            l = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
                            if (bl) break block2;
                            if (l <= 0) break block3;
                        }
                        catch (MatchException matchException) {
                            throw new RuntimeException(matchException);
                        }
                        l = 1;
                        break block2;
                    }
                    l = 0;
                }
                return (boolean)l;
            });
        }
        for (uB uB2 : this.j.values()) {
            long l11 = uB2.a(new Object[0]);
            AABB aABB = new AABB(uB2.a[0], uB2.a[1], uB2.a[2], uB2.a[0] + 1, uB2.a[1] + 1, uB2.a[2] + 1);
            Object[] objectArray = new Object[4];
            objectArray[3] = l11;
            objectArray[2] = aABB;
            objectArray[1] = l;
            objectArray[0] = gT2;
            this.c(objectArray);
            if (!bl) continue;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void a(Object[] objectArray) {
        block9: {
            BlockPos blockPos;
            block11: {
                BlockHitResult blockHitResult;
                block10: {
                    boolean bl;
                    long l = (Long)objectArray[0];
                    blockHitResult = (BlockHitResult)objectArray[1];
                    l = m ^ l;
                    CallSite callSite = StringDecryptor.a("r", (long)3939104738265778769L, (long)l);
                    boolean bl2 = this.b.a();
                    if (callSite == false) {
                        try {
                            if (!bl2) break block9;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl2 = uA.l.level.getBlockState(blockHitResult.getBlockPos()).isAir();
                    }
                    if (!(bl = bl2)) break block10;
                    blockPos = blockHitResult.getBlockPos();
                    if (callSite == false) break block11;
                }
                blockPos = blockHitResult.getBlockPos().relative(blockHitResult.getDirection());
            }
            this.j.put(blockPos, this.a(new Object[]{blockPos}));
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        BlockPos blockPos = (BlockPos)objectArray[1];
        l = m ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)8226940114757258960L, (long)l);
        Object object = this.b.a();
        if (callSite != false) return;
        try {
            if (!((Boolean)object).booleanValue()) return;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        object = this.j.put(blockPos, this.a(new Object[]{blockPos}));
    }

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
    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void c(Object[] objectArray) {
        float f;
        long l;
        AABB aABB;
        gT gT2;
        block23: {
            double d;
            float f5;
            double d9;
            CallSite callSite;
            block21: {
                block22: {
                    block19: {
                        float f10;
                        block20: {
                            long l10;
                            long l11;
                            long l12;
                            block17: {
                                long l13;
                                long l14;
                                block18: {
                                    gT2 = (gT)objectArray[0];
                                    long l15 = (Long)objectArray[1];
                                    aABB = (AABB)objectArray[2];
                                    l14 = (Long)objectArray[3];
                                    long l16 = l15 = m ^ l15;
                                    l12 = l16 ^ 0x43B489E1C575L;
                                    l = l16 ^ 0xAD63D799743L;
                                    callSite = StringDecryptor.a("r", (long)7884218552139115898L, (long)l15);
                                    if (!this.b.a().booleanValue()) {
                                        return;
                                    }
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = l12;
                                    long l17 = l14 + (long)this.a(objectArray2);
                                    l13 = System.currentTimeMillis();
                                    l11 = l13;
                                    l10 = l17;
                                    if (callSite == false) break block17;
                                    if (l11 <= l10) break block18;
                                    return;
                                }
                                l11 = l13;
                                l10 = l14;
                            }
                            Object[] objectArray3 = new Object[1];
                            objectArray3[0] = l12;
                            d9 = Mth.clamp((double)(l11 - l10) / (double)this.a(objectArray3), 0.0, 1.0);
                            f = 1.0f;
                            float f11 = this.g.a(new Object[0]).floatValue() - 0.0f;
                            f5 = f11 == 0.0f ? 0 : (f11 > 0.0f ? 1 : -1);
                            if (callSite == false) break block19;
                            if (f5 <= 0) break block20;
                            d = Mth.clamp((d9 - (1.0 - (double)this.g.a(new Object[0]).floatValue())) / (double)this.g.a(new Object[0]).floatValue(), 0.0, 1.0);
                            f = (float)(1.0 - d);
                        }
                        f5 = (f10 = this.h.a(new Object[0]).floatValue() - 0.0f) == 0.0f ? 0 : (f10 > 0.0f ? 1 : -1);
                    }
                    if (callSite == false) break block21;
                    if (f5 <= 0) break block22;
                    d = Mth.clamp(d9 / (double)this.h.a(new Object[0]).floatValue(), 0.0, 1.0);
                    aABB = aABB.inflate((1.0 - d) * -0.5);
                }
                float f12 = this.i.a(new Object[0]).floatValue() - 0.0f;
                f5 = f12 == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1);
            }
            if (f5 > 0) {
                d = Mth.clamp((d9 - (1.0 - (double)this.i.a(new Object[0]).floatValue())) / (double)this.i.a(new Object[0]).floatValue(), 0.0, 1.0);
                if (callSite == false) return;
                if (!(d > 0.0)) break block23;
                aABB = aABB.inflate(d * -0.5);
            }
        }
        Object[] objectArray4 = new Object[10];
        objectArray4[9] = Float.valueOf(f);
        objectArray4[8] = 0;
        objectArray4[7] = Float.valueOf(this.d.a(new Object[0]).floatValue());
        objectArray4[6] = dx_.Full;
        objectArray4[5] = Float.valueOf(this.c.a((Object[])new Object[0]).d);
        objectArray4[4] = l;
        objectArray4[3] = Float.valueOf(this.c.a((Object[])new Object[0]).c);
        objectArray4[2] = this.c.a((Object[])new Object[0]).b;
        objectArray4[1] = aABB;
        objectArray4[0] = gT2;
        this.e.n(objectArray4);
    }

    // removed duplicate method

    static {
        m = 94317774305218L;
        p = new HashMap(13);
        a = new ArrayList();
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

