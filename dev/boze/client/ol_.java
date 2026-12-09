/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.MinecraftAccess;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.d2;
import dev.boze.client.dN;
import dev.boze.client.dP;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.gH;
import dev.boze.client.jY;
import dev.boze.client.lK;
import dev.boze.client.oB;
import dev.boze.client.on_;
import dev.boze.client.sC;
import dev.boze.client.tD;
import dev.boze.client.tE;
import dev.boze.client.tr_;
import dev.boze.client.uE;
import dev.boze.client.uK;
import dev.boze.client.uy_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.EndCrystalItem;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class ol_
implements MinecraftAccess {
    private final lK a;
    private final tE b;
    private final on_[] c;
    public Vec3 d;
    public HitResult[] e = null;
    private static final long f = 116793370817935L;

    public ol_(lK lK2, long l) {
        this.a = lK2;
        this.b = new tE(lK2, 25);
        this.c = new on_[]{lK2.ab, lK2.H};
    }

    public Vec3 a(Object[] objectArray) {
        return this.d;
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    private void b(Object[] objectArray) {
        this.e = null;
        this.d = null;
    }

    public void c(Object[] objectArray) {
        long l = (Long)objectArray[0];
        f1 f12 = (f1)objectArray[1];
        long l10 = (l = f ^ l) ^ 0x6C2DDCB596BDL;
        on_[] on_Array = this.c;
        int n = on_Array.length;
        CallSite callSite = StringDecryptor.a("r", (long)-2048971798962009895L, (long)l);
        for (int i = 0; i < n; ++i) {
            on_ on_2 = on_Array[i];
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = f12;
            StringDecryptor.a("\u00fd", (Object)on_2, (Object)objectArray2, (long)-2231116553827850991L, (long)l);
            if (callSite == false) continue;
        }
    }

    public void d(Object[] objectArray) {
        f0 f02 = (f0)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = (l = f ^ l) ^ 0x2E20A04B22L;
        on_[] on_Array = this.c;
        int n = on_Array.length;
        CallSite callSite = StringDecryptor.a("r", (long)-3736611114495596691L, (long)l);
        for (int i = 0; i < n; ++i) {
            on_ on_2 = on_Array[i];
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = f02;
            StringDecryptor.a("\u00fd", (Object)on_2, (Object)objectArray2, (long)-3676753730730189410L, (long)l);
            if (callSite == false) continue;
        }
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
    private void e(Object[] objectArray) {
        long l;
        int n = (Integer)objectArray[0];
        HashSet hashSet = (HashSet)objectArray[1];
        BlockPos blockPos = (BlockPos)objectArray[2];
        ArrayList arrayList = (ArrayList)objectArray[3];
        int n10 = (Integer)objectArray[4];
        boolean bl = (Boolean)objectArray[5];
        sC sC2 = (sC)objectArray[6];
        int n11 = (Integer)objectArray[7];
        long l10 = l = ((long)n << 32 | (long)n10 << 48 >>> 32 | (long)n11 << 48 >>> 48) ^ f;
        long l11 = l10 ^ 0x7F0ABD86051L;
        long l12 = l10 ^ 0x22101589D8B6L;
        Direction[] directionArray = Direction.values();
        int n12 = directionArray.length;
        int n13 = 0;
        CallSite callSite = StringDecryptor.a("r", (long)-5683943180578588856L, (long)l);
        while (n13 < n12) {
            Direction direction = directionArray[n13];
            BlockPos blockPos2 = blockPos.relative(direction);
            CallSite callSite2 = callSite;
            if (n > 0) {
                if (callSite2 != false) {
                    block14: {
                        try {
                            Object[] objectArray2 = new Object[4];
                            objectArray2[3] = l11;
                            objectArray2[2] = bl;
                            objectArray2[1] = blockPos2;
                            objectArray2[0] = hashSet;
                            if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-5744621096657416681L, (long)l) == false) break block14;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray3 = new Object[4];
                        objectArray3[3] = (boolean)this.a.C.f.a();
                        objectArray3[2] = direction.getOpposite();
                        objectArray3[1] = l12;
                        objectArray3[0] = blockPos2;
                        boolean bl2 = sC2.l(objectArray3);
                        if (callSite == false) break block14;
                        if (!bl2) break block14;
                        bl2 = arrayList.add(direction);
                    }
                    ++n13;
                }
                callSite2 = callSite;
            }
            if (callSite2 != false) continue;
        }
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
    // removed duplicate method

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

