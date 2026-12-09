/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.RotationManager;
import dev.boze.client.StringDecryptor;
import dev.boze.client.TravelEvent;
import dev.boze.client.c1;
import dev.boze.client.fV;
import dev.boze.client.gF;
import dev.boze.client.gc_;
import dev.boze.client.gf_;
import dev.boze.client.hb_;
import dev.boze.client.jT;
import dev.boze.client.nA;
import dev.boze.client.pA;
import dev.boze.client.s_;
import dev.boze.client.uZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.decoration.ArmorStand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.WebBlock;

public class pD
extends pA {
    private float b;
    private float c;
    private float d;
    private boolean e = true;
    private float f = -420.0f;
    private static final Map i = new HashMap(13);

    public pD(nA nA2) {
        super(nA2);
    }

    @Override
    public void a(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.b = 0.0f;
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = true;
        this.f = -420.0f;
    }

    @Override
    public void b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l ^ 0x3EF1CED5EA3BL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = this.a;
        objectArray2[0] = l10;
        uZ.b(objectArray2);
    }

    @Override
    public void c(Object[] objectArray) {
        gc_ gc_2 = (gc_)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public void d(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var2_3 = null;
        long var3_2 = 0L;
        long var5_4 = 0L;
        Object var7_5 = null;
        Object var8_7 = null;
        Object var9_8 = null;
        block37: {
            block39: {
                block36: {
                    block30: {
                        block31: {
                            var3_2 = (Long)var1_1[0];
                            var2_3 = (gf_)var1_1[1];
                            var5_4 = var3_2 ^ 55322727138444L;
                            var7_5 = StringDecryptor.a("r", (long)8323387219902984600L, (long)var3_2);
                            try {
                                cfr_temp_0 = this.a.S.a(new Object[0]) - 0.0;
                                v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                if (var7_5 != null) break block30;
                                if (v0 <= 0) break block31;
                            }
                            catch (ArrayIndexOutOfBoundsException v1) {
                                throw StringDecryptor.a("r", (Object)v1, (long)8313016064156278645L, (long)var3_2);
                            }
                            for (Entity var9_8 : pD.l.level.entitiesForRendering()) {
                                block35: {
                                    block34: {
                                        block33: {
                                            block32: {
                                                v2 = var9_8;
                                                v3 = var7_5;
                                                if (var3_2 < 0L) { /* pseudo: GOTO lbl34 */ }
                                                if (v3 != null) break block32;
                                                {
                                                    if (true) { // pseudo catch (ArrayIndexOutOfBoundsException v4)
                                                        throw StringDecryptor.a("r", (Object)v4, (long)8313016064156278645L, (long)var3_2);
                                                    }
                                                }
                                                // pseudo: try [egrp 2[TRYBLOCK] [4 : 130->152)] {
                                                {
lbl25:
                                                    // 1 sources

                                                    if (!(v2 instanceof LivingEntity)) continue;
                                                }
lbl27:
                                                // 1 sources

                                                if (true) { // pseudo catch (ArrayIndexOutOfBoundsException v5)
                                                    throw StringDecryptor.a("r", (Object)v5, (long)8313016064156278645L, (long)var3_2);
                                                }
                                                v2 = var9_8;
                                            }
                                            if (var3_2 < 0L) break block33;
                                            v3 = var7_5;
lbl34:
                                            // 2 sources

                                            if (v3 != null) break block33;
                                            {
                                                if (true) { // pseudo catch (ArrayIndexOutOfBoundsException v6)
                                                    throw StringDecryptor.a("r", (Object)v6, (long)8313016064156278645L, (long)var3_2);
                                                }
                                            }
                                            try {
                                                if (v2 == pD.l.player) continue;
                                                v2 = var9_8;
                                            }
                                            catch (ArrayIndexOutOfBoundsException v7) {
                                                throw StringDecryptor.a("r", (Object)v7, (long)8313016064156278645L, (long)var3_2);
                                            }
                                        }
                                        v8 = v2 instanceof ArmorStand;
                                        v9 = var7_5;
                                        if (var3_2 < 0L) { /* pseudo: GOTO lbl63 */ }
                                        if (v9 != null) break block34;
                                        {
                                            if (true) { // pseudo catch (ArrayIndexOutOfBoundsException v10)
                                                throw StringDecryptor.a("r", (Object)v10, (long)8313016064156278645L, (long)var3_2);
                                            }
                                        }
                                        try {
                                            if (v8 != 0) continue;
                                            v8 = var9_8 instanceof Player;
                                        }
                                        catch (ArrayIndexOutOfBoundsException v11) {
                                            throw StringDecryptor.a("r", (Object)v11, (long)8313016064156278645L, (long)var3_2);
                                        }
                                    }
                                    if (var3_2 < 0L) break block35;
                                    v9 = var7_5;
lbl63:
                                    // 2 sources

                                    if (v9 != null) break block35;
                                    {
                                        if (true) { // pseudo catch (ArrayIndexOutOfBoundsException v12)
                                            throw StringDecryptor.a("r", (Object)v12, (long)8313016064156278645L, (long)var3_2);
                                        }
                                    }
                                    try {
                                        if (v8 != 0) continue;
                                        cfr_temp_1 = (double)var9_8.distanceTo(pD.l.player) - 1.5;
                                        v8 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                                    }
                                    catch (ArrayIndexOutOfBoundsException v13) {
                                        throw StringDecryptor.a("r", (Object)v13, (long)8313016064156278645L, (long)var3_2);
                                    }
                                }
                                try {
                                    if (v8 > 0) continue;
                                    pD.l.player.setDeltaMovement(pD.l.player.getDeltaMovement().x * (1.0 + this.a.S.a(new Object[0])), pD.l.player.getDeltaMovement().y, pD.l.player.getDeltaMovement().z * (1.0 + this.a.S.a(new Object[0])));
                                    return;
                                }
                                catch (ArrayIndexOutOfBoundsException v14) {
                                    throw StringDecryptor.a("r", (Object)v14, (long)8313016064156278645L, (long)var3_2);
                                }
                            }
                        }
                        if (var3_2 <= 0L) break block37;
                        cfr_temp_2 = this.f - -420.0f;
                        v0 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                    }
                    if (var7_5 != null) break block36;
                    {
                        if (true) { // pseudo catch (ArrayIndexOutOfBoundsException v15)
                            throw StringDecryptor.a("r", (Object)v15, (long)8313016064156278645L, (long)var3_2);
                        }
                    }
                    if (v0 == false) break block37;
                    try {
                        block40: {
                            if (var3_2 < 0L) break block39;
                            break block40;
                            if (true) { // pseudo catch (ArrayIndexOutOfBoundsException v16)
                                throw StringDecryptor.a("r", (Object)v16, (long)8313016064156278645L, (long)var3_2);
                            }
                        }
                        v0 = (double)pD.l.player.isShiftKeyDown();
                    }
                    catch (ArrayIndexOutOfBoundsException v17) {
                        throw StringDecryptor.a("r", (Object)v17, (long)8313016064156278645L, (long)var3_2);
                    }
                }
                if (v0 != false) break block37;
                try {
                    pD.l.player.setSprinting(true);
                }
                catch (ArrayIndexOutOfBoundsException var8_7) {
                    // empty catch block
                }
            }
            v18 = new Object[2];
            v18[1] = var5_4;
            v18[0] = new jT(this.f, pD.l.player.getXRot());
            var2_3.c(v18);
        }
    }

    @Override
    public void e(Object[] objectArray) {
        fV fV2 = (fV)objectArray[0];
    }

    @Override
    public void g(Object[] objectArray) {
        hb_ hb_2 = (hb_)objectArray[0];
        ((Long)objectArray[1]).longValue();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void f(Object[] objectArray) {
        long l = (Long)objectArray[0];
        TravelEvent travelEvent = (TravelEvent)objectArray[1];
        long l10 = l;
        long l11 = l10 ^ 0x4221757E1CEL;
        long l12 = l10 ^ 0x3E7C959C45E4L;
        CallSite callSite = StringDecryptor.a("r", (long)-8117529437885035198L, (long)l);
        if (pD.l.player.isShiftKeyDown()) {
            return;
        }
        if (!this.a.E.a().booleanValue() && (pD.l.player.isInWater() || pD.l.player.isUnderWater() || pD.l.player.isInLava())) {
            return;
        }
        if (!this.a.F.a().booleanValue()) {
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = WebBlock.class;
            objectArray2[0] = l12;
            if (s_.o(objectArray2)) {
                return;
            }
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l11;
        if (StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8098959855196787135L, (long)l) != false) {
            return;
        }
        if (travelEvent.a(new Object[0])) {
            this.f = -420.0f;
            return;
        }
        this.f = pD.l.player.getYRot();
        if (this.b == 0.0f && this.c == 0.0f) {
            this.f = -420.0f;
            return;
        }
        if (this.b != 0.0f) {
            if (this.c >= 1.0f) {
                this.f += (float)(this.b > 0.0f ? -45 : 45);
            } else if (this.c <= -1.0f) {
                this.f += (float)(this.b > 0.0f ? 45 : -45);
            }
            if (this.b < 0.0f) {
                this.f += 180.0f;
            }
        } else if (this.c != 0.0f) {
            if (this.c >= 1.0f) {
                this.f += -90.0f;
            } else if (this.c <= 1.0f) {
                this.f += 90.0f;
            }
        }
        if (this.d > 0.0f) {
            this.f += 45.0f;
        } else if (this.d < 0.0f) {
            this.f -= 45.0f;
        }
        this.f %= 360.0f;
        try {
            pD.l.player.setSprinting(true);
        }
        catch (Exception exception) {
            // empty catch block
        }
        travelEvent.d = this.f;
        travelEvent.b(new Object[]{true});
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void h(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object[] v18 = new Object[0];
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object[] v31 = new Object[0];
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object v44 = null;
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object v54 = null;
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object v59 = null;
        Object v6 = null;
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object v63 = null;
        Object v64 = null;
        Object v65 = null;
        Object v66 = null;
        Object v67 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var11_7 = null;
        Object var12_8 = null;
        long var2_3 = 0L;
        Object var4_2 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        long var9_6 = 0L;
        block145: {
            block146: {
                block143: {
                    block144: {
                        block141: {
                            block142: {
                                block140: {
                                    block139: {
                                        block138: {
                                            block137: {
                                                block136: {
                                                    block134: {
                                                        block135: {
                                                            block133: {
                                                                block148: {
                                                                    block131: {
                                                                        block132: {
                                                                            block147: {
                                                                                block129: {
                                                                                    block130: {
                                                                                        block128: {
                                                                                            block126: {
                                                                                                block127: {
                                                                                                    block122: {
                                                                                                        block123: {
                                                                                                            block125: {
                                                                                                                block124: {
                                                                                                                    block121: {
                                                                                                                        block120: {
                                                                                                                            var4_2 = (gF)var1_1[0];
                                                                                                                            var2_3 = (Long)var1_1[1];
                                                                                                                            v0 = var2_3;
                                                                                                                            var5_4 = v0 ^ 8142337129493L;
                                                                                                                            var7_5 = v0 ^ 125948444800498L;
                                                                                                                            var9_6 = v0 ^ 67316294817855L;
                                                                                                                            var11_7 = StringDecryptor.a("r", (long)-3277566398672580455L, (long)var2_3);
                                                                                                                            try {
                                                                                                                                v1 /* !! */  = RotationManager.a.a(new Object[0]);
                                                                                                                                if (var11_7 != null) break block120;
                                                                                                                                if (v1 /* !! */ ) {
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            catch (ArrayIndexOutOfBoundsException v2) {
                                                                                                                                throw StringDecryptor.a("r", (Object)v2, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                            }
                                                                                                                            v1 /* !! */  = pD.l.player.isShiftKeyDown();
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            v3 = var11_7;
                                                                                                                            if (var2_3 > 0L) {
                                                                                                                                if (v3 != null) break block121;
                                                                                                                                if (v1 /* !! */ ) {
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            // pseudo: GOTO lbl34
                                                                                                                        }
                                                                                                                        catch (ArrayIndexOutOfBoundsException v4) {
                                                                                                                            throw StringDecryptor.a("r", (Object)v4, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                        }
                                                                                                                        v1 /* !! */  = this.a.E.a();
                                                                                                                    }
                                                                                                                    try {
                                                                                                                        v3 = var11_7;
lbl34:
                                                                                                                        // 2 sources

                                                                                                                        if (v3 != null) break block122;
                                                                                                                    }
                                                                                                                    catch (ArrayIndexOutOfBoundsException v5) {
                                                                                                                        try {
                                                                                                                            throw StringDecryptor.a("r", (Object)v5, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                        }
                                                                                                                        catch (ArrayIndexOutOfBoundsException v6) {
                                                                                                                            try {
                                                                                                                                throw StringDecryptor.a("r", (Object)v6, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                            }
                                                                                                                            catch (ArrayIndexOutOfBoundsException v7) {
                                                                                                                                try {
                                                                                                                                    throw StringDecryptor.a("r", (Object)v7, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                                }
                                                                                                                                catch (ArrayIndexOutOfBoundsException v8) {
                                                                                                                                    throw StringDecryptor.a("r", (Object)v8, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                    {
                                                                                                                        if (v1 /* !! */ ) break block123;
                                                                                                                        v1 /* !! */  = pD.l.player.isInWater();
                                                                                                                        v9 = var11_7;
                                                                                                                        if (var2_3 < 0L) { /* pseudo: GOTO lbl57 */ }
                                                                                                                        if (v9 != null) break block124;
                                                                                                                    }
                                                                                                                    if (v1 /* !! */  != false) return;
                                                                                                                    v1 /* !! */  = pD.l.player.isUnderWater();
                                                                                                                }
                                                                                                                try {
                                                                                                                    v9 = var11_7;
lbl57:
                                                                                                                    // 2 sources

                                                                                                                    if (var2_3 >= 0L) {
                                                                                                                        if (v9 != null) break block125;
                                                                                                                    }
                                                                                                                    // pseudo: GOTO lbl71
                                                                                                                }
                                                                                                                catch (ArrayIndexOutOfBoundsException v10) {
                                                                                                                    try {
                                                                                                                        throw StringDecryptor.a("r", (Object)v10, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                    }
                                                                                                                    catch (ArrayIndexOutOfBoundsException v11) {
                                                                                                                        throw StringDecryptor.a("r", (Object)v11, (long)-3288500487327039884L, (long)var2_3);
                                                                                                                    }
                                                                                                                }
                                                                                                                {
                                                                                                                    if (v1 /* !! */  != false) return;
                                                                                                                }
                                                                                                                v1 /* !! */  = pD.l.player.isInLava();
                                                                                                            }
                                                                                                            try {
                                                                                                                v9 = var11_7;
lbl71:
                                                                                                                // 2 sources

                                                                                                                if (var2_3 >= 0L) {
                                                                                                                    if (v9 != null) break block122;
                                                                                                                    if (v1 /* !! */ ) {
                                                                                                                        return;
                                                                                                                    }
                                                                                                                }
                                                                                                                // pseudo: GOTO lbl84
                                                                                                            }
                                                                                                            catch (ArrayIndexOutOfBoundsException v12) {
                                                                                                                throw StringDecryptor.a("r", (Object)v12, (long)-3288500487327039884L, (long)var2_3);
                                                                                                            }
                                                                                                        }
                                                                                                        v1 /* !! */  = this.a.F.a();
                                                                                                    }
                                                                                                    try {
                                                                                                        v9 = var11_7;
lbl84:
                                                                                                        // 2 sources

                                                                                                        if (v9 != null) break block126;
                                                                                                    }
                                                                                                    catch (ArrayIndexOutOfBoundsException v13) {
                                                                                                        try {
                                                                                                            throw StringDecryptor.a("r", (Object)v13, (long)-3288500487327039884L, (long)var2_3);
                                                                                                        }
                                                                                                        catch (ArrayIndexOutOfBoundsException v14) {
                                                                                                            try {
                                                                                                                throw StringDecryptor.a("r", (Object)v14, (long)-3288500487327039884L, (long)var2_3);
                                                                                                            }
                                                                                                            catch (ArrayIndexOutOfBoundsException v15) {
                                                                                                                throw StringDecryptor.a("r", (Object)v15, (long)-3288500487327039884L, (long)var2_3);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                    {
                                                                                                        if (v1 /* !! */ ) break block127;
                                                                                                        v16 = new Object[2];
                                                                                                        v16[1] = WebBlock.class;
                                                                                                        v16[0] = var9_6;
                                                                                                        v1 /* !! */  = s_.o(v16);
                                                                                                        // pseudo: if (var11_7 != null) goto lbl_1000
                                                                                                    }
lbl_1000:
                                                                                                    // 1 sources

                                                                                                    {
                                                                                                        if (v1 /* !! */ ) {
                                                                                                            return;
                                                                                                        } else {
                                                                                                            // pseudo: GOTO lbl104
                                                                                                        }
                                                                                                    }
lbl_1000:
                                                                                                    // 1 sources

                                                                                                    {
                                                                                                        break block126;
                                                                                                    }
                                                                                                }
                                                                                                try {
                                                                                                    v17 = this;
                                                                                                    if (var2_3 <= 0L || var11_7 != null) break block128;
                                                                                                    v18 = new Object[1];
                                                                                                    v18[0] = var5_4;
                                                                                                    v1 /* !! */  = StringDecryptor.a("\u00fd", (Object)v17, (Object)v18, (long)-3296153692749433958L, (long)var2_3);
                                                                                                }
                                                                                                catch (ArrayIndexOutOfBoundsException v19) {
                                                                                                    throw StringDecryptor.a("r", (Object)v19, (long)-3288500487327039884L, (long)var2_3);
                                                                                                }
                                                                                            }
                                                                                            if (v1 /* !! */ ) {
                                                                                                return;
                                                                                            }
                                                                                            v17 = this;
                                                                                        }
                                                                                        try {
                                                                                            v20 = var4_2.b;
                                                                                            if (var2_3 <= 0L || var11_7 != null) break block129;
                                                                                        }
                                                                                        catch (ArrayIndexOutOfBoundsException v21) {
                                                                                            try {
                                                                                                throw StringDecryptor.a("r", (Object)v21, (long)-3288500487327039884L, (long)var2_3);
                                                                                            }
                                                                                            catch (ArrayIndexOutOfBoundsException v22) {
                                                                                                throw StringDecryptor.a("r", (Object)v22, (long)-3288500487327039884L, (long)var2_3);
                                                                                            }
                                                                                        }
                                                                                        {
                                                                                            if (!v20) break block130;
                                                                                        }
                                                                                        v23 = 1.0f;
                                                                                        break block147;
                                                                                    }
                                                                                    v20 = var4_2.c;
                                                                                }
                                                                                try {
                                                                                    v23 = v20 != false ? -1.0f : 0.0f;
                                                                                }
                                                                                catch (ArrayIndexOutOfBoundsException v24) {
                                                                                    throw StringDecryptor.a("r", (Object)v24, (long)-3288500487327039884L, (long)var2_3);
                                                                                }
                                                                            }
                                                                            try {
                                                                                v17.b = v23;
                                                                                v25 = this;
                                                                                v26 = var4_2.d;
                                                                                if (var2_3 <= 0L || var11_7 != null) break block131;
                                                                            }
                                                                            catch (ArrayIndexOutOfBoundsException v27) {
                                                                                try {
                                                                                    throw StringDecryptor.a("r", (Object)v27, (long)-3288500487327039884L, (long)var2_3);
                                                                                }
                                                                                catch (ArrayIndexOutOfBoundsException v28) {
                                                                                    throw StringDecryptor.a("r", (Object)v28, (long)-3288500487327039884L, (long)var2_3);
                                                                                }
                                                                            }
                                                                            {
                                                                                if (!v26) break block132;
                                                                            }
                                                                            v29 = 1.0f;
                                                                            break block148;
                                                                        }
                                                                        v26 = var4_2.e;
                                                                    }
                                                                    try {
                                                                        v29 = v26 != false ? -1.0f : 0.0f;
                                                                    }
                                                                    catch (ArrayIndexOutOfBoundsException v30) {
                                                                        throw StringDecryptor.a("r", (Object)v30, (long)-3288500487327039884L, (long)var2_3);
                                                                    }
                                                                }
                                                                try {
                                                                    v25.c = v29;
                                                                    v31 = new Object[1];
                                                                    v31[0] = var7_5;
                                                                    v32 = var4_2.a(v31);
                                                                    v33 = var11_7;
                                                                    if (var2_3 > 0L) {
                                                                        if (v33 != null) break block133;
                                                                    }
                                                                    // pseudo: GOTO lbl185
                                                                }
                                                                catch (ArrayIndexOutOfBoundsException v34) {
                                                                    try {
                                                                        throw StringDecryptor.a("r", (Object)v34, (long)-3288500487327039884L, (long)var2_3);
                                                                    }
                                                                    catch (ArrayIndexOutOfBoundsException v35) {
                                                                        throw StringDecryptor.a("r", (Object)v35, (long)-3288500487327039884L, (long)var2_3);
                                                                    }
                                                                }
                                                                {
                                                                    if (!v32) { /* pseudo: GOTO lbl337 */ }
                                                                }
                                                                var4_2.a(new Object[0]);
                                                                var4_2.b = true;
                                                                v32 = this.a.Q.a();
                                                            }
                                                            try {
                                                                v33 = var11_7;
lbl185:
                                                                // 2 sources

                                                                if (v33 != null) break block134;
                                                            }
                                                            catch (ArrayIndexOutOfBoundsException v36) {
                                                                try {
                                                                    throw StringDecryptor.a("r", (Object)v36, (long)-3288500487327039884L, (long)var2_3);
                                                                }
                                                                catch (ArrayIndexOutOfBoundsException v37) {
                                                                    try {
                                                                        throw StringDecryptor.a("r", (Object)v37, (long)-3288500487327039884L, (long)var2_3);
                                                                    }
                                                                    catch (ArrayIndexOutOfBoundsException v38) {
                                                                        try {
                                                                            throw StringDecryptor.a("r", (Object)v38, (long)-3288500487327039884L, (long)var2_3);
                                                                        }
                                                                        catch (ArrayIndexOutOfBoundsException v39) {
                                                                            throw StringDecryptor.a("r", (Object)v39, (long)-3288500487327039884L, (long)var2_3);
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            {
                                                                if (v32) break block135;
                                                                v32 = pD.l.player.onGround();
                                                                v40 = var11_7;
                                                                if (var2_3 <= 0L) { /* pseudo: GOTO lbl210 */ }
                                                                if (v40 != null) break block134;
                                                            }
                                                            if (v32) {
                                                                var4_2.f = true;
                                                            }
                                                        }
                                                        v32 = (cfr_temp_0 = this.b - 0.0f) == 0.0f ? 0 : (cfr_temp_0 > 0.0f ? 1 : -1);
                                                    }
                                                    try {
                                                        v40 = var11_7;
lbl210:
                                                        // 2 sources

                                                        if (var2_3 >= 0L) {
                                                            if (v40 != null) break block136;
                                                        }
                                                        // pseudo: GOTO lbl225
                                                    }
                                                    catch (ArrayIndexOutOfBoundsException v41) {
                                                        try {
                                                            throw StringDecryptor.a("r", (Object)v41, (long)-3288500487327039884L, (long)var2_3);
                                                        }
                                                        catch (ArrayIndexOutOfBoundsException v42) {
                                                            throw StringDecryptor.a("r", (Object)v42, (long)-3288500487327039884L, (long)var2_3);
                                                        }
                                                    }
                                                    {
                                                        if (!v32) break block137;
                                                    }
                                                    cfr_temp_1 = this.c - 0.0f;
                                                    v32 = cfr_temp_1 == 0.0f ? 0 : (cfr_temp_1 > 0.0f ? 1 : -1);
                                                }
                                                try {
                                                    v40 = var11_7;
lbl225:
                                                    // 2 sources

                                                    if (v40 != null) break block138;
                                                    if (!v32) break block137;
                                                }
                                                catch (ArrayIndexOutOfBoundsException v43) {
                                                    throw StringDecryptor.a("r", (Object)v43, (long)-3288500487327039884L, (long)var2_3);
                                                }
                                                v32 = true;
                                                break block138;
                                            }
                                            v32 = false;
                                        }
                                        var12_8 = v32;
                                        try {
                                            if (var2_3 > 0L && var12_8) {
                                            }
                                            // pseudo: GOTO lbl_1000
                                        }
                                        catch (ArrayIndexOutOfBoundsException v44) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)v44, (long)-3288500487327039884L, (long)var2_3);
                                            }
                                            catch (ArrayIndexOutOfBoundsException v45) {
                                                try {
                                                    throw StringDecryptor.a("r", (Object)v45, (long)-3288500487327039884L, (long)var2_3);
                                                }
                                                catch (ArrayIndexOutOfBoundsException v46) {
                                                    try {
                                                        throw StringDecryptor.a("r", (Object)v46, (long)-3288500487327039884L, (long)var2_3);
                                                    }
                                                    catch (ArrayIndexOutOfBoundsException v47) {
                                                        try {
                                                            throw StringDecryptor.a("r", (Object)v47, (long)-3288500487327039884L, (long)var2_3);
                                                        }
                                                        catch (ArrayIndexOutOfBoundsException v48) {
                                                            throw StringDecryptor.a("r", (Object)v48, (long)-3288500487327039884L, (long)var2_3);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        {
                                            v49 = this.a.R.a();
                                            v50 = c1.Off;
                                            if (var2_3 <= 0L || var11_7 != null) break block139;
                                            if (v49 == v50) { /* pseudo: GOTO lbl_1000 */ }
                                        }
                                        this.d = this.c;
                                        break block142;
lbl_1000:
                                        // 2 sources

                                        {
                                            v51 = this;
                                            if (var11_7 != null) break block140;
                                        }
                                        v49 = v51.a.R.a();
                                        v50 = c1.Full;
                                    }
                                    try {
                                        if (v49 == v50) {
                                        }
                                        // pseudo: GOTO lbl296
                                    }
                                    catch (ArrayIndexOutOfBoundsException v52) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)v52, (long)-3288500487327039884L, (long)var2_3);
                                        }
                                        catch (ArrayIndexOutOfBoundsException v53) {
                                            throw StringDecryptor.a("r", (Object)v53, (long)-3288500487327039884L, (long)var2_3);
                                        }
                                    }
                                    {
                                        v54 = this;
                                        v55 = this.e != false ? 1.0f : -1.0f;
                                    }
                                    try {
                                        v54.d = v55;
                                        v56 = var4_2;
                                        if (var2_3 <= 0L || var11_7 != null) break block141;
                                    }
                                    catch (ArrayIndexOutOfBoundsException v57) {
                                        try {
                                            throw StringDecryptor.a("r", (Object)v57, (long)-3288500487327039884L, (long)var2_3);
                                        }
                                        catch (ArrayIndexOutOfBoundsException v58) {
                                            try {
                                                throw StringDecryptor.a("r", (Object)v58, (long)-3288500487327039884L, (long)var2_3);
                                            }
                                            catch (ArrayIndexOutOfBoundsException v59) {
                                                try {
                                                    throw StringDecryptor.a("r", (Object)v59, (long)-3288500487327039884L, (long)var2_3);
                                                }
                                                catch (ArrayIndexOutOfBoundsException v60) {
                                                    throw StringDecryptor.a("r", (Object)v60, (long)-3288500487327039884L, (long)var2_3);
                                                }
                                            }
                                        }
                                    }
                                    {
                                        if (!v56.f || !pD.l.player.onGround()) break block142;
                                    }
                                    try {
                                        this.e = this.e == false;
                                        break block142;
lbl296:
                                        // 1 sources

                                        v51 = this;
                                    }
                                    catch (ArrayIndexOutOfBoundsException v61) {
                                        throw StringDecryptor.a("r", (Object)v61, (long)-3288500487327039884L, (long)var2_3);
                                    }
                                }
                                v51.d = 0.0f;
                            }
                            v56 = var4_2;
                        }
                        try {
                            cfr_temp_2 = this.d - 0.0f;
                            v62 = cfr_temp_2 == 0.0f ? 0 : (cfr_temp_2 > 0.0f ? 1 : -1);
                            if (var11_7 != null) break block143;
                            if (v62 <= 0) break block144;
                        }
                        catch (ArrayIndexOutOfBoundsException v63) {
                            throw StringDecryptor.a("r", (Object)v63, (long)-3288500487327039884L, (long)var2_3);
                        }
                        v62 = (float)true;
                        break block143;
                    }
                    v62 = (float)false;
                }
                try {
                    v56.d = v62;
                    v64 = var4_2;
                    cfr_temp_3 = this.d - 0.0f;
                    v65 = cfr_temp_3 == 0.0f ? 0 : (cfr_temp_3 < 0.0f ? -1 : 1);
                    if (var11_7 != null) break block145;
                    if (v65 >= 0) break block146;
                }
                catch (ArrayIndexOutOfBoundsException v66) {
                    throw StringDecryptor.a("r", (Object)v66, (long)-3288500487327039884L, (long)var2_3);
                }
                v65 = (float)true;
                break block145;
            }
            v65 = (float)false;
        }
        try {
            v64.e = v65;
            if (var2_3 < 0L) return;
            if (var11_7 == null) return;
lbl337:
            // 2 sources

            this.d = 0.0f;
            return;
        }
        catch (ArrayIndexOutOfBoundsException v67) {
            throw StringDecryptor.a("r", (Object)v67, (long)-3288500487327039884L, (long)var2_3);
        }
    }
}

