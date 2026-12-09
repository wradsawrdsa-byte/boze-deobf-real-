/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import com.mojang.datafixers.util.Pair;
import dev.boze.client.BooleanOption;
import dev.boze.client.I;
import dev.boze.client.IntOption;
import dev.boze.client.J;
import dev.boze.client.K;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.d__;
import dev.boze.client.hb_;
import dev.boze.client.hc_;
import dev.boze.client.hd_;
import dev.boze.client.kd_;
import dev.boze.client.lc_;
import dev.boze.client.lv_;
import dev.boze.client.mixin.CrossbowItemAccessor;
import dev.boze.client.rv_;
import dev.boze.client.t4;
import dev.boze.client.t5;
import dev.boze.client.uX;
import dev.boze.client.v__;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Items;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class lo_
extends Module {
    public static final lo_ x;
    private final ModeOption y;
    private final ModeOption z;
    private final rv_ A;
    private final ModeOption B;
    private final ModeOption C;
    private final IntOption D;
    private final IntOption E;
    private final BooleanOption F;
    private final uX G;
    private Entity H;
    private float[] I;
    private final t5 J;
    private static final long K;
    private static final Map N;

    public lo_() {
        long l = K ^ 0x667BDAB5D5FBL;
        long l10 = l ^ 0xA99A0C3D9C1L;
        super("BowAim", "Aims your bow at enemies", ModuleCategory.Combat, l10);
        this.y = new ModeOption("Mode", d__.NCP, "Interaction mode", () -> {
            boolean bl;
            long l = K ^ 0x6E1550CA86CFL;
            long l10 = l ^ 0x2FE0676AAD38L;
            int[] nArray = v__.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = lc_.x.b(objectArray);
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.z = new ModeOption("Aim", dev.boze.client.I.Body, "Where to aim at");
        this.A = new rv_("AimSpeed", new double[]{2.0, 4.0}, 0.1, 10.0, 0.1, "Aim speed", () -> {
            boolean bl;
            long l = K ^ 0x512FE878416CL;
            long l10 = l ^ 0x10DADFD86A9BL;
            int[] nArray = v__.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = lc_.x.b(objectArray);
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
            return bl;
        });
        this.B = new ModeOption("Target", dev.boze.client.K.Health, "Target algorithm");
        this.C = new ModeOption("Priority", dev.boze.client.J.Lowest, "Target priority");
        this.D = new IntOption("FOV", 180, 1, 180, 1, "The maximum FOV to target within");
        this.E = new IntOption("Extrapolation", 0, 0, 20, 1, "Extrapolation ticks\nThis is in addition to flight ticks\n");
        this.F = new BooleanOption("RayCast", false, "Simulate arrow trajectory and verify it hits the target\nSkips targets where the arrow would miss\n");
        this.G = new uX();
        this.H = null;
        this.I = null;
        this.J = new t5();
        this.p = true;
    }

    private d__ a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = K ^ l) ^ 0x1A0B68B92763L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)-4087757584262049212L, (long)l) != false) {
            return d__.Ghost;
        }
        return (d__)this.y.a();
    }

    @Override
    public void l() {
        this.H = null;
        this.I = null;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public String b(Object[] objectArray) {
        long l = (Long)objectArray[0];
        CallSite callSite = StringDecryptor.a("r", (long)-5069386805042572299L, (long)l);
        Entity entity = this.H;
        if (callSite != null) return entity.getScoreboardName();
        try {
            if (entity == null) return "";
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        entity = this.H;
        return entity.getScoreboardName();
    }

    @EventHandler(priority=20)
    public void a(hb_ hb_2) {
        lo_ lo_2;
        long l;
        long l10 = l = K ^ 0x2ECA7CE8163BL;
        long l11 = l10 ^ 0x4469BC157A36L;
        long l12 = l10 ^ 0x4E805DEBDB4L;
        long l13 = l10 ^ 0x143B69026C96L;
        int[] nArray = v__.b();
        try {
            if (hb_2.a(new Object[0])) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
        try {
            lo_2 = this;
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException2) {
                throw new RuntimeException(matchException2);
            }
        }
        Object[] objectArray = new Object[1];
        objectArray[0] = l12;
        float[] fArray = lo_2.a(objectArray);
        if (fArray != null) {
            kd_ kd_2;
            hc_ hc_2 = new hc_(fArray[0], fArray[1]);
            try {
                kd_2 = kd_.x;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException3) {
                    throw new RuntimeException(matchException3);
                }
            }
            hc_ hc_3 = kd_2.O;
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = this.A.a();
            objectArray2[1] = l11;
            objectArray2[0] = hc_2;
            hc_ hc_4 = hc_3.e(objectArray2);
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l13;
            hb_2.a(new Object[]{hc_4.b(objectArray3)});
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=20)
    private void a(RotationEvent var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v2 = null;
        Object[] v3 = new Object[0];
        Object[] v4 = new Object[0];
        Object v5 = null;
        Object[] v6 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        v0 = var2_2 = lo_.K ^ 7991005326498L;
        var4_3 = v0 ^ 78752434122176L;
        var6_4 = v0 ^ 56615258743010L;
        var8_5 = v0 ^ 49920207619885L;
        var10_6 = v__.b();
        try {
            v1 = new Object[1];
            v1[0] = var4_3;
            if (this.a(v1) == d__.Ghost) {
                return;
            }
        }
        catch (MatchException v2) {
            throw new RuntimeException(v2);
        }
        try {
            v3 = new Object[1];
            v3[0] = var4_3;
            v4 = new Object[3];
            v4[2] = true;
            v4[1] = var6_4;
            v4[0] = this.a((Object[])v3).interactMode;
            if (var1_1.b(v4)) {
                return;
            }
        }
        catch (MatchException v5) {
            throw new RuntimeException(v5);
        }
        v6 = new Object[1];
        v6[0] = var8_5;
        var11_7 = this.a(v6);
        try {
            v7 = var11_7;
        }
        catch (MatchException v8) {
            try {
                throw new RuntimeException(v8);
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
        }
        {
            if (v7 == null) { /* pseudo: GOTO lbl_1000 */ }
        }
        var1_1.e = var11_7[0];
        var1_1.f = var11_7[1];
        var1_1.b(new Object[]{true});
        this.I = var11_7;
        return;
        // 1 sources

        {
            v12 = this.I;
        }
        try {
            if (v12 == null) return;
            var1_1.e = this.I[0];
            var1_1.f = this.I[1];
            var1_1.b(new Object[]{true});
            v13 = this;
        }
        catch (MatchException v14) {
            throw new RuntimeException(v14);
        }
        v13.I = null;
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
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    private float c(Object[] objectArray) {
        double d = (Double)objectArray[0];
        double d9 = (Double)objectArray[1];
        double d10 = (Double)objectArray[2];
        double d11 = (Double)objectArray[3];
        double d12 = d9 * (d10 * d10);
        d11 = 2.0 * d11 * (d * d);
        d11 = d9 * (d12 + d11);
        d11 = Math.sqrt(d * d * d * d - d11);
        d = d * d - d11;
        d11 = Math.atan2(d * d + d11, d9 * d10);
        d = Math.atan2(d, d9 * d10);
        return (float)Math.min(d11, d);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    static {
        K = 29846412316150L;
        N = new HashMap(13);
        x = new lo_();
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

