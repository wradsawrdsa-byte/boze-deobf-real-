/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.b8;
import dev.boze.client.f0;
import dev.boze.client.fZ;
import dev.boze.client.mixin.MinecraftClientAccessor;
import dev.boze.client.mk_;
import dev.boze.client.r1;
import dev.boze.client.t5;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.Map;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.projectile.FishingHook;
import net.minecraft.world.item.FishingRodItem;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

public class ml_
extends Module {
    public static final ml_ x;
    private BooleanOption y;
    private BooleanOption z;
    private BooleanOption A;
    private IntOption B;
    private IntOption C;
    private DoubleOption D;
    private final IntOption E;
    private boolean F;
    private boolean G;
    private int H;
    private int I;
    private int J;
    private int K;
    private final Timer L;
    private final t5 M;
    private static final long N;
    private static final Map Q;

    public ml_() {
        long l;
        long l10 = l = N ^ 0x167E5B8E5E91L;
        long l11 = l10 ^ 0x3326DE2DF35L;
        long l12 = l10 ^ 0x41774FD10425L;
        super("AutoFish", "Automatically fish", ModuleCategory.Misc, l12);
        this.y = new BooleanOption("AutoCast", true, "Auto cast fishing rod");
        this.z = new BooleanOption("RayCast", false, l11, "Only cast if the rod will land in water", (Option)this.y);
        this.A = new BooleanOption("AntiTechExtremist", true, "Prevents tech extremists from stealing your rare fish and mongolian fishing boots");
        this.B = new IntOption("CastDelay", 10, 0, 20, 1, "Delay for casting rod");
        this.C = new IntOption("CatchDelay", 5, 0, 20, 1, "Delay for catching fish");
        this.D = new DoubleOption("SoundRadius", 2.5, 0.1, 10.0, 0.1, "Radius for detecting fish sounds");
        this.E = new IntOption("Timeout", 0, 0, 240, 10, "Timeout in seconds for catching fish\nSet to 0 to disable check\n");
        this.L = new Timer();
        this.M = new t5();
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.F = false;
        this.G = false;
        this.I = 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(fZ fZ2) {
        boolean bl;
        block12: {
            long l = N ^ 0x48E506AA0F24L;
            long l10 = l ^ 0x346640C05844L;
            String string = b8.b();
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (!r1.a(objectArray)) return;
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
                if (ml_.l.player.fishing != null) break block12;
                return;
            }
        }
        SoundInstance soundInstance = fZ2.d;
        FishingHook fishingHook = ml_.l.player.fishing;
        try {
            bl = soundInstance.getIdentifier().getPath().equals("entity.fishing_bobber.splash");
        }
        catch (MatchException matchException) {
            try {
                throw new RuntimeException(matchException);
            }
            catch (MatchException matchException3) {
                throw new RuntimeException(matchException3);
            }
        }
        {
            if (!bl) return;
        }
        try {
            double d = fishingHook.position().distanceTo(new Vec3(soundInstance.getX(), soundInstance.getY(), soundInstance.getZ())) - this.D.a(new Object[0]);
            if ((d == 0.0 ? 0 : (d < 0.0 ? -1 : 1)) > 0) return;
            this.F = true;
            this.J = this.C.a(new Object[0]);
            this.K = 0;
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(PostPlayerTickEvent var1_1) {
        long v0 = 0L;
        Object[] v1 = new Object[0];
        Object v10 = null;
        Object[] v11 = new Object[0];
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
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
        Object v26 = null;
        Object v27 = null;
        Object v28 = null;
        Object v29 = null;
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v32 = null;
        Object[] v33 = new Object[0];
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
        Object[] v57 = new Object[0];
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block123: {
            block122: {
                block121: {
                    block120: {
                        v0 = var2_2 = ml_.N ^ 59879372334525L;
                        var4_3 = v0 ^ 82422685102813L;
                        var6_4 = v0 ^ 101624792645187L;
                        var8_5 = v0 ^ 10355531868320L;
                        var10_6 = b8.b();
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
                        v5 = mk_.x.H;
                        if (v5) {
                            return;
                        }
                        try {
                            if (ml_.l.player.fishing == null) break block120;
                        }
                        catch (MatchException v6) {
                            try {
                                throw new RuntimeException(v6);
                            }
                            catch (MatchException v7) {
                                try {
                                    throw new RuntimeException(v7);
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
                                            throw new RuntimeException(v10);
                                        }
                                    }
                                }
                            }
                        }
                        {
                            if (this.E.a(new Object[0]) <= 0) break block120;
                        }
                        v11 = new Object[2];
                        v11[1] = (double)(this.E.a(new Object[0]) * 1000);
                        v11[0] = var8_5;
                        v12 = this.L.a(v11);
                        if (v12) {
                            this.F = true;
                            this.J = this.C.a(new Object[0]);
                            this.K = 0;
                            this.L.a(new Object[0]);
                        }
                    }
                    try {
                        v13 = this.I;
                    }
                    catch (MatchException v14) {
                        throw new RuntimeException(v14);
                    }
                    try {
                        if (v13 <= 0) {
                        }
                        // pseudo: GOTO lbl176
                    }
                    catch (MatchException v15) {
                        try {
                            throw new RuntimeException(v15);
                        }
                        catch (MatchException v16) {
                            try {
                                throw new RuntimeException(v16);
                            }
                            catch (MatchException v17) {
                                try {
                                    throw new RuntimeException(v17);
                                }
                                catch (MatchException v18) {
                                    try {
                                        throw new RuntimeException(v18);
                                    }
                                    catch (MatchException v19) {
                                        try {
                                            throw new RuntimeException(v19);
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
                                                    try {
                                                        throw new RuntimeException(v22);
                                                    }
                                                    catch (MatchException v23) {
                                                        throw new RuntimeException(v23);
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
                        this.I = 30;
                        v24 = this.y.a();
                        if (!v24) break block121;
                    }
                    if (this.F) break block121;
                    if (this.G) break block121;
                    if (ml_.l.player.fishing != null) break block121;
                    try {
                        v25 = ml_.l.player.getMainHandItem().getItem() instanceof FishingRodItem;
                    }
                    catch (MatchException v26) {
                        try {
                            throw new RuntimeException(v26);
                        }
                        catch (MatchException v27) {
                            try {
                                throw new RuntimeException(v27);
                            }
                            catch (MatchException v28) {
                                try {
                                    throw new RuntimeException(v28);
                                }
                                catch (MatchException v29) {
                                    try {
                                        throw new RuntimeException(v29);
                                    }
                                    catch (MatchException v30) {
                                        try {
                                            throw new RuntimeException(v30);
                                        }
                                        catch (MatchException v31) {
                                            throw new RuntimeException(v31);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    {
                        if (!v25) break block121;
                        v32 = this;
                    }
                    if (v32.z.a().booleanValue()) {
                        v33 = new Object[1];
                        v33[0] = var6_4;
                        if (!this.a(v33)) {
                            return;
                        }
                    }
                    this.H = 0;
                    try {
                        this.G = true;
                        break block121;
lbl176:
                        // 1 sources

                        v34 = this;
                    }
                    catch (MatchException v35) {
                        throw new RuntimeException(v35);
                    }
                    --v34.I;
                }
                try {
                    try {
                        if (!this.G) break block122;
                    }
                    catch (MatchException v36) {
                        throw new RuntimeException(v36);
                    }
                }
                catch (MatchException v37) {
                    try {
                        throw new RuntimeException(v37);
                    }
                    catch (MatchException v38) {
                        try {
                            throw new RuntimeException(v38);
                        }
                        catch (MatchException v39) {
                            throw new RuntimeException(v39);
                        }
                    }
                }
                {
                    if (++this.H <= this.B.a(new Object[0])) break block122;
                }
                this.G = false;
                ((MinecraftClientAccessor)ml_.l).callDoItemUse();
                this.L.a(new Object[0]);
            }
            try {
                v40 = this.F;
            }
            catch (MatchException v41) {
                throw new RuntimeException(v41);
            }
            try {
                if (!v40) break block123;
            }
            catch (MatchException v42) {
                try {
                    throw new RuntimeException(v42);
                }
                catch (MatchException v43) {
                    try {
                        throw new RuntimeException(v43);
                    }
                    catch (MatchException v44) {
                        try {
                            throw new RuntimeException(v44);
                        }
                        catch (MatchException v45) {
                            try {
                                throw new RuntimeException(v45);
                            }
                            catch (MatchException v46) {
                                try {
                                    throw new RuntimeException(v46);
                                }
                                catch (MatchException v47) {
                                    try {
                                        throw new RuntimeException(v47);
                                    }
                                    catch (MatchException v48) {
                                        throw new RuntimeException(v48);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            {
                if (this.J > 0) break block123;
            }
            if (this.K != 0) { /* pseudo: GOTO lbl_1000 */ }
            ((MinecraftClientAccessor)ml_.l).callDoItemUse();
            this.J = this.B.a(new Object[0]);
            this.K = 1;
            this.L.a(new Object[0]);
            break block123;
            // 1 sources

            {
                v49 = this.K;
            }
            try {
                if (v49 != 1) break block123;
            }
            catch (MatchException v50) {
                try {
                    throw new RuntimeException(v50);
                }
                catch (MatchException v51) {
                    try {
                        throw new RuntimeException(v51);
                    }
                    catch (MatchException v52) {
                        try {
                            throw new RuntimeException(v52);
                        }
                        catch (MatchException v53) {
                            try {
                                throw new RuntimeException(v53);
                            }
                            catch (MatchException v54) {
                                try {
                                    throw new RuntimeException(v54);
                                }
                                catch (MatchException v55) {
                                    throw new RuntimeException(v55);
                                }
                            }
                        }
                    }
                }
            }
            {
                v56 = this;
                if (!v56.z.a().booleanValue()) { /* pseudo: GOTO lbl_1000 */ }
            }
            v57 = new Object[1];
            v57[0] = var6_4;
            if (!this.a(v57)) {
                this.J = this.B.a(new Object[0]);
            } else lbl_1000:
            // 2 sources

            {
                ((MinecraftClientAccessor)ml_.l).callDoItemUse();
                this.F = false;
                this.L.a(new Object[0]);
            }
        }
        --this.J;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l = N ^ l;
        long l11 = l10 ^ 0x7DDB39CC4B54L;
        long l12 = l10 ^ 0x18E2A933EED0L;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = 1.0;
        objectArray2[1] = l11;
        objectArray2[0] = ml_.l.player;
        this.M.e(objectArray2);
        int n = 0;
        CallSite callSite = StringDecryptor.a("r", (long)-2535642585420030240L, (long)l);
        while (n < 500) {
            Object[] objectArray3 = new Object[1];
            objectArray3[0] = l12;
            HitResult hitResult = this.M.a(objectArray3);
            if (callSite != null) {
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
                    boolean bl = hitResult instanceof BlockHitResult;
                    if (bl) {
                        BlockHitResult blockHitResult = (BlockHitResult)hitResult;
                        if (hitResult.getType() == HitResult.Type.BLOCK) {
                            FluidState fluidState = ml_.l.level.getFluidState(blockHitResult.getBlockPos());
                            return fluidState.is(FluidTags.WATER);
                        }
                    }
                    return false;
                }
                ++n;
            }
            if (callSite != null) continue;
        }
        return false;
    }

    @EventHandler
    private void a(f0 f02) {
        block4: {
            long l = N ^ 0x7D6D895750D1L;
            String string = b8.b();
            try {
                try {
                    if (!ml_.l.options.keyUse.isDown()) break block4;
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
                this.F = false;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            this.L.a(new Object[0]);
        }
    }

    static {
        N = 36070324738936L;
        Q = new HashMap(13);
        x = new ml_();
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

