/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.StringDecryptor;
import dev.boze.client.aM;
import dev.boze.client.aZ;
import dev.boze.client.dx_;
import dev.boze.client.gT;
import dev.boze.client.j3;
import dev.boze.client.lL;
import dev.boze.client.oG;
import dev.boze.client.oI;
import dev.boze.client.qX;
import dev.boze.client.qr_;
import dev.boze.client.qs_;
import dev.boze.client.qx_;
import dev.boze.client.rY;
import dev.boze.client.rt_;
import dev.boze.client.t2;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.AABB;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oK
implements j3,
MinecraftAccess {
    private final BooleanOption a;
    private final ModeOption b;
    private final BooleanOption c;
    private final rt_ d;
    private final BooleanOption e;
    public final BooleanOption f;
    private final FloatOption g;
    private final rt_ h;
    public final BooleanOption i;
    private final rt_ j;
    public final BooleanOption k;
    private final rt_ m;
    private final qX n;
    public final rY o;
    public final HashMap p;
    private float q;
    private float r;
    private int s;
    private static final long t = 29559818394149L;
    private static final Map w = new HashMap(13);

    public oK() {
        long l;
        long l10 = l = t ^ 0x17EEC3AAD6ADL;
        long l11 = l10 ^ 0x78446D76D577L;
        long l12 = l10 ^ 0x487AD052186BL;
        long l13 = l10 ^ 0x4C0D148274EBL;
        long l14 = l10 ^ 0x1A44F4538A1FL;
        int n = (int)(l14 >>> 32);
        int n10 = (int)(l14 << 32 >>> 48);
        int n11 = (int)(l14 << 48 >>> 48);
        long l15 = l10 ^ 0x388EDD5B5654L;
        long l16 = l10 ^ 0xCF9E66561B1L;
        this.a = new BooleanOption("Render", true, "Render block being mined");
        this.b = new ModeOption("Mode", aZ.Grow, "Animation mode for mining render\n - Grow: Box grows from center as mining progresses\n - Shrink: Box shrinks from full size as mining progresses\n - Cross: Both grow and shrink boxes rendered together\n - Static: Full-size box with no animation\n", l12, (Option)this.a);
        this.c = new BooleanOption("Interpolate", true, l15, "Smoothly interpolate the mining animation between ticks\nOff updates once per tick", (Option)this.a);
        this.d = new rt_(l11, "Mining", qx_.k, "Color for mining blocks", (Option)this.a);
        this.e = new BooleanOption("MapColors", true, "Map changing colors to break progress", l16, () -> this.d.a((Object[])new Object[0]).b instanceof qr_, this.a);
        this.f = new BooleanOption("Fade", true, "Fade render");
        this.g = new FloatOption("Duration", 1.0f, 0.1f, 5.0f, n, 0.1f, "Fade duration in seconds", (short)n10, this.f, n11);
        this.h = new rt_(l11, "Fade", qx_.n, "Color for faded blocks", (Option)this.f);
        this.i = new BooleanOption("InstantPos", false, "Show block that can be instant-mined");
        this.j = new rt_(l11, "Color", qx_.p, "Color for instant blocks", (Option)this.i);
        this.k = new BooleanOption("Queue", false, "Show block in the queue");
        this.m = new rt_(l11, "Color", qx_.i, "Color for queued blocks", (Option)this.k);
        this.n = new qX();
        this.o = new rY("Renderer", "Renderer settings", new Option[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n.a}, l13);
        this.p = new HashMap();
        this.q = 0.0f;
        this.r = 0.0f;
        this.s = Integer.MIN_VALUE;
    }

    @Override
    public Option[] a(Object[] objectArray) {
        return this.o.a(new Object[0]);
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
    public boolean b(Object[] objectArray) {
        CallSite callSite;
        boolean bl;
        CallSite callSite2;
        long l;
        block92: {
            block93: {
                CallSite callSite3;
                block89: {
                    block90: {
                        l = (Long)objectArray[0];
                        long l10 = (l = t ^ l) ^ 0x4DBCB2983DFEL;
                        callSite2 = StringDecryptor.a("r", (long)-5623623297973523822L, (long)l);
                        Object[] objectArray2 = new Object[1];
                        objectArray2[0] = l10;
                        bl = this.n.a(objectArray2);
                        if (callSite2 != null) {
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
                            bl = this.a.a();
                        }
                        if (callSite2 != null) {
                            block85: {
                                CallSite callSite4;
                                block86: {
                                    block87: {
                                        block88: {
                                            try {
                                                if (!bl) break block85;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            bl = lL.x.D.t.isEmpty();
                                            callSite4 = callSite2;
                                            if (l < 0L) break block86;
                                            if (callSite4 == null) break block87;
                                            if (l <= 0L) break block87;
                                            if (!bl) break block88;
                                            bl = lL.x.D.y.isEmpty();
                                            callSite3 = callSite2;
                                            if (l < 0L) break block89;
                                            if (callSite3 == null) break block90;
                                            if (l <= 0L) break block90;
                                            if (bl) break block85;
                                        }
                                        bl = this.d.a((Object[])new Object[0]).b instanceof qs_;
                                    }
                                    callSite4 = callSite2;
                                }
                                if (callSite4 == null) return bl;
                                try {
                                    if (bl) return true;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                            }
                            bl = this.f.a();
                        }
                    }
                    callSite3 = callSite2;
                }
                if (callSite3 != null) {
                    block91: {
                        try {
                            if (!bl) break block91;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl = this.p.isEmpty();
                        callSite = callSite2;
                        if (l <= 0L) break block92;
                        if (callSite == null) break block93;
                        if (l < 0L) break block93;
                        if (bl) break block91;
                        bl = this.h.a((Object[])new Object[0]).b instanceof qs_;
                        if (callSite2 == null) return bl;
                        if (bl) return true;
                    }
                    bl = this.i.a();
                }
            }
            callSite = callSite2;
        }
        if (l > 0L) {
            if (callSite != null) {
                block94: {
                    lL lL2;
                    block95: {
                        try {
                            if (!bl) break block94;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        lL2 = lL.x;
                        if (l <= 0L || callSite2 == null) break block95;
                        if (lL2.U == null) break block94;
                        lL2 = lL.x;
                    }
                    if (lL2.F.a() != aM.Off) {
                        try {
                            bl = this.j.a((Object[])new Object[0]).b instanceof qs_;
                            if (callSite2 == null) return bl;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (bl) return true;
                    }
                }
                bl = this.k.a();
            }
            callSite = callSite2;
        }
        if (l > 0L) {
            if (callSite != null) {
                try {
                    if (!bl) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = lL.x.P.a.isEmpty();
            }
            callSite = callSite2;
        }
        if (l >= 0L) {
            if (callSite != null) {
                try {
                    if (bl) return false;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.m.a((Object[])new Object[0]).b instanceof qs_;
            }
            callSite = callSite2;
        }
        if (callSite == null) return bl;
        if (!bl) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c(Object[] objectArray) {
        oK oK2;
        long l;
        AABB aABB;
        gT gT2;
        block11: {
            block10: {
                qr_ qr_2;
                long l10;
                float f;
                block12: {
                    long l11 = (Long)objectArray[0];
                    gT2 = (gT)objectArray[1];
                    aABB = (AABB)objectArray[2];
                    f = ((Float)objectArray[3]).floatValue();
                    long l12 = l11 = t ^ l11;
                    l = l12 ^ 0x3D189EE15C41L;
                    l10 = l12 ^ 0x1B34563B96BFL;
                    CallSite callSite = StringDecryptor.a("r", (long)5620730804620989798L, (long)l11);
                    if (this.e.a().booleanValue()) {
                    }
                    break block10;
                    oK oK3 = this;
                    if (!(oK3.d.a((Object[])new Object[0]).b instanceof qr_)) break block10;
                    qr_2 = (qr_)this.d.a((Object[])new Object[0]).b;
                    oK2 = this;
                    if (l11 < 0L) break block11;
                    break block12;
                    if (true) { // pseudo catch (MatchException matchException)
                        throw matchException;
                    }
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = l10;
                objectArray2[0] = Float.valueOf(f);
                Object[] objectArray3 = new Object[9];
                objectArray3[8] = 0;
                objectArray3[7] = Float.valueOf(0.0f);
                objectArray3[6] = dx_.Full;
                objectArray3[5] = l;
                objectArray3[4] = Float.valueOf(this.d.a((Object[])new Object[0]).d);
                objectArray3[3] = Float.valueOf(this.d.a((Object[])new Object[0]).c);
                objectArray3[2] = qr_2.b(objectArray2);
                objectArray3[1] = aABB;
                objectArray3[0] = gT2;
                oK2.n.m(objectArray3);
                return;
            }
            oK2 = this;
        }
        Object[] objectArray4 = new Object[9];
        objectArray4[8] = 0;
        objectArray4[7] = Float.valueOf(0.0f);
        objectArray4[6] = dx_.Full;
        objectArray4[5] = l;
        objectArray4[4] = Float.valueOf(this.d.a((Object[])new Object[0]).d);
        objectArray4[3] = Float.valueOf(this.d.a((Object[])new Object[0]).c);
        objectArray4[2] = this.d.a((Object[])new Object[0]).b;
        objectArray4[1] = aABB;
        objectArray4[0] = gT2;
        oK2.n.m(objectArray4);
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

