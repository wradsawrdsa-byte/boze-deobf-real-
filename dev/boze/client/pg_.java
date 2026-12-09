/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.m3;
import dev.boze.client.t_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.joml.Vector3d;

public class pg_ {
    private final List a;
    private final Vector3d b;
    private final Timer c;
    public BlockHitResult d;
    public Entity e;
    private int f;
    public final m3 g;
    private static final long h = 127411285641673L;
    private static final long i;

    public pg_(m3 m32) {
        m3 m33 = m32;
        Objects.requireNonNull(m33);
        this.g = m33;
        this.a = new ArrayList();
        this.b = new Vector3d();
        this.c = new Timer();
        this.f = -1;
    }

    public void a(Object[] objectArray) {
        block6: {
            long l = (Long)objectArray[0];
            l = h ^ l;
            Iterator iterator = this.a.iterator();
            CallSite callSite = StringDecryptor.a("r", (long)-4265755388297303236L, (long)l);
            block2: while (iterator.hasNext()) {
                Vector3d vector3d = (Vector3d)iterator.next();
                this.g.F.a(new Object[]{vector3d});
                do {
                    CallSite callSite2 = callSite;
                    if (l > 0L) {
                        if (callSite2 == null) break block6;
                        callSite2 = callSite;
                    }
                    if (callSite2 != null) continue block2;
                } while (l <= 0L);
                break;
            }
            this.a.clear();
            this.d = null;
            this.e = null;
            this.f = -1;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = h ^ l;
        long l11 = l10 ^ 0x460B09F3687FL;
        long l12 = l10 ^ 0x2670C2188FFBL;
        long l13 = l10 ^ 0x772A1103EB18L;
        long l14 = l10 ^ 0x58E763599314L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l14;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2616902902651405103L, (long)l);
        CallSite callSite = StringDecryptor.a("r", (long)-2857387037106653272L, (long)l);
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l12;
        Vector3d vector3d = ((Vector3d)this.g.F.a(objectArray3)).set(this.g.E.d);
        this.b.set(0.0, 0.0, 0.0);
        StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{vector3d}, (long)-2670900075361383766L, (long)l);
        CallSite callSite2 = callSite;
        long l15 = System.nanoTime();
        while (System.nanoTime() - l15 < i) {
            Object[] objectArray4 = new Object[1];
            objectArray4[0] = l13;
            HitResult hitResult = this.g.E.a(objectArray4);
            CallSite callSite3 = callSite2;
            if (l >= 0L) {
                if (callSite3 != null) {
                    block12: {
                        try {
                            if (hitResult == null) break block12;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray5 = new Object[2];
                        objectArray5[1] = hitResult;
                        objectArray5[0] = l11;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-2712446004150570162L, (long)l);
                        if (l <= 0L || callSite2 != null) break;
                    }
                    Object[] objectArray6 = new Object[1];
                    objectArray6[0] = l14;
                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-2616902902651405103L, (long)l);
                }
                callSite3 = callSite2;
            }
            if (callSite3 != null) continue;
        }
        if (l <= 0L) return;
        if (StringDecryptor.a("r", (long)-2663053247717103170L, (long)l) != false) return;
        StringDecryptor.a("r", "LJRPMb", (long)-2702024574553578827L, (long)l);
    }

    private void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = h ^ l) ^ 0xD76E12AD526L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        this.a.add(((Vector3d)this.g.F.a(objectArray2)).set(this.g.E.d));
    }

    private void d(Object[] objectArray) {
        Vector3d vector3d = (Vector3d)objectArray[0];
        this.a.add(vector3d);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void e(Object[] objectArray) {
        long l = (Long)objectArray[0];
        HitResult hitResult = (HitResult)objectArray[1];
        long l10 = (l = h ^ l) ^ 0x139A8B802E4DL;
        CallSite callSite = StringDecryptor.a("r", (long)8786153757922235934L, (long)l);
        HitResult.Type type = hitResult.getType();
        HitResult.Type type2 = HitResult.Type.BLOCK;
        if (callSite != null) {
            block8: {
                try {
                    if (type != type2) break block8;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                this.d = (BlockHitResult)hitResult;
                Object[] objectArray2 = new Object[1];
                objectArray2[0] = l10;
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = hitResult.getLocation();
                objectArray3[0] = (Vector3d)this.g.F.a(objectArray2);
                this.a.add(t_.a(objectArray3));
                return;
            }
            type = hitResult.getType();
            type2 = HitResult.Type.ENTITY;
        }
        if (type != type2) return;
        this.e = ((EntityHitResult)hitResult).getEntity();
        Object[] objectArray4 = new Object[1];
        objectArray4[0] = l10;
        Object[] objectArray5 = new Object[2];
        objectArray5[1] = hitResult.getLocation();
        objectArray5[0] = (Vector3d)this.g.F.a(objectArray4);
        this.a.add(t_.a(objectArray5).add(0.0, this.e.getBbHeight() / 2.0f, 0.0));
    }

    /*
     * Enabled aggressive block sorting
     */
    static {
        long l = h ^ 0x2A5A24C821EBL;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = -1701309632794406521L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                i = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
    }
}

