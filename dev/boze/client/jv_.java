/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.api.internal.interfaces.IAutoMine;
import dev.boze.client.ModuleRegistry;
import dev.boze.client.StringDecryptor;
import dev.boze.client.gq_;
import dev.boze.client.lL;
import dev.boze.client.u9;
import java.util.function.BiPredicate;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;

public class jv_
implements IAutoMine {
    private static final long a = 29529848774461L;

    @Override
    public void setCanBreak(BiPredicate biPredicate) {
        lL.z = biPredicate;
    }

    @Override
    public void resetCanBreak() {
        lL.z = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean addTask(BlockPos var1_1, boolean var2_2, double var3_3) {
        long v0 = 0L;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object[] v5 = new Object[0];
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        long var11_7 = 0L;
        Object var13_8 = null;
        Object var14_9 = null;
        Object var15_10 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        v0 = var5_4 = jv_.a ^ 106092961266791L;
        var7_5 = v0 ^ 78082301794424L;
        var9_6 = v0 ^ 133881537704771L;
        var11_7 = v0 ^ 27636874377584L;
        var13_8 = ModuleRegistry.b();
        try {
            v1 = lL.x.m(new Object[0]);
            if (var13_8 == null) return v1;
        }
        catch (MatchException v2) {
            try {
                throw new RuntimeException(v2);
            }
            catch (MatchException v3) {
                try {
                    throw new RuntimeException(v3);
                }
                catch (MatchException v4) {
                    throw new RuntimeException(v4);
                }
            }
        }
        {
            if (v1 == false) return false;
            v5 = new Object[1];
            v5[0] = var9_6;
            // pseudo: if (StringDecryptor.a("\u00fd", (Object)lL.x, (Object)v5, (long)-8917752363743473567L, (long)var5_4) == false) goto lbl35
        }
lbl34:
        // 1 sources

        return false;
lbl35:
        // 1 sources

        v6 = new Object[4];
        v6[3] = var3_3;
        v6[2] = var2_2;
        v6[1] = var1_1;
        v6[0] = var11_7;
        var14_9 = u9.a(v6);
        v7 = new Object[6];
        v7[5] = true;
        v7[4] = Float.valueOf(0.0f);
        v7[3] = var7_5;
        v7[2] = 0;
        v7[1] = var14_9;
        v7[0] = var1_1;
        var15_10 = gq_.a(v7);
        StringDecryptor.a("\u00fd", (Object)lL.x, (Object)var15_10, (long)-8721207282934106711L, (long)var5_4);
        return var15_10.a(new Object[0]);
    }

    @Override
    public boolean addActiveTask(BlockPos blockPos, boolean bl, double d) {
        long l;
        long l10;
        long l11;
        block3: {
            boolean bl2;
            block2: {
                long l12 = l11 = a ^ 0x70EFBA0DF4D3L;
                l10 = l12 ^ 0x9B0BD5D71C4L;
                l = l12 ^ 0x5B3D3DE44A50L;
                String[] stringArray = ModuleRegistry.b();
                try {
                    bl2 = lL.x.m(new Object[0]);
                    if (stringArray == null) break block2;
                    if (bl2) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl2 = false;
            }
            return bl2;
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = d;
        objectArray[2] = bl;
        objectArray[1] = blockPos;
        objectArray[0] = l10;
        Direction direction = u9.a(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = direction;
        objectArray2[1] = l;
        objectArray2[0] = blockPos;
        return (boolean)StringDecryptor.a("\u00fd", (Object)lL.x, (Object)objectArray2, (long)-8215573208241013740L, (long)l11);
    }

    @Override
    public boolean addToQueue(BlockPos blockPos, boolean bl, double d) {
        long l;
        long l10;
        long l11;
        block3: {
            boolean bl2;
            block2: {
                long l12 = l11 = a ^ 0x6EF031E7974DL;
                l10 = l12 ^ 0x4773872EC83L;
                l = l12 ^ 0x17AF36B7125AL;
                String[] stringArray = ModuleRegistry.b();
                try {
                    bl2 = lL.x.m(new Object[0]);
                    if (stringArray == null) break block2;
                    if (bl2) break block3;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                bl2 = false;
            }
            return bl2;
        }
        Object[] objectArray = new Object[4];
        objectArray[3] = d;
        objectArray[2] = bl;
        objectArray[1] = blockPos;
        objectArray[0] = l;
        Direction direction = u9.a(objectArray);
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = direction;
        objectArray2[1] = l10;
        objectArray2[0] = blockPos;
        return (boolean)StringDecryptor.a("\u00fd", (Object)lL.x, (Object)objectArray2, (long)-1267245032537135938L, (long)l11);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public boolean canAddTask() {
        Object object;
        String[] stringArray;
        block7: {
            long l = a ^ 0x69551D62744FL;
            long l10 = l ^ 0x6467BB60C001L;
            stringArray = ModuleRegistry.b();
            try {
                object = lL.x.m(new Object[0]);
                if (stringArray == null) break block7;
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
                if (!object) return false;
            }
            Object[] objectArray = new Object[1];
            objectArray[0] = l10;
            object = StringDecryptor.a("\u00fd", (Object)lL.x, (Object)objectArray, (long)1123955232117887755L, (long)l);
        }
        try {
            if (stringArray == null) return object;
            if (!object) return false;
            return true;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    @Override
    public int getActiveTaskCount() {
        long l = a ^ 0x7940B4E36311L;
        return (int)StringDecryptor.a("\u00fd", (Object)lL.x, (Object)new Object[0], (long)1958946540088465437L, (long)l);
    }

    @Override
    public int getQueueSize() {
        long l = a ^ 0x7D582A650A0FL;
        long l10 = l ^ 0xB80EB04562AL;
        Object[] objectArray = new Object[1];
        objectArray[0] = l10;
        return (int)StringDecryptor.a("\u00fd", (Object)lL.x, (Object)objectArray, (long)8127147632590910579L, (long)l);
    }
}

