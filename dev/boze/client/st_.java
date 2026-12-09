/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.StringDecryptor;
import dev.boze.client.dY;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.kd_;
import dev.boze.client.rv_;
import dev.boze.client.s8;
import dev.boze.client.sB;
import dev.boze.client.s_;
import dev.boze.client.ss_;
import dev.boze.client.sv_;
import dev.boze.client.t3;
import dev.boze.client.tX;
import dev.boze.client.u1;
import dev.boze.client.va_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class st_
implements sB {
    public static final st_ a;
    private dY b = null;
    private double c;
    private int d;
    private static final long f;
    private static final Map i;

    public void a(Object[] objectArray) {
        ModeOption modeOption = (ModeOption)objectArray[0];
        rv_ rv_2 = (rv_)objectArray[1];
        IntOption intOption = (IntOption)objectArray[2];
        this.b = (dY)modeOption.a();
        this.c = rv_2.d(new Object[0]);
        this.d = intOption.a(new Object[0]);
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
    @Override
    public BlockHitResult b(Object[] objectArray) {
        hc_ hc_2;
        kd_ kd_2;
        ArrayList arrayList = (ArrayList)objectArray[0];
        long l = (Long)objectArray[1];
        CallSite callSite = StringDecryptor.a("r", (long)-7196235142094287131L, (long)l);
        if (this.b != dY.Angle) {
            return ss_.a(new Object[]{arrayList});
        }
        BlockHitResult blockHitResult = null;
        double d = Double.MAX_VALUE;
        try {
            kd_2 = kd_.x;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            try {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-7022480013502131445L, (long)l);
            }
            catch (IllegalArgumentException illegalArgumentException2) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)-7022480013502131445L, (long)l);
            }
        }
        {
            hc_2 = kd_2.O == null ? new hc_(st_.l.player) : kd_.x.O;
        }
        Iterator iterator = arrayList.iterator();
        while (iterator.hasNext()) {
            BlockHitResult blockHitResult2 = (BlockHitResult)iterator.next();
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = blockHitResult2.getLocation();
            objectArray2[0] = st_.l.player.getEyePosition();
            double d9 = hc_2.c(new Object[]{hd_.a(objectArray2)});
            try {
                if (!(d9 < d)) continue;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-7022480013502131445L, (long)l);
            }
            blockHitResult = blockHitResult2;
            d = d9;
        }
        return blockHitResult;
    }

    @Override
    public BlockHitResult c(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        Direction direction = (Direction)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = l ^ 0x77963E725484L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = new AABB(blockPos);
        objectArray2[2] = direction;
        objectArray2[1] = blockPos;
        objectArray2[0] = l10;
        return this.d(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public BlockHitResult d(Object[] objectArray) {
        Vec3 vec3;
        AABB aABB;
        long l;
        long l10;
        long l11;
        long l12;
        AABB aABB2;
        Direction direction;
        BlockPos blockPos;
        long l13;
        block17: {
            long l14;
            block16: {
                st_ st_2;
                l13 = (Long)objectArray[0];
                blockPos = (BlockPos)objectArray[1];
                direction = (Direction)objectArray[2];
                aABB2 = (AABB)objectArray[3];
                long l15 = l13 = f ^ l13;
                long l16 = l15 ^ 0x161D88D34AB3L;
                l12 = l15 ^ 0x7504D31E3A3L;
                l11 = l15 ^ 0x3A67BA62E0B7L;
                l14 = l15 ^ 0x2D6EE65D14C2L;
                l10 = l15 ^ 0xA50B4E4055EL;
                l = l15 ^ 0x768BCB700C4L;
                CallSite callSite = StringDecryptor.a("r", (long)1610590679182035134L, (long)l13);
                try {
                    st_2 = this;
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    try {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)1455894140270762420L, (long)l13);
                    }
                    catch (IllegalArgumentException illegalArgumentException2) {
                        throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)1455894140270762420L, (long)l13);
                    }
                }
                {
                    if (st_2.b != dY.Angle) break block16;
                }
                Object[] objectArray2 = new Object[4];
                objectArray2[3] = l16;
                objectArray2[2] = aABB2;
                objectArray2[1] = direction;
                objectArray2[0] = blockPos;
                return this.e(objectArray2);
            }
            Object[] objectArray3 = new Object[4];
            objectArray3[3] = this.c;
            objectArray3[2] = l14;
            objectArray3[1] = direction;
            objectArray3[0] = aABB2;
            aABB = u1.a(objectArray3);
            vec3 = s8.a(new Object[0]);
            Object[] objectArray4 = new Object[2];
            objectArray4[1] = aABB;
            objectArray4[0] = vec3;
            Object[] objectArray5 = new Object[5];
            objectArray5[4] = tX.a(objectArray4);
            objectArray5[3] = aABB;
            objectArray5[2] = direction;
            objectArray5[1] = blockPos;
            objectArray5[0] = l10;
            Vec3 vec32 = this.a(objectArray5);
            try {
                Object[] objectArray6 = new Object[4];
                objectArray6[3] = vec32;
                objectArray6[2] = direction;
                objectArray6[1] = l11;
                objectArray6[0] = blockPos;
                if (!this.m(objectArray6)) break block17;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)1455894140270762420L, (long)l13);
            }
            Object[] objectArray7 = new Object[2];
            objectArray7[1] = l;
            objectArray7[0] = blockPos;
            AABB aABB3 = u1.d(objectArray7);
            return new BlockHitResult(vec32, direction, blockPos, aABB3.contains(vec3));
        }
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = this.d;
        objectArray8[3] = l12;
        objectArray8[2] = this.c;
        objectArray8[1] = direction;
        objectArray8[0] = aABB2;
        Vec3[] vec3Array = this.a(objectArray8);
        Vec3 vec33 = null;
        double d = Double.MAX_VALUE;
        for (Vec3 vec34 : vec3Array) {
            Object[] objectArray9 = new Object[5];
            objectArray9[4] = vec34;
            objectArray9[3] = aABB;
            objectArray9[2] = direction;
            objectArray9[1] = blockPos;
            objectArray9[0] = l10;
            Vec3 vec35 = this.a(objectArray9);
            try {
                try {
                    Object[] objectArray10 = new Object[4];
                    objectArray10[3] = vec35;
                    objectArray10[2] = direction;
                    objectArray10[1] = l11;
                    objectArray10[0] = blockPos;
                    if (!this.m(objectArray10)) {
                        continue;
                    }
                }
                catch (IllegalArgumentException illegalArgumentException) {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)1455894140270762420L, (long)l13);
                }
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)1455894140270762420L, (long)l13);
            }
            double d9 = vec35.distanceTo(vec3);
            try {
                if (!(d9 < d)) continue;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)1455894140270762420L, (long)l13);
            }
            vec33 = vec35;
            d = d9;
        }
        if (vec33 != null) {
            Object[] objectArray11 = new Object[2];
            objectArray11[1] = l;
            objectArray11[0] = blockPos;
            AABB aABB4 = u1.d(objectArray11);
            return new BlockHitResult(vec33, direction, blockPos, aABB4.contains(vec3));
        }
        return null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private BlockHitResult e(Object[] objectArray) {
        hc_ hc_2;
        hc_ hc_3;
        BlockPos blockPos = (BlockPos)objectArray[0];
        Direction direction = (Direction)objectArray[1];
        AABB aABB = (AABB)objectArray[2];
        long l = (Long)objectArray[3];
        long l10 = l = f ^ l;
        long l11 = l10 ^ 0x6A56ADA16484L;
        long l12 = l10 ^ 0x57615AF26790L;
        long l13 = l10 ^ 0x406806CD93E5L;
        long l14 = l10 ^ 0x675654748279L;
        long l15 = l10 ^ 0x6A6E5C2787E3L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = this.c;
        objectArray2[2] = l13;
        objectArray2[1] = direction;
        objectArray2[0] = aABB;
        AABB aABB2 = u1.a(objectArray2);
        Vec3 vec3 = s8.a(new Object[0]);
        CallSite callSite = StringDecryptor.a("r", (long)-7962756981991420007L, (long)l);
        try {
            hc_3 = kd_.x.O;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            try {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-7848915401223577965L, (long)l);
            }
            catch (IllegalArgumentException illegalArgumentException2) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)-7848915401223577965L, (long)l);
            }
        }
        {
            hc_2 = hc_3 != null ? kd_.x.O : new hc_(st_.l.player);
        }
        Object[] objectArray3 = new Object[5];
        objectArray3[4] = this.d;
        objectArray3[3] = l11;
        objectArray3[2] = this.c;
        objectArray3[1] = direction;
        objectArray3[0] = aABB;
        Vec3[] vec3Array = this.a(objectArray3);
        Vec3 vec32 = null;
        double d = Double.MAX_VALUE;
        for (Vec3 vec33 : vec3Array) {
            Direction direction2;
            BlockPos blockPos2;
            st_ st_2;
            Object[] objectArray4 = new Object[5];
            objectArray4[4] = vec33;
            objectArray4[3] = aABB2;
            objectArray4[2] = direction;
            objectArray4[1] = blockPos;
            objectArray4[0] = l14;
            Vec3 vec34 = this.a(objectArray4);
            try {
                st_2 = this;
                blockPos2 = blockPos;
                direction2 = direction;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-7848915401223577965L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException3) {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException3, (long)-7848915401223577965L, (long)l);
                }
            }
            {
                Object[] objectArray5 = new Object[4];
                objectArray5[3] = vec34;
                objectArray5[2] = direction2;
                objectArray5[1] = l12;
                objectArray5[0] = blockPos2;
                if (!st_2.m(objectArray5)) continue;
            }
            Object[] objectArray6 = new Object[2];
            objectArray6[1] = vec34;
            objectArray6[0] = vec3;
            double d9 = hc_2.c(new Object[]{hd_.a(objectArray6)});
            try {
                if (!(d9 < d)) continue;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)-7848915401223577965L, (long)l);
            }
            d = d9;
            vec32 = vec34;
        }
        Object[] objectArray7 = new Object[2];
        objectArray7[1] = aABB2;
        objectArray7[0] = vec3;
        Vec3 vec35 = tX.a(objectArray7);
        AABB aABB3 = aABB2;
        Direction direction3 = direction;
        BlockPos blockPos3 = blockPos;
        Object[] objectArray8 = new Object[5];
        objectArray8[4] = vec35;
        objectArray8[3] = aABB3;
        objectArray8[2] = direction3;
        objectArray8[1] = blockPos3;
        objectArray8[0] = l14;
        Vec3 vec36 = this.a(objectArray8);
        Object[] objectArray9 = new Object[4];
        objectArray9[3] = vec36;
        objectArray9[2] = direction;
        objectArray9[1] = l12;
        objectArray9[0] = blockPos;
        if (this.m(objectArray9)) {
            Object[] objectArray10 = new Object[2];
            objectArray10[1] = vec36;
            objectArray10[0] = vec3;
            Object[] objectArray11 = new Object[]{hd_.a(objectArray10)};
            double d10 = hc_2.c(objectArray11);
            if (d10 < d) {
                vec32 = vec36;
            }
        }
        if (vec32 != null) {
            Object[] objectArray12 = new Object[2];
            objectArray12[1] = l15;
            objectArray12[0] = blockPos;
            AABB aABB4 = u1.d(objectArray12);
            return new BlockHitResult(vec32, direction, blockPos, aABB4.contains(vec3));
        }
        return null;
    }

    @Override
    public boolean l(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        Direction direction = (Direction)objectArray[2];
        ((Boolean)objectArray[3]).booleanValue();
        long l10 = l ^ 0L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = true;
        objectArray2[2] = direction;
        objectArray2[1] = l10;
        objectArray2[0] = blockPos;
        return sv_.a.l(objectArray2);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean m(Object[] objectArray) {
        BlockHitResult blockHitResult;
        Direction direction;
        long l;
        block14: {
            CallSite callSite;
            BlockHitResult blockHitResult2;
            BlockPos blockPos;
            block12: {
                block13: {
                    blockPos = (BlockPos)objectArray[0];
                    l = (Long)objectArray[1];
                    direction = (Direction)objectArray[2];
                    Vec3 vec3 = (Vec3)objectArray[3];
                    long l10 = l = f ^ l;
                    long l11 = l10 ^ 0x5425A792E52L;
                    long l12 = l10 ^ 0x3FC238DAD976L;
                    Object[] objectArray2 = new Object[1];
                    objectArray2[0] = l11;
                    Object[] objectArray3 = new Object[2];
                    objectArray3[1] = vec3;
                    objectArray3[0] = st_.l.player.getEyePosition();
                    Object[] objectArray4 = new Object[4];
                    objectArray4[3] = true;
                    objectArray4[2] = hd_.a(objectArray3);
                    objectArray4[1] = l12;
                    objectArray4[0] = (double)StringDecryptor.a("r", (Object)objectArray2, (long)4290137260579900361L, (long)l);
                    blockHitResult2 = va_.b(objectArray4);
                    callSite = StringDecryptor.a("r", (long)4304830587546184057L, (long)l);
                    try {
                        blockHitResult = blockHitResult2;
                        if (callSite == false) break block12;
                    }
                    catch (IllegalArgumentException illegalArgumentException) {
                        try {
                            throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)4113793605771490455L, (long)l);
                        }
                        catch (IllegalArgumentException illegalArgumentException2) {
                            throw StringDecryptor.a("r", (Object)illegalArgumentException2, (long)4113793605771490455L, (long)l);
                        }
                    }
                    {
                        if (blockHitResult.getType() != HitResult.Type.MISS) break block13;
                        return false;
                    }
                }
                blockHitResult = blockHitResult2;
            }
            try {
                if (callSite == false) break block14;
            }
            catch (IllegalArgumentException illegalArgumentException) {
                try {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)4113793605771490455L, (long)l);
                }
                catch (IllegalArgumentException illegalArgumentException3) {
                    throw StringDecryptor.a("r", (Object)illegalArgumentException3, (long)4113793605771490455L, (long)l);
                }
            }
            {
                if (!blockHitResult.getBlockPos().equals(blockPos)) return false;
            }
            blockHitResult = blockHitResult2;
        }
        try {
            if (blockHitResult.getDirection() != direction) return false;
            return true;
        }
        catch (IllegalArgumentException illegalArgumentException) {
            throw StringDecryptor.a("r", (Object)illegalArgumentException, (long)4113793605771490455L, (long)l);
        }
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
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        f = 135357643607444L;
        long l = f ^ 0x7485FF7B01EEL;
        i = new HashMap(13);
        st_.b((boolean)true);
        a = new st_();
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

