/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.cP;
import dev.boze.client.ct_;
import dev.boze.client.gu_;
import dev.boze.client.gz_;
import dev.boze.client.mixininterfaces.IVec3d;
import dev.boze.client.r1;
import dev.boze.client.s_;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;

public class nq_
extends Module {
    public static final nq_ x;
    private final ModeOption y;
    private final BooleanOption z;
    private final DoubleOption A;
    private final BooleanOption B;
    private final BooleanOption C;
    private final BooleanOption D;
    private static final long E;
    private static final Map H;

    public nq_() {
        long l = E ^ 0x76A6ED116BF1L;
        long l10 = l ^ 0x76B6AEC7D408L;
        super("RidingTweaks", "Tweaks for riding entities", ModuleCategory.Movement, l10);
        this.y = new ModeOption("Mode", cP.Both, "Mode for RidingTweaks\n - Speed: Entity speed modifications\n - Control: Control unsaddled entities\n - Both: Both speed and control\n");
        this.z = new BooleanOption("Boats", false, "Apply Speed to Boats", () -> {
            cP cP2;
            Enum enum_;
            long l = E ^ 0x2A70B2BEEE92L;
            String string = ct_.b();
            try {
                enum_ = this.y.a();
                cP2 = cP.Speed;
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
                if (enum_ == cP2) return true;
            }
            try {
                if (this.y.a() != cP.Both) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.A = new DoubleOption("Speed", 1.0, 0.1, 10.0, 0.1, "Speed", () -> {
            cP cP2;
            Enum enum_;
            long l = E ^ 0x5BFCCD5DDC35L;
            String string = ct_.b();
            try {
                enum_ = this.y.a();
                cP2 = cP.Speed;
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
                if (enum_ == cP2) return true;
            }
            try {
                if (this.y.a() != cP.Both) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.B = new BooleanOption("FastFall", false, "Go down faster", () -> {
            cP cP2;
            Enum enum_;
            long l = E ^ 0x381EB7DA7642L;
            String string = ct_.b();
            try {
                enum_ = this.y.a();
                cP2 = cP.Speed;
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
                if (enum_ == cP2) return true;
            }
            try {
                if (this.y.a() != cP.Both) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.C = new BooleanOption("NCPStrict", true, "NCPStrict", () -> {
            cP cP2;
            Enum enum_;
            long l = E ^ 0x3E0EAFF570E2L;
            String string = ct_.b();
            try {
                enum_ = this.y.a();
                cP2 = cP.Speed;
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
                if (enum_ == cP2) return true;
            }
            try {
                if (this.y.a() != cP.Both) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
        this.D = new BooleanOption("InWater", false, "Speed in water", () -> {
            cP cP2;
            Enum enum_;
            long l = E ^ 0x401B9E4D855FL;
            String string = ct_.b();
            try {
                enum_ = this.y.a();
                cP2 = cP.Speed;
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
                if (enum_ == cP2) return true;
            }
            try {
                if (this.y.a() != cP.Both) return false;
                return true;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
        });
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = E ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)123994086013300296L, (long)l);
        nq_ nq_2 = this;
        if (callSite != null) {
            try {
                if (StringDecryptor.a("\u00fd", (Object)nq_2, (Object)new Object[0], (long)92858856352262356L, (long)l) == false) return false;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            nq_2 = this;
        }
        Enum enum_ = nq_2.y.a();
        cP cP2 = cP.Control;
        if (l >= 0L && callSite != null) {
            try {
                if (enum_ == cP2) return true;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            enum_ = this.y.a();
            cP2 = cP.Both;
        }
        if (enum_ != cP2) return false;
        return true;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gz_ var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object[] v16 = new Object[0];
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object v2 = null;
        Object v20 = null;
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object v24 = null;
        Object v25 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_7 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block42: {
            block41: {
                block40: {
                    block39: {
                        block38: {
                            block37: {
                                v0 = var2_2 = nq_.E ^ 36295937831976L;
                                var4_3 = v0 ^ 11651702621701L;
                                var6_4 = v0 ^ 122992933480240L;
                                var8_5 = ct_.b();
                                try {
                                    v1 = new Object[1];
                                    v1[0] = var4_3;
                                    if (r1.a(v1) == false) return;
                                }
                                catch (MatchException v2) {
                                    try {
                                        throw new RuntimeException(v2);
                                    }
                                    catch (MatchException v3) {
                                        throw new RuntimeException(v3);
                                    }
                                }
                                {
                                    if (var1_1.b.getControllingPassenger() == nq_.l.player) break block37;
                                    return;
                                }
                            }
                            try {
                                v4 = this.y.a();
                                v5 = cP.Speed;
                            }
                            catch (MatchException v6) {
                                try {
                                    throw new RuntimeException(v6);
                                }
                                catch (MatchException v7) {
                                    throw new RuntimeException(v7);
                                }
                            }
                            {
                                if (v4 == v5) break block38;
                            }
                            if (this.y.a() != cP.Both) {
                                return;
                            }
                        }
                        var9_6 = var1_1.b;
                        try {
                            v8 = this.C.a();
                        }
                        catch (MatchException v9) {
                            try {
                                throw new RuntimeException(v9);
                            }
                            catch (MatchException v10) {
                                try {
                                    throw new RuntimeException(v10);
                                }
                                catch (MatchException v11) {
                                    throw new RuntimeException(v11);
                                }
                            }
                        }
                        {
                            if (!v8) break block39;
                            // pseudo: if (var9_6.onGround()) goto lbl48
                        }
lbl47:
                        // 1 sources

                        return;
                    }
                    try {
                        v12 = this.D.a();
                    }
                    catch (MatchException v13) {
                        throw new RuntimeException(v13);
                    }
                    try {
                        if (v12) break block40;
                    }
                    catch (MatchException v14) {
                        try {
                            throw new RuntimeException(v14);
                        }
                        catch (MatchException v15) {
                            throw new RuntimeException(v15);
                        }
                    }
                    {
                        if (!var9_6.isInWater()) break block40;
                        return;
                    }
                }
                v16 = new Object[2];
                v16[1] = this.A.a(new Object[0]) * 10.0;
                v16[0] = var6_4;
                var10_7 = s_.c(v16);
                try {
                    v17 = (IVec3d)var1_1.c;
                    v18 = var10_7.x;
                    v19 = this.B.a();
                }
                catch (MatchException v20) {
                    try {
                        throw new RuntimeException(v20);
                    }
                    catch (MatchException v21) {
                        try {
                            throw new RuntimeException(v21);
                        }
                        catch (MatchException v22) {
                            throw new RuntimeException(v22);
                        }
                    }
                }
                {
                    if (!v19) break block41;
                    cfr_temp_0 = var1_1.c.y - 0.0;
                    v23 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                }
                try {
                    if (v23 >= 0) break block41;
                    v24 = -3.0;
                    break block42;
                }
                catch (MatchException v25) {
                    throw new RuntimeException(v25);
                }
            }
            v24 = var1_1.c.y;
        }
        v17.set(v18, v24, var10_7.z);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gu_ var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object[] v19 = new Object[0];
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
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_7 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        Object var8_5 = null;
        Object var9_6 = null;
        block47: {
            block46: {
                block45: {
                    block44: {
                        block43: {
                            block42: {
                                v0 = var2_2 = nq_.E ^ 55242973842148L;
                                var4_3 = v0 ^ 28193511094473L;
                                var6_4 = v0 ^ 137301677185532L;
                                var8_5 = ct_.b();
                                try {
                                    v1 = new Object[1];
                                    v1[0] = var4_3;
                                    v2 = r1.a(v1);
                                }
                                catch (MatchException v3) {
                                    try {
                                        throw new RuntimeException(v3);
                                    }
                                    catch (MatchException v4) {
                                        throw new RuntimeException(v4);
                                    }
                                }
                                {
                                    if (v2 == false) return;
                                }
                                try {
                                    if (this.z.a() == false) return;
                                }
                                catch (MatchException v5) {
                                    try {
                                        throw new RuntimeException(v5);
                                    }
                                    catch (MatchException v6) {
                                        throw new RuntimeException(v6);
                                    }
                                }
                                {
                                    if (var1_1.b.getControllingPassenger() == nq_.l.player) break block42;
                                    return;
                                }
                            }
                            try {
                                v7 = this.y.a();
                                v8 = cP.Speed;
                            }
                            catch (MatchException v9) {
                                try {
                                    throw new RuntimeException(v9);
                                }
                                catch (MatchException v10) {
                                    throw new RuntimeException(v10);
                                }
                            }
                            {
                                if (v7 == v8) break block43;
                            }
                            if (this.y.a() != cP.Both) {
                                return;
                            }
                        }
                        var9_6 = var1_1.b;
                        try {
                            v11 = this.C.a();
                        }
                        catch (MatchException v12) {
                            try {
                                throw new RuntimeException(v12);
                            }
                            catch (MatchException v13) {
                                try {
                                    throw new RuntimeException(v13);
                                }
                                catch (MatchException v14) {
                                    throw new RuntimeException(v14);
                                }
                            }
                        }
                        {
                            if (!v11) break block44;
                            // pseudo: if (var9_6.onGround()) goto lbl57
                        }
lbl56:
                        // 1 sources

                        return;
                    }
                    try {
                        v15 = this.D.a();
                    }
                    catch (MatchException v16) {
                        throw new RuntimeException(v16);
                    }
                    try {
                        if (v15) break block45;
                    }
                    catch (MatchException v17) {
                        try {
                            throw new RuntimeException(v17);
                        }
                        catch (MatchException v18) {
                            throw new RuntimeException(v18);
                        }
                    }
                    {
                        if (!var9_6.isInWater()) break block45;
                        return;
                    }
                }
                v19 = new Object[2];
                v19[1] = this.A.a(new Object[0]) * 10.0;
                v19[0] = var6_4;
                var10_7 = s_.c(v19);
                try {
                    v20 = (IVec3d)var1_1.c;
                    v21 = var10_7.x;
                    v22 = this.B.a();
                }
                catch (MatchException v23) {
                    try {
                        throw new RuntimeException(v23);
                    }
                    catch (MatchException v24) {
                        try {
                            throw new RuntimeException(v24);
                        }
                        catch (MatchException v25) {
                            throw new RuntimeException(v25);
                        }
                    }
                }
                {
                    if (!v22) break block46;
                    cfr_temp_0 = var1_1.c.y - 0.0;
                    v26 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                }
                try {
                    if (v26 >= 0) break block46;
                    v27 = -3.0;
                    break block47;
                }
                catch (MatchException v28) {
                    throw new RuntimeException(v28);
                }
            }
            v27 = var1_1.c.y;
        }
        v20.set(v21, v27, var10_7.z);
    }

    static {
        E = 131765594062389L;
        H = new HashMap(13);
        x = new nq_();
    }

    private static String b(byte[] byArray) {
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

