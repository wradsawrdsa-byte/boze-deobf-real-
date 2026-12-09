/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.StringDecryptor;
import dev.boze.client.cX;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.jT;
import dev.boze.client.nz_;
import dev.boze.client.pq_;
import java.lang.invoke.CallSite;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.shapes.VoxelShape;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class pv_
extends pq_ {
    private double c = 4.01389;

    public pv_(nz_ nz_2) {
        super(nz_2);
    }

    @Override
    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.c = 4.01389;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @Override
    public boolean b(Object[] objectArray) {
        gf_ gf_2 = (gf_)objectArray[0];
        long l = (Long)objectArray[1];
        long l10 = l ^ 0x7C793D41AD5L;
        if (this.a.y.a() == cX.ControlStrict) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = l10;
            objectArray2[0] = new jT(gf_2.g, -2.0f, true);
            gf_2.c(objectArray2);
        }
        return false;
    }

    @Override
    public void h(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.c = 4.01389;
    }
}

