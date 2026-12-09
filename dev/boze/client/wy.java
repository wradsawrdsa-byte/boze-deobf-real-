/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.dx_;
import dev.boze.client.mixininterfaces.IVec3d;
import dev.boze.client.nV;
import dev.boze.client.qk_;
import dev.boze.client.qy_;
import dev.boze.client.ww;
import java.lang.invoke.CallSite;
import java.util.Objects;
import java.util.UUID;
import net.minecraft.world.entity.player.Player;

public class wy
extends ww {
    public final UUID c;
    private final long d;
    private final double e;
    private final float f;
    private final float g;
    private final float h;
    public final nV i;
    private static final long j = 56028071393430L;

    public wy(nV nV2, long l, Player player) {
        long l10 = (l = j ^ l) ^ 0x5D63FECB1010L;
        int n = (int)(l10 >>> 32);
        int n10 = (int)(l10 << 32 >>> 48);
        int n11 = (int)(l10 << 48 >>> 48);
        CallSite callSite = StringDecryptor.a("r", (long)1689260901502885098L, (long)l);
        nV nV3 = nV2;
        Objects.requireNonNull(nV3);
        this.i = nV3;
        CallSite callSite2 = callSite;
        super(n, player, n10, "Popped Player", 20.0f, (char)n11, false);
        this.c = player.getUUID();
        this.d = System.currentTimeMillis();
        this.e = player.getY();
        this.a(new Object[]{player});
        this.swinging = player.swinging;
        this.attackAnim = player.attackAnim;
        this.swingTime = player.swingTime;
        this.f = player.attackAnim;
        this.g = player.walkAnimation.speed();
        this.h = player.walkAnimation.position();
        this.setShiftKeyDown(player.isShiftKeyDown());
        this.setSprinting(player.isSprinting());
        if (callSite2 == false) {
            boolean bl = StringDecryptor.a("r", (long)1509219669526439493L, (long)l) == false;
            StringDecryptor.a("r", (boolean)bl, (long)1518215577774856080L, (long)l);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        qk_ qk_2;
        double d;
        long l;
        long l10;
        long l11;
        float f;
        block27: {
            CallSite callSite;
            long l12;
            long l13;
            qk_ qk_3;
            block29: {
                block26: {
                    float f5;
                    block28: {
                        long l14 = (Long)objectArray[0];
                        qk_3 = (qk_)objectArray[1];
                        f = ((Float)objectArray[2]).floatValue();
                        long l15 = l14 = j ^ l14;
                        l11 = l15 ^ 0x44CD3EE63D35L;
                        l13 = l15 ^ 0x31D05DB754B5L;
                        l12 = l15 ^ 0x5AA0B06BA286L;
                        l10 = l15 ^ 0x23C4301AAC34L;
                        l = l15 ^ 0x3FCAB7AD60A0L;
                        callSite = StringDecryptor.a("r", (long)-5720710851584398137L, (long)l14);
                        float f10 = wy.l.player.distanceTo(this) - (float)this.i.F.a(new Object[0]).intValue();
                        f5 = f10 == 0.0f ? (byte)0 : (f10 > 0.0f ? (byte)1 : -1);
                        if (callSite != false) break block28;
                        try {
                            if (f5 > 0) {
                                return false;
                            }
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        if (l14 < 0L) break block29;
                        f5 = (float)this.i.z.a().booleanValue();
                    }
                    if (f5 == false) break block26;
                    Player player = wy.l.level.getPlayerByUUID(this.c);
                    if (callSite != false) break block29;
                    try {
                        if (player == null) break block26;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    this.b(new Object[]{player});
                    this.swinging = player.swinging;
                    this.attackAnim = player.attackAnim;
                    this.swingTime = player.swingTime;
                    this.setShiftKeyDown(player.isShiftKeyDown());
                    this.setSprinting(player.isSprinting());
                }
                this.yOld = this.getY();
                ((IVec3d)((Object)this.position())).setY(this.e + (double)(System.currentTimeMillis() - this.d) * 0.01 * this.i.E.a(new Object[0]));
            }
            d = 1.0 - (double)(System.currentTimeMillis() - this.d) * 0.001 * this.i.D.a(new Object[0]);
            double d9 = d - 0.0;
            double d10 = d9 == 0.0 ? (byte)0 : (d9 < 0.0 ? (byte)-1 : 1);
            if (callSite != false) return (boolean)d10;
            if (d10 <= 0) {
                d10 = 1.0;
                return (boolean)d10;
            }
            qk_2 = qk_3;
            try {
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l11;
                if (!this.i.C.a(objectArray2)) break block27;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = l12;
            objectArray3[0] = this.i.B.a(new Object[0]);
            this.i.C.p(objectArray3);
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = l13;
            objectArray4[0] = this.i.B.a(new Object[0]);
            qk_2 = this.i.C.b(objectArray4);
        }
        Object[] objectArray5 = new Object[1];
        objectArray5[0] = l11;
        Object[] objectArray6 = new Object[9];
        objectArray6[8] = this.i.C.a(objectArray5) ? dx_.Triangles : dx_.Full;
        objectArray6[7] = (boolean)this.i.A.a();
        objectArray6[6] = l10;
        objectArray6[5] = Float.valueOf(this.i.B.a((Object[])new Object[0]).d * (float)d);
        objectArray6[4] = Float.valueOf(this.i.B.a((Object[])new Object[0]).c * (float)d);
        objectArray6[3] = this.i.B.a((Object[])new Object[0]).b;
        objectArray6[2] = this;
        objectArray6[1] = Float.valueOf(f);
        objectArray6[0] = qk_2;
        qy_.b(objectArray6);
        Object[] objectArray7 = new Object[1];
        objectArray7[0] = l11;
        try {
            if (!this.i.C.a(objectArray7)) return false;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        Object[] objectArray8 = new Object[2];
        objectArray8[1] = this.i.B.a(new Object[0]);
        objectArray8[0] = l;
        this.i.C.r(objectArray8);
        return false;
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

