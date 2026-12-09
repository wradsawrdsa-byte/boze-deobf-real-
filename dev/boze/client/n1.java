/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.StringDecryptor;
import dev.boze.client.di_;
import dev.boze.client.dp_;
import dev.boze.client.gT;
import dev.boze.client.nY;
import dev.boze.client.qX;
import dev.boze.client.qh_;
import dev.boze.client.qk_;
import dev.boze.client.qr_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rE;
import dev.boze.client.rt_;
import dev.boze.client.rx_;
import dev.boze.client.t2;
import dev.boze.client.uU;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.boss.enderdragon.EndCrystal;
import net.minecraft.world.entity.player.Player;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class n1
extends Module {
    public static final n1 x;
    private final BooleanOption y;
    private ModeOption z;
    private final rE A;
    private final FloatOption B;
    private final BooleanOption C;
    private final BooleanOption D;
    private final BooleanOption E;
    private final BooleanOption F;
    private final BooleanOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final rx_ J;
    private final rt_ K;
    private final rt_ L;
    private final rt_ M;
    private final rt_ N;
    private final rt_ O;
    private final BooleanOption P;
    private int Q;
    private qk_ R;
    private static final long S;
    private static final Map V;

    public n1() {
        long l = S ^ 0x1A43466F6BFEL;
        long l10 = l ^ 0x1BC14813A7F2L;
        super("Tracers", "Draws lines to entities", ModuleCategory.Render, l10);
        this.y = new BooleanOption("Shader", false, "Apply line bloom effect\nThickness in Shader module controls bloom strength\n");
        this.z = new ModeOption("Position", dp_.Feet, "Position to draw tracers to");
        this.A = new rE("Range", new int[]{0, 250}, 0, 500, 1, "Range to entities within to draw tracers to");
        this.B = new FloatOption("Animate", 0.0f, 0.0f, 1.0f, 0.01f, "Opacity animation range (0 = no animation, 1 = animate entire range)\nRange has to be lower than render distance for this to function\n");
        this.C = new BooleanOption("Custom", false, "Manually pick which entities to draw tracers to by type instead of the group toggles\n'.set tracers entities add <entity>' - Add an entity\n'.set tracers entities del <entity>' - Remove an entity\n'.set tracers entities list' - List entities\n'.set tracers entities clear' - Clear entities\n");
        this.D = new BooleanOption("Players", true, "Draw tracers to players", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = S ^ 0x582D37230A17L;
                    int n = di_.b();
                    try {
                        bl = this.C.a();
                        if (n != 0) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.E = new BooleanOption("Friends", true, "Draw tracers to friends", () -> {
            boolean bl;
            long l = S ^ 0x2EA61ED26FF7L;
            long l10 = l ^ 0x6CFE00369157L;
            int n = di_.c();
            try {
                bl = this.C.a();
                if (n == 0) return bl;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw new RuntimeException(matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            {
                if (!bl) return true;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (!this.a(objectArray)) return false;
            }
            return true;
        });
        this.F = new BooleanOption("Animals", false, "Draw tracers to animals", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = S ^ 0x5FCCA78A8C01L;
                    int n = di_.c();
                    try {
                        bl = this.C.a();
                        if (n == 0) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.G = new BooleanOption("Monsters", false, "Draw tracers to monsters", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = S ^ 0x60F0205C56CDL;
                    int n = di_.b();
                    try {
                        bl = this.C.a();
                        if (n != 0) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.H = new BooleanOption("Crystals", false, "Draw tracers to crystals", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = S ^ 0x792EB742FBC3L;
                    int n = di_.c();
                    try {
                        bl = this.C.a();
                        if (n == 0) break block2;
                        if (bl) break block3;
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    bl = true;
                    break block2;
                }
                bl = false;
            }
            return bl;
        });
        this.I = new BooleanOption("Invisibles", true, "Draw tracers to invisible entities");
        this.J = new rx_("Entities", "Entities to draw tracers to").a(new Object[]{n1::a});
        this.K = new rt_("Player", qx_.w, "Color for player tracers", this.D::a);
        this.L = new rt_("Friend", qx_.x, "Color for friend tracers", this.E::a);
        this.M = new rt_("Animal", qx_.z, "Color for animal tracers", this.F::a);
        this.N = new rt_("Monster", qx_.y, "Color for monster tracers", this.G::a);
        this.O = new rt_("Crystal", qx_.A, "Color for crystal tracers", this.H::a);
        this.P = new BooleanOption("MapColors", false, "Map changing colors to distance not time", () -> {
            boolean bl;
            long l = S ^ 0x4F1CCE0D3536L;
            int n = di_.b();
            try {
                bl = this.K.a((Object[])new Object[0]).b instanceof qr_;
                if (n != 0) return bl;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw new RuntimeException(matchException2);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw new RuntimeException(matchException3);
                        }
                        catch (MatchException matchException4) {
                            try {
                                throw new RuntimeException(matchException4);
                            }
                            catch (MatchException matchException5) {
                                try {
                                    throw new RuntimeException(matchException5);
                                }
                                catch (MatchException matchException6) {
                                    try {
                                        throw new RuntimeException(matchException6);
                                    }
                                    catch (MatchException matchException7) {
                                        try {
                                            throw new RuntimeException(matchException7);
                                        }
                                        catch (MatchException matchException8) {
                                            try {
                                                throw new RuntimeException(matchException8);
                                            }
                                            catch (MatchException matchException9) {
                                                throw new RuntimeException(matchException9);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            {
                if (bl) return true;
                if (this.L.a((Object[])new Object[0]).b instanceof qr_) return true;
            }
            if (this.M.a((Object[])new Object[0]).b instanceof qr_) return true;
            if (this.N.a((Object[])new Object[0]).b instanceof qr_) return true;
            if (!(this.O.a((Object[])new Object[0]).b instanceof qr_)) return false;
            return true;
        });
        this.R = null;
        this.K.o = true;
        this.L.o = true;
        this.M.o = true;
        this.N.o = true;
        this.O.o = true;
    }

    @Override
    public String b(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        return Integer.toString(this.Q);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(gT var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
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
        Object[] v25 = new Object[0];
        Object v26 = null;
        Object[] v27 = new Object[0];
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object[] v30 = new Object[0];
        Object v31 = null;
        Object v32 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object[] v38 = new Object[0];
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object[] v41 = new Object[0];
        Object[] v42 = new Object[0];
        Object[] v43 = new Object[0];
        Object v44 = null;
        Object[] v45 = new Object[0];
        Object v46 = null;
        Object v47 = null;
        Object[] v48 = new Object[0];
        Object v49 = null;
        Object v5 = null;
        Object[] v50 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        Object var24_13 = null;
        Object var25_14 = null;
        Object var26_15 = null;
        Object var27_16 = null;
        Object var28_17 = null;
        Object var29_18 = null;
        long var2_2 = 0L;
        Object var31_19 = null;
        Object var33_20 = null;
        Object var35_21 = null;
        double var35_22 = 0.0;
        Object var36_23 = null;
        Object var37_24 = null;
        Object var37_25 = null;
        Object var37_26 = null;
        Object var39_27 = null;
        Object var40_28 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block54: {
            block53: {
                v0 = var2_2 = n1.S ^ 52994118487389L;
                var4_3 = v0 ^ 138238680241366L;
                var6_4 = v0 ^ 136329346109823L;
                var8_5 = v0 ^ 84836900041364L;
                var10_6 = v0 ^ 72259030452470L;
                var12_7 = v0 ^ 119575237111190L;
                var14_8 = v0 ^ 20408866461718L;
                var16_9 = v0 ^ 103199468733906L;
                var18_10 = v0 ^ 84240285728438L;
                var20_11 = v0 ^ 19467591572895L;
                var22_12 = v0 ^ 77728220830092L;
                var24_13 = di_.c();
                try {
                    try {
                        if (n1.l.gui.hud.isHidden()) {
                            return;
                        }
                    }
                    catch (MatchException v1) {
                        throw new RuntimeException(v1);
                    }
                }
                catch (MatchException v2) {
                    throw new RuntimeException(v2);
                }
                this.Q = 0;
                try {
                    v3 = this;
                }
                catch (MatchException v4) {
                    try {
                        throw new RuntimeException(v4);
                    }
                    catch (MatchException v5) {
                        throw new RuntimeException(v5);
                    }
                }
                {
                    if (v3.R != null) break block53;
                }
                this.R = new qk_();
            }
            var25_14 = null;
            try {
                v6 = this.y.a();
            }
            catch (MatchException v7) {
                try {
                    throw new RuntimeException(v7);
                }
                catch (MatchException v8) {
                    throw new RuntimeException(v8);
                }
            }
            {
                if (!v6) break block54;
            }
            v9 = new Object[2];
            v9[1] = var18_10;
            v9[0] = (int)nY.x.I.a(new Object[0]);
            qX.e(v9);
            v10 = new Object[1];
            v10[0] = var16_9;
            var25_14 = qX.a(v10);
        }
        var26_15 = n1.l.level.entitiesForRendering().iterator();
        while (true) {
            block57: {
                block56: {
                    block58: {
                        block55: {
                            if (!var26_15.hasNext()) {
                                v11 = new Object[2];
                                v11[1] = var14_8;
                                v11[0] = var1_1.b;
                                this.R.c(v11);
                                return;
                            }
                            var27_16 = var26_15.next();
                            try {
                                v12 = this;
                            }
                            catch (MatchException v13) {
                                try {
                                    throw new RuntimeException(v13);
                                }
                                catch (MatchException v14) {
                                    throw new RuntimeException(v14);
                                }
                            }
                            {
                                v15 = new Object[2];
                                v15[1] = var27_16;
                                v15[0] = var6_4;
                                if (!v12.b(v15)) continue;
                            }
                            try {
                                v16 = new Object[2];
                                v16[1] = var10_6;
                                v16[0] = var27_16;
                                v17 = t2.a(v16);
                                v18 = 0.0;
                                v19 = this.z.a();
                                v20 = dp_.Feet;
                            }
                            catch (MatchException v21) {
                                try {
                                    throw new RuntimeException(v21);
                                }
                                catch (MatchException v22) {
                                    throw new RuntimeException(v22);
                                }
                            }
                            {
                                if (v19 != v20) break block55;
                            }
                            v23 = 0.0;
                            break block58;
                        }
                        try {
                            v23 = this.z.a() == dp_.Body ? (double)var27_16.getBbHeight() * 0.5 : (double)var27_16.getEyeHeight(var27_16.getPose());
                        }
                        catch (MatchException v24) {
                            throw new RuntimeException(v24);
                        }
                    }
                    var28_17 = v17.add(v18, v23, 0.0);
                    var29_18 = var28_17.distanceTo(qh_.e);
                    try {
                        v25 = new Object[1];
                        v25[0] = var22_12;
                        if (var29_18 > (double)this.A.b(v25)) {
                            continue;
                        }
                    }
                    catch (MatchException v26) {
                        throw new RuntimeException(v26);
                    }
                    try {
                        v27 = new Object[1];
                        v27[0] = var12_7;
                        cfr_temp_0 = var29_18 - (double)this.A.a(v27);
                        v28 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 < 0.0 ? -1 : 1);
                    }
                    catch (MatchException v29) {
                        throw new RuntimeException(v29);
                    }
                    if (v28 < 0) continue;
                    ++this.Q;
                    v30 = new Object[1];
                    v30[0] = var22_12;
                    var31_19 = (1.0 - (double)this.B.a(new Object[0]).floatValue()) * (double)this.A.b(v30);
                    var33_20 = 1.0;
                    try {
                        v31 = var29_18 == var31_19 ? 0 : (var29_18 > var31_19 ? 1 : -1);
                    }
                    catch (MatchException v32) {
                        try {
                            throw new RuntimeException(v32);
                        }
                        catch (MatchException v33) {
                            try {
                                throw new RuntimeException(v33);
                            }
                            catch (MatchException v34) {
                                throw new RuntimeException(v34);
                            }
                        }
                    }
                    {
                        if (v31 <= 0) break block56;
                        v35 = this;
                    }
                    v36 = new Object[1];
                    v36[0] = var22_12;
                    v37 = v35.A.b(v36);
                    var35_22 = (double)v37 - var31_19;
                    if (var35_22 > 0.0) {
                        var33_20 = Math.max(0.0, 1.0 - (var29_18 - var31_19) / var35_22);
                    }
                }
                v38 = new Object[2];
                v38[1] = var27_16;
                v38[0] = var8_5;
                var35_21 = this.a(v38);
                try {
                    if (this.P.a().booleanValue()) {
                        v39 = var35_21;
                    }
                    // pseudo: GOTO lbl265
                }
                catch (MatchException v40) {
                    throw new RuntimeException(v40);
                }
                var37_24 = v39.b;
                if (!(var37_24 instanceof qr_)) { /* pseudo: GOTO lbl265 */ }
                var36_23 = (qr_)var37_24;
                v41 = new Object[1];
                v41[0] = var22_12;
                var37_25 = Mth.clamp(var29_18 / (double)this.A.b(v41), 0.0, 1.0);
                v42 = new Object[2];
                v42[1] = var20_11;
                v42[0] = Float.valueOf((float)var37_25);
                var39_27 = var36_23.b(v42);
                var40_28 = var35_21.c * (float)var33_20;
                try {
                    v43 = new Object[10];
                    v43[9] = Float.valueOf(var40_28);
                    v43[8] = Float.valueOf(var40_28);
                    v43[7] = var39_27;
                    v43[6] = var28_17.z;
                    v43[5] = var4_3;
                    v43[4] = var28_17.y;
                    v43[3] = var28_17.x;
                    v43[2] = qh_.e.z;
                    v43[1] = qh_.e.y;
                    v43[0] = qh_.e.x;
                    this.R.p(v43);
                    if (var25_14 == null) break block57;
                }
                catch (MatchException v44) {
                    throw new RuntimeException(v44);
                }
                v45 = new Object[10];
                v45[9] = Float.valueOf(var40_28);
                v45[8] = Float.valueOf(var40_28);
                v45[7] = var39_27;
                v45[6] = var28_17.z;
                v45[5] = var4_3;
                v45[4] = var28_17.y;
                v45[3] = var28_17.x;
                v45[2] = qh_.e.z;
                v45[1] = qh_.e.y;
                v45[0] = qh_.e.x;
                var25_14.p(v45);
            }
            try {
                continue;
lbl265:
                // 2 sources

                v46 = var35_21;
            }
            catch (MatchException v47) {
                throw new RuntimeException(v47);
            }
            var37_26 = v46.c * (float)var33_20;
            try {
                v48 = new Object[10];
                v48[9] = Float.valueOf(var37_26);
                v48[8] = Float.valueOf(var37_26);
                v48[7] = var35_21.b;
                v48[6] = var28_17.z;
                v48[5] = var4_3;
                v48[4] = var28_17.y;
                v48[3] = var28_17.x;
                v48[2] = qh_.e.z;
                v48[1] = qh_.e.y;
                v48[0] = qh_.e.x;
                this.R.p(v48);
                if (var25_14 == null) continue;
            }
            catch (MatchException v49) {
                throw new RuntimeException(v49);
            }
            v50 = new Object[10];
            v50[9] = Float.valueOf(var37_26);
            v50[8] = Float.valueOf(var37_26);
            v50[7] = var35_21.b;
            v50[6] = var28_17.z;
            v50[5] = var4_3;
            v50[4] = var28_17.y;
            v50[3] = var28_17.x;
            v50[2] = qh_.e.z;
            v50[1] = qh_.e.y;
            v50[0] = qh_.e.x;
            var25_14.p(v50);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static boolean a(EntityType entityType) {
        boolean bl;
        EntityType<Entity> entityType2;
        EntityType entityType3;
        int n;
        long l;
        long l10;
        block16: {
            long l11;
            long l12 = l11 = S ^ 0x976DDF4D5A4L;
            l10 = l12 ^ 0x5720DFFE1A4DL;
            l = l12 ^ 0x2139B2EDD57AL;
            n = di_.c();
            try {
                entityType3 = entityType;
                entityType2 = EntityTypes.PLAYER;
                if (n == 0) break block16;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw new RuntimeException(matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw new RuntimeException(matchException3);
                    }
                }
            }
            {
                if (entityType3 == entityType2) return true;
                entityType3 = entityType;
            }
            entityType2 = EntityTypes.END_CRYSTAL;
        }
        if (entityType3 == entityType2) return true;
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = l;
            objectArray[0] = entityType;
            bl = uU.c(objectArray);
            if (n == 0) return bl;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException4) {
                try {
                    throw new RuntimeException(matchException4);
                }
                catch (MatchException matchException5) {
                    throw new RuntimeException(matchException5);
                }
            }
        }
        {
            if (bl) return true;
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = entityType;
            if (!uU.d(objectArray)) return false;
        }
        return true;
    }

    private boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = S ^ l) ^ 0x18B1BCD4823EL;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = l10;
        objectArray2[0] = EntityTypes.PLAYER;
        return this.J.i(objectArray2);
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
    // removed duplicate method

    static {
        S = 130040281370048L;
        V = new HashMap(13);
        x = new n1();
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

