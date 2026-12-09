/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.RotationEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.cG;
import dev.boze.client.dJ;
import dev.boze.client.d__;
import dev.boze.client.da_;
import dev.boze.client.db_;
import dev.boze.client.di_;
import dev.boze.client.f0;
import dev.boze.client.f1;
import dev.boze.client.f2;
import dev.boze.client.fV;
import dev.boze.client.gn_;
import dev.boze.client.gr_;
import dev.boze.client.kd_;
import dev.boze.client.lc_;
import dev.boze.client.nl_;
import dev.boze.client.r1;
import dev.boze.client.rI;
import dev.boze.client.sH;
import dev.boze.client.t6;
import dev.boze.client.tl_;
import java.lang.invoke.CallSite;
import java.security.Key;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.DESKeySpec;
import javax.crypto.spec.IvParameterSpec;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.CameraType;
import net.minecraft.client.gui.screens.LevelLoadingScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Relative;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class nJ
extends Module {
    public static final nJ x;
    private final ModeOption y;
    private final ModeOption z;
    private final DoubleOption A;
    private final DoubleOption B;
    private final BooleanOption C;
    private final DoubleOption D;
    private final BooleanOption E;
    public final ModeOption F;
    public final rI G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private final BooleanOption K;
    private final BooleanOption L;
    public double M;
    public double N;
    public double O;
    private float P;
    private float Q;
    private double R;
    private double S;
    private double T;
    private float U;
    private float V;
    private CameraType W;
    private boolean X;
    private boolean Y;
    private boolean Z;
    private boolean aa;
    private boolean ab;
    private boolean ac;
    private boolean ad;
    private static final long bb;
    private static final Map fb;
    private static final long jb;

    public nJ() {
        long l;
        long l10 = l = bb ^ 0x164F0BBD0D5FL;
        long l11 = l10 ^ 0x2A0E0084DEAL;
        long l12 = l10 ^ 0x22AB4E2B955L;
        long l13 = l10 ^ 0x40E5C23B96FAL;
        super("Freecam", "Out of body experience", ModuleCategory.Render, l13);
        this.y = new ModeOption("Mode", d__.Grim, "The anti-cheat mode to use\n - NCP: For cc, 6b6t, etc.\n - Grim: For 2b2t, grim cc, etc.\n - Ghost: For legit servers\n", () -> {
            boolean bl;
            block2: {
                block3: {
                    long l = bb ^ 0x28080E87AA10L;
                    long l10 = l ^ 0x53B58AD71678L;
                    int n = di_.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        bl = lc_.x.b(objectArray);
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
        this.z = new ModeOption("Rotate", db_.Smart, "If Freecam should rotate the player to where you are looking\n - Off: Freecam will not rotate the player\n - On: Freecam will always rotate the player\n - Smart: Freecam will only rotate the player if Baritone is not active\n", () -> {
            boolean bl;
            long l = bb ^ 0x715099EB9FCBL;
            long l10 = l ^ 0x55A7A5293D6CL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) != d__.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.A = new DoubleOption("Speed", 1.0, 0.1, 10.0, 0.1, "Horizontal camera speed");
        this.B = new DoubleOption("VSpeed", 1.0, 0.1, 10.0, 0.1, "Vertical camera speed");
        this.C = new BooleanOption("ScrollSpeed", false, "Change speed by scrolling");
        this.D = new DoubleOption("Sensitivity", 0.1, 0.01, 1.0, 0.01, "Scroll sensitivity", l12, this.C);
        this.E = new BooleanOption("Vertical", true, l11, "Scroll up and down to change vertical speed", (Option)this.C);
        this.F = new ModeOption("Interact", da_.Dynamic, "Interact", () -> {
            boolean bl;
            long l = bb ^ 0x3DA2A3BDB8D8L;
            long l10 = l ^ 0x19559F7F1A7FL;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) != d__.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.G = new rI("Control", tl_.b(new Object[]{(int)jb}), "Control the player while in freecam", () -> {
            boolean bl;
            long l = bb ^ 0x270579F49046L;
            long l10 = l ^ 0x3F2453632E1L;
            try {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                bl = this.a(objectArray) != d__.Ghost;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        });
        this.H = new BooleanOption("LockOn", false, "Always look at the player");
        this.I = new BooleanOption("Follow", false, "Follow the player");
        this.J = new BooleanOption("KeepMovement", false, "Keep player movement when you go into freecam");
        this.K = new BooleanOption("SoftReload", true, "Soft reload the world");
        this.L = new BooleanOption("DisableOnTP", true, "Disable when you teleport/chorus/rubberband");
        this.p = true;
    }

    private d__ a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = (l = bb ^ l) ^ 0x7E2723AF44A6L;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l10;
        if (StringDecryptor.a("\u00fd", (Object)lc_.x, (Object)objectArray2, (long)-6593206019358150271L, (long)l) != false) {
            return d__.Ghost;
        }
        return (d__)this.y.a();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void k(Object[] objectArray) {
        long l = (Long)objectArray[0];
        long l10 = l;
        long l11 = l10 ^ 0x6DC56EF633CEL;
        long l12 = l10 ^ 0x3D997572FDFCL;
        CallSite callSite = StringDecryptor.a("r", (long)-301812366344149101L, (long)l);
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = l11;
        boolean bl = r1.a(objectArray2);
        if (callSite == false) {
            block13: {
                try {
                    if (bl) break block13;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray3 = new Object[2];
                objectArray3[1] = l12;
                objectArray3[0] = false;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-407551864203720644L, (long)l);
                return;
            }
            this.P = this.U = nJ.l.player.getYRot();
            this.Q = this.V = nJ.l.player.getXRot();
            this.W = nJ.l.options.getCameraType();
            this.X = nJ.l.options.bobView().get();
            this.M = this.R = nJ.l.player.getX();
            this.N = this.S = nJ.l.player.getEyeY();
            this.O = this.T = nJ.l.player.getZ();
            this.U = this.P;
            this.V = this.Q;
            this.Y = false;
            this.Z = false;
            this.aa = false;
            this.ab = false;
            this.ac = false;
            this.ad = false;
            bl = this.J.a();
        }
        if (l >= 0L && callSite == false) {
            block14: {
                try {
                    if (bl) break block14;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nJ.l.options.keyUp.setDown(false);
                nJ.l.options.keyDown.setDown(false);
                nJ.l.options.keyRight.setDown(false);
                nJ.l.options.keyLeft.setDown(false);
                nJ.l.options.keyJump.setDown(false);
                nJ.l.options.keyShift.setDown(false);
            }
            bl = this.K.a();
        }
        if (!bl) return;
        nJ.l.levelExtractor.allChanged();
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void l() {
        block21: {
            block23: {
                boolean bl;
                block22: {
                    int n;
                    long l;
                    block20: {
                        long l10;
                        block19: {
                            block18: {
                                nJ nJ2;
                                long l11;
                                long l12 = l11 = bb ^ 0x55ECBE4D5BE9L;
                                l10 = l12 ^ 0x28CC25FECD98L;
                                l = l12 ^ 0x6F7749678FE6L;
                                n = di_.b();
                                try {
                                    nJ2 = this;
                                    if (n != 0) break block18;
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
                                    if (nJ2.W == null) break block19;
                                }
                                nJ.l.options.setCameraType(this.W);
                                nJ.l.options.bobView().set(this.X);
                                nJ2 = this;
                            }
                            nJ2.W = null;
                        }
                        try {
                            Object[] objectArray = new Object[1];
                            objectArray[0] = l10;
                            bl = r1.a(objectArray);
                            if (n != 0) break block20;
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
                            if (!bl) break block21;
                        }
                        bl = this.K.a();
                    }
                    try {
                        if (n != 0) break block22;
                    }
                    catch (MatchException matchException) {
                        try {
                            throw new RuntimeException(matchException);
                        }
                        catch (MatchException matchException4) {
                            throw new RuntimeException(matchException4);
                        }
                    }
                    {
                        if (!bl) break block23;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l;
                    bl = r1.b(objectArray);
                }
                try {
                    if (bl) {
                        nJ.l.levelExtractor.allChanged();
                    }
                }
                catch (MatchException matchException) {
                    throw new RuntimeException(matchException);
                }
            }
            nJ.l.options.keyUp.setDown(false);
            nJ.l.options.keyDown.setDown(false);
            nJ.l.options.keyRight.setDown(false);
            nJ.l.options.keyLeft.setDown(false);
            nJ.l.options.keyJump.setDown(false);
            nJ.l.options.keyShift.setDown(false);
        }
    }

    @EventHandler
    public void a(gr_ gr_2) {
        long l = bb ^ 0x2E078AD661E9L;
        long l10 = l ^ 0x166F5C143AE5L;
        try {
            if (nJ.l.gui.screen() instanceof LevelLoadingScreen) {
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                this.m(objectArray);
            }
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        int n;
        long l;
        block25: {
            ClientboundPlayerPositionPacket clientboundPlayerPositionPacket;
            int n10;
            block24: {
                block23: {
                    Packet packet;
                    long l10;
                    block22: {
                        long l11;
                        long l12 = l11 = bb ^ 0x5C54808B70C3L;
                        l = l12 ^ 0x643C56492BCFL;
                        l10 = l12 ^ 0x21741B38E6B2L;
                        Packet packet2 = fV2.c;
                        n10 = di_.c();
                        try {
                            packet = packet2;
                            if (n10 == 0) break block22;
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
                            if (!(packet instanceof ClientboundPlayerPositionPacket)) return;
                        }
                        packet = packet2;
                    }
                    clientboundPlayerPositionPacket = (ClientboundPlayerPositionPacket)packet;
                    try {
                        n = this.L.a().booleanValue();
                        if (n10 == 0) break block23;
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
                        if (n == 0) return;
                    }
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l10;
                    n = r1.a(objectArray) ? 1 : 0;
                }
                try {
                    if (n10 == 0) break block24;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException4) {
                        throw new RuntimeException(matchException4);
                    }
                }
                {
                    if (n == 0) return;
                }
                n = clientboundPlayerPositionPacket.relatives().contains((Object)Relative.X) ? 1 : 0;
            }
            try {
                if (n10 == 0) break block25;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException5) {
                    throw new RuntimeException(matchException5);
                }
            }
            {
                if (n == 0) return;
            }
            double d = nJ.l.player.position().distanceTo(clientboundPlayerPositionPacket.change().position()) - lc_.x.I.a(new Object[0]);
            n = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        }
        try {
            if (n <= 0) return;
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            this.m(objectArray);
            return;
        }
        catch (MatchException matchException) {
            throw new RuntimeException(matchException);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler(priority=3)
    public void a(RotationEvent rotationEvent) {
        long l;
        block29: {
            HitResult hitResult;
            long l10;
            block28: {
                nJ nJ2;
                int n;
                long l11;
                block27: {
                    long l12;
                    long l13 = l12 = bb ^ 0x784FEB37E354L;
                    long l14 = l13 ^ 0x763E11AD388BL;
                    l11 = l13 ^ 0x485CBFDA6870L;
                    l = l13 ^ 0x1CDC6EC91C32L;
                    long l15 = l13 ^ 0x5CB8D7F541F3L;
                    l10 = l13 ^ 0x41E8D2F89CD9L;
                    n = di_.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l15;
                        if (this.a(objectArray) == d__.Ghost) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l15;
                        Object[] objectArray2 = new Object[3];
                        objectArray2[2] = true;
                        objectArray2[1] = l14;
                        objectArray2[0] = this.a((Object[])objectArray).interactMode;
                        if (rotationEvent.b(objectArray2)) {
                            return;
                        }
                    }
                    catch (MatchException matchException) {
                        throw new RuntimeException(matchException);
                    }
                    try {
                        nJ2 = this;
                        if (n != 0) break block27;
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
                        if (nJ2.z.a() == db_.Off) return;
                    }
                    nJ2 = this;
                }
                try {
                    Object[] objectArray = new Object[1];
                    objectArray[0] = l11;
                    if (!nJ2.b(objectArray)) return;
                }
                catch (MatchException matchException) {
                    try {
                        throw new RuntimeException(matchException);
                    }
                    catch (MatchException matchException3) {
                        try {
                            throw new RuntimeException(matchException3);
                        }
                        catch (MatchException matchException4) {
                            throw new RuntimeException(matchException4);
                        }
                    }
                }
                {
                    hitResult = nJ.l.hitResult;
                    if (n != 0) break block28;
                    if (hitResult == null) return;
                }
                hitResult = nJ.l.hitResult;
            }
            try {
                if (hitResult.getLocation() == null) return;
            }
            catch (MatchException matchException) {
                try {
                    throw new RuntimeException(matchException);
                }
                catch (MatchException matchException5) {
                    try {
                        throw new RuntimeException(matchException5);
                    }
                    catch (MatchException matchException6) {
                        throw new RuntimeException(matchException6);
                    }
                }
            }
            {
                if (this.z.a() != db_.Smart) break block29;
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                if (!sH.c(objectArray)) break block29;
                return;
            }
        }
        Object[] objectArray = new Object[2];
        objectArray[1] = l;
        objectArray[0] = nJ.l.hitResult.getLocation();
        float[] fArray = t6.a(objectArray);
        rotationEvent.e = fArray[0];
        rotationEvent.f = fArray[1];
        rotationEvent.b(new Object[]{true});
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
    public boolean b(Object[] objectArray) {
        nJ nJ2;
        CallSite callSite;
        long l;
        block17: {
            long l10 = (Long)objectArray[0];
            long l11 = l10 = bb ^ l10;
            l = l11 ^ 0x1DD6090CFB9DL;
            long l12 = l11 ^ 0x3589F31273EAL;
            callSite = StringDecryptor.a("r", (long)-8125128303797742751L, (long)l10);
            Object[] objectArray2 = new Object[1];
            objectArray2[0] = l12;
            Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-8346506971838889851L, (long)l10);
            if (callSite == false) {
                try {
                    if (object == d__.Ghost) {
                        return false;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                object = this.F.a();
            }
            da_ da_2 = da_.Camera;
            if (callSite == false) {
                try {
                    if (object == da_2) return true;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                nJ2 = x;
                if (l10 <= 0L) break block17;
                object = nJ2.F.a();
                da_2 = da_.Dynamic;
            }
            if (object != da_2) return false;
            nJ2 = x;
        }
        Object[] objectArray3 = new Object[1];
        objectArray3[0] = l;
        boolean bl = nJ2.G.a(new Object[0]).d(objectArray3);
        if (callSite != false) return bl;
        if (bl) return false;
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
    private void a(PostPlayerTickEvent var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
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
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object v36 = null;
        Object v37 = null;
        Object v38 = null;
        boolean v39 = false;
        Object v4 = null;
        Object v40 = null;
        boolean v41 = false;
        Object v42 = null;
        boolean v43 = false;
        Object v44 = null;
        boolean v45 = false;
        Object[] v46 = new Object[0];
        Object[] v47 = new Object[0];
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
        Object[] v6 = new Object[0];
        Object v60 = null;
        Object v61 = null;
        Object v62 = null;
        Object v63 = null;
        Object v64 = null;
        Object v65 = null;
        Object v66 = null;
        Object v67 = null;
        Object v68 = null;
        Object[] v69 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        Object var14_8 = null;
        Object var15_10 = null;
        Object var15_9 = null;
        Object var16_11 = null;
        Object var17_12 = null;
        Object var18_13 = null;
        Object var19_14 = null;
        Object var19_15 = null;
        Object var20_16 = null;
        Object var20_17 = null;
        Object var21_18 = null;
        Object var21_19 = null;
        Object var22_20 = null;
        Object var23_21 = null;
        Object var25_22 = null;
        Object var27_23 = null;
        Object var27_24 = null;
        Object var28_25 = null;
        boolean var29_34 = false;
        long var2_2 = 0L;
        Object var30_26 = null;
        boolean var30_27 = false;
        Object var31_35 = null;
        Object var32_28 = null;
        Object var34_29 = null;
        Object var36_30 = null;
        Object var38_31 = null;
        Object var40_32 = null;
        Object var42_33 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block116: {
            block115: {
                block114: {
                    block113: {
                        block112: {
                            block111: {
                                block110: {
                                    block109: {
                                        block108: {
                                            block107: {
                                                block96: {
                                                    block124: {
                                                        block106: {
                                                            block123: {
                                                                block105: {
                                                                    block122: {
                                                                        block104: {
                                                                            block121: {
                                                                                block103: {
                                                                                    block101: {
                                                                                        block120: {
                                                                                            block100: {
                                                                                                block119: {
                                                                                                    block99: {
                                                                                                        block118: {
                                                                                                            block98: {
                                                                                                                block117: {
                                                                                                                    block97: {
                                                                                                                        block95: {
                                                                                                                            block94: {
                                                                                                                                v0 = var2_2 = nJ.bb ^ 52196528821882L;
                                                                                                                                var4_3 = v0 ^ 82672352252161L;
                                                                                                                                var6_4 = v0 ^ 87376667395294L;
                                                                                                                                var8_5 = v0 ^ 113196918504947L;
                                                                                                                                var10_6 = v0 ^ 9072370517089L;
                                                                                                                                var12_7 = v0 ^ 67261558877950L;
                                                                                                                                var14_8 = di_.b();
                                                                                                                                try {
                                                                                                                                    v1 = this.W.isFirstPerson();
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
                                                                                                                                    if (v1) break block94;
                                                                                                                                }
                                                                                                                                nJ.l.options.setCameraType(CameraType.FIRST_PERSON);
                                                                                                                            }
                                                                                                                            nJ.l.options.bobView().set(false);
                                                                                                                            try {
                                                                                                                                try {
                                                                                                                                    if (!nJ.l.getCameraEntity().isInWall()) break block95;
                                                                                                                                }
                                                                                                                                catch (MatchException v4) {
                                                                                                                                    throw new RuntimeException(v4);
                                                                                                                                }
                                                                                                                                nJ.l.getCameraEntity().noPhysics = true;
                                                                                                                            }
                                                                                                                            catch (MatchException v5) {
                                                                                                                                throw new RuntimeException(v5);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        try {
                                                                                                                            v6 = new Object[1];
                                                                                                                            v6[0] = var4_3;
                                                                                                                            v7 = this.a(v6);
                                                                                                                        }
                                                                                                                        catch (MatchException v8) {
                                                                                                                            throw new RuntimeException(v8);
                                                                                                                        }
                                                                                                                        if (!v7) { /* pseudo: GOTO lbl394 */ }
                                                                                                                        var15_9 = this.Y;
                                                                                                                        var16_11 = this.Z;
                                                                                                                        var17_12 = this.aa;
                                                                                                                        var18_13 = this.ab;
                                                                                                                        try {
                                                                                                                            v9 = kd_.x;
                                                                                                                        }
                                                                                                                        catch (MatchException v10) {
                                                                                                                            try {
                                                                                                                                throw new RuntimeException(v10);
                                                                                                                            }
                                                                                                                            catch (MatchException v11) {
                                                                                                                                throw new RuntimeException(v11);
                                                                                                                            }
                                                                                                                        }
                                                                                                                        {
                                                                                                                            v12 = new Object[1];
                                                                                                                            v12[0] = var12_7;
                                                                                                                            if (!v9.b(v12)) break block96;
                                                                                                                        }
                                                                                                                        v13 = new Object[2];
                                                                                                                        v13[1] = var8_5;
                                                                                                                        v13[0] = Float.valueOf(1.0f);
                                                                                                                        var19_14 = kd_.x.b(v13);
                                                                                                                        v14 = new Object[2];
                                                                                                                        v14[1] = Float.valueOf(1.0f);
                                                                                                                        v14[0] = var6_4;
                                                                                                                        var20_16 = this.b(v14);
                                                                                                                        try {
                                                                                                                            if (!var15_9) break block97;
                                                                                                                        }
                                                                                                                        catch (MatchException v15) {
                                                                                                                            throw new RuntimeException(v15);
                                                                                                                        }
                                                                                                                        v16 = 1;
                                                                                                                        break block117;
                                                                                                                    }
                                                                                                                    v16 = 0;
                                                                                                                }
                                                                                                                try {
                                                                                                                    if (!var16_11) break block98;
                                                                                                                }
                                                                                                                catch (MatchException v17) {
                                                                                                                    throw new RuntimeException(v17);
                                                                                                                }
                                                                                                                v18 = 1;
                                                                                                                break block118;
                                                                                                            }
                                                                                                            v18 = 0;
                                                                                                        }
                                                                                                        var21_18 = v16 - v18;
                                                                                                        try {
                                                                                                            if (!var18_13) break block99;
                                                                                                        }
                                                                                                        catch (MatchException v19) {
                                                                                                            throw new RuntimeException(v19);
                                                                                                        }
                                                                                                        v20 = 1;
                                                                                                        break block119;
                                                                                                    }
                                                                                                    v20 = 0;
                                                                                                }
                                                                                                try {
                                                                                                    if (!var17_12) break block100;
                                                                                                }
                                                                                                catch (MatchException v21) {
                                                                                                    throw new RuntimeException(v21);
                                                                                                }
                                                                                                v22 = 1;
                                                                                                break block120;
                                                                                            }
                                                                                            v22 = 0;
                                                                                        }
                                                                                        var22_20 = v20 - v22;
                                                                                        try {
                                                                                            v23 = var21_18;
                                                                                        }
                                                                                        catch (MatchException v24) {
                                                                                            try {
                                                                                                throw new RuntimeException(v24);
                                                                                            }
                                                                                            catch (MatchException v25) {
                                                                                                try {
                                                                                                    throw new RuntimeException(v25);
                                                                                                }
                                                                                                catch (MatchException v26) {
                                                                                                    try {
                                                                                                        throw new RuntimeException(v26);
                                                                                                    }
                                                                                                    catch (MatchException v27) {
                                                                                                        throw new RuntimeException(v27);
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        {
                                                                                            if (v23 != 0.0f) break block101;
                                                                                            if (var22_20 == 0.0f) break block96;
                                                                                        }
                                                                                    }
                                                                                    var23_21 = (double)var22_20 * Math.cos(Math.toRadians(var19_14)) - (double)var21_18 * Math.sin(Math.toRadians(var19_14));
                                                                                    var25_22 = (double)var21_18 * Math.cos(Math.toRadians(var19_14)) + (double)var22_20 * Math.sin(Math.toRadians(var19_14));
                                                                                    var27_23 = null;
                                                                                    var28_25 = Math.max(Math.abs(var21_18), Math.abs(var22_20));
                                                                                    for (var30_26 = -var28_25; var30_26 <= var28_25; var30_26 += var28_25) {
                                                                                        for (var32_28 = -var28_25; var32_28 <= var28_25; var32_28 += var28_25) {
                                                                                            block102: {
                                                                                                var34_29 = var32_28 * Math.cos(Math.toRadians(var20_16)) - var30_26 * Math.sin(Math.toRadians(var20_16));
                                                                                                var36_30 = var30_26 * Math.cos(Math.toRadians(var20_16)) + var32_28 * Math.sin(Math.toRadians(var20_16));
                                                                                                var38_31 = var34_29 - var23_21;
                                                                                                var40_32 = var36_30 - var25_22;
                                                                                                var42_33 = Math.sqrt(var38_31 * var38_31 + var40_32 * var40_32);
                                                                                                try {
                                                                                                    try {
                                                                                                        v28 = var27_23;
                                                                                                    }
                                                                                                    catch (MatchException v29) {
                                                                                                        throw new RuntimeException(v29);
                                                                                                    }
                                                                                                }
                                                                                                catch (MatchException v30) {
                                                                                                    try {
                                                                                                        throw new RuntimeException(v30);
                                                                                                    }
                                                                                                    catch (MatchException v31) {
                                                                                                        try {
                                                                                                            throw new RuntimeException(v31);
                                                                                                        }
                                                                                                        catch (MatchException v32) {
                                                                                                            try {
                                                                                                                throw new RuntimeException(v32);
                                                                                                            }
                                                                                                            catch (MatchException v33) {
                                                                                                                throw new RuntimeException(v33);
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                                {
                                                                                                    if (v28 == null) break block102;
                                                                                                    v34 = var27_23[0];
                                                                                                    v35 = var42_33;
                                                                                                }
                                                                                                if (!(v34 > v35)) continue;
                                                                                            }
                                                                                            v36 = new double[3];
                                                                                            v36[0] = var42_33;
                                                                                            v36[1] = var30_26;
                                                                                            v36[2] = var32_28;
                                                                                            var27_23 = v36;
                                                                                        }
                                                                                    }
                                                                                    try {
                                                                                        if (var27_23 == null) break block96;
                                                                                    }
                                                                                    catch (MatchException v37) {
                                                                                        throw new RuntimeException(v37);
                                                                                    }
                                                                                    try {
                                                                                        if (!(var27_23[1] > 0.0)) break block103;
                                                                                    }
                                                                                    catch (MatchException v38) {
                                                                                        throw new RuntimeException(v38);
                                                                                    }
                                                                                    v39 = true;
                                                                                    break block121;
                                                                                }
                                                                                v39 = false;
                                                                            }
                                                                            var15_9 = v39;
                                                                            try {
                                                                                if (!(var27_23[1] < 0.0)) break block104;
                                                                            }
                                                                            catch (MatchException v40) {
                                                                                throw new RuntimeException(v40);
                                                                            }
                                                                            v41 = true;
                                                                            break block122;
                                                                        }
                                                                        v41 = false;
                                                                    }
                                                                    var16_11 = v41;
                                                                    try {
                                                                        if (!(var27_23[2] > 0.0)) break block105;
                                                                    }
                                                                    catch (MatchException v42) {
                                                                        throw new RuntimeException(v42);
                                                                    }
                                                                    v43 = true;
                                                                    break block123;
                                                                }
                                                                v43 = false;
                                                            }
                                                            var18_13 = v43;
                                                            try {
                                                                if (!(var27_23[2] < 0.0)) break block106;
                                                            }
                                                            catch (MatchException v44) {
                                                                throw new RuntimeException(v44);
                                                            }
                                                            v45 = true;
                                                            break block124;
                                                        }
                                                        v45 = false;
                                                    }
                                                    var17_12 = v45;
                                                }
                                                v46 = new Object[2];
                                                v46[1] = Float.valueOf(1.0f);
                                                v46[0] = var6_4;
                                                var19_15 = Vec3.directionFromRotation(0.0f, this.b(v46));
                                                v47 = new Object[2];
                                                v47[1] = Float.valueOf(1.0f);
                                                v47[0] = var6_4;
                                                var20_17 = Vec3.directionFromRotation(0.0f, this.b(v47) + 90.0f);
                                                var21_19 = 0.0;
                                                var23_21 = 0.0;
                                                var25_22 = 0.0;
                                                var27_24 = 1.0;
                                                try {
                                                    if (!nJ.l.options.keySprint.isDown()) break block107;
                                                }
                                                catch (MatchException v48) {
                                                    throw new RuntimeException(v48);
                                                }
                                                var27_24 = 1.2;
                                            }
                                            var29_34 = false;
                                            try {
                                                if (!var15_9) break block108;
                                            }
                                            catch (MatchException v49) {
                                                throw new RuntimeException(v49);
                                            }
                                            var21_19 += var19_15.x * var27_24 * this.A.a(new Object[0]);
                                            var25_22 += var19_15.z * var27_24 * this.A.a(new Object[0]);
                                            var29_34 = true;
                                        }
                                        try {
                                            if (!var16_11) break block109;
                                        }
                                        catch (MatchException v50) {
                                            throw new RuntimeException(v50);
                                        }
                                        var21_19 -= var19_15.x * var27_24 * this.A.a(new Object[0]);
                                        var25_22 -= var19_15.z * var27_24 * this.A.a(new Object[0]);
                                        var29_34 = true;
                                    }
                                    var30_27 = false;
                                    try {
                                        if (!var17_12) break block110;
                                    }
                                    catch (MatchException v51) {
                                        throw new RuntimeException(v51);
                                    }
                                    var21_19 += var20_17.x * var27_24 * this.A.a(new Object[0]);
                                    var25_22 += var20_17.z * var27_24 * this.A.a(new Object[0]);
                                    var30_27 = true;
                                }
                                try {
                                    if (!var18_13) break block111;
                                }
                                catch (MatchException v52) {
                                    throw new RuntimeException(v52);
                                }
                                var21_19 -= var20_17.x * var27_24 * this.A.a(new Object[0]);
                                var25_22 -= var20_17.z * var27_24 * this.A.a(new Object[0]);
                                var30_27 = true;
                            }
                            try {
                                try {
                                    if (!var29_34) break block112;
                                }
                                catch (MatchException v53) {
                                    throw new RuntimeException(v53);
                                }
                            }
                            catch (MatchException v54) {
                                try {
                                    throw new RuntimeException(v54);
                                }
                                catch (MatchException v55) {
                                    throw new RuntimeException(v55);
                                }
                            }
                            {
                                v56 = var30_27;
                            }
                            if (v56) {
                                var31_35 = 1.0 / Math.sqrt(2.0);
                                var21_19 *= var31_35;
                                var25_22 *= var31_35;
                            }
                        }
                        try {
                            if (!this.ac) break block113;
                        }
                        catch (MatchException v57) {
                            throw new RuntimeException(v57);
                        }
                        var23_21 += var27_24 * this.B.a(new Object[0]);
                    }
                    try {
                        v58 = this.ad;
                    }
                    catch (MatchException v59) {
                        throw new RuntimeException(v59);
                    }
                    if (v58) {
                        var23_21 -= var27_24 * this.B.a(new Object[0]);
                    }
                    this.R = this.M;
                    this.S = this.N;
                    this.T = this.O;
                    this.M += var21_19;
                    this.N += var23_21;
                    try {
                        this.O += var25_22;
                        break block114;
lbl394:
                        // 1 sources

                        this.R = this.M;
                        this.S = this.N;
                        this.T = this.O;
                        this.U = this.P;
                        v60 = this;
                    }
                    catch (MatchException v61) {
                        throw new RuntimeException(v61);
                    }
                    v60.V = this.Q;
                }
                try {
                    v62 = this.I.a();
                }
                catch (MatchException v63) {
                    try {
                        throw new RuntimeException(v63);
                    }
                    catch (MatchException v64) {
                        throw new RuntimeException(v64);
                    }
                }
                {
                    if (!v62) break block115;
                }
                this.M += nJ.l.player.getX() - nJ.l.player.xo;
                this.N += nJ.l.player.getY() - nJ.l.player.yo;
                this.O += nJ.l.player.getZ() - nJ.l.player.zo;
            }
            try {
                v65 = this.H.a();
            }
            catch (MatchException v66) {
                throw new RuntimeException(v66);
            }
            try {
                if (!v65) break block116;
                this.U = this.P;
                v67 = this;
            }
            catch (MatchException v68) {
                throw new RuntimeException(v68);
            }
            v67.V = this.Q;
            v69 = new Object[3];
            v69[2] = var10_6;
            v69[1] = nJ.l.player.position().add(0.0, (double)nJ.l.player.getBbHeight() * 0.5, 0.0);
            v69[0] = new Vec3(this.M, this.N, this.O);
            var15_10 = t6.b(v69);
            this.P = var15_10[0];
            this.Q = var15_10[1];
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(f2 f22) {
        block13: {
            block15: {
                nJ nJ2;
                long l;
                block14: {
                    long l10 = bb ^ 0x2EB56DF3747BL;
                    l = l10 ^ 0x22D84BB8C50CL;
                    int n = di_.b();
                    try {
                        if (!this.C.a().booleanValue()) break block13;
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
                                    throw new RuntimeException(matchException4);
                                }
                            }
                        }
                    }
                    {
                        if (nJ.l.gui.screen() != null) break block13;
                        Object[] objectArray = new Object[2];
                        objectArray[1] = l;
                        objectArray[0] = Mth.clamp(this.A.a(new Object[0]) + f22.d * this.D.a(new Object[0]), this.A.p, this.A.q);
                        this.A.c(objectArray);
                        nJ2 = this;
                        if (n != 0) break block14;
                    }
                    if (!nJ2.E.a().booleanValue()) break block15;
                    nJ2 = this;
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = Mth.clamp(this.B.a(new Object[0]) + f22.d * this.D.a(new Object[0]), this.B.p, this.B.q);
                nJ2.B.c(objectArray);
            }
            f22.a(new Object[0]);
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
    public void a(f0 var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object v15 = null;
        Object v16 = null;
        Object v17 = null;
        Object v18 = null;
        Object v19 = null;
        Object[] v2 = new Object[0];
        Object[] v20 = new Object[0];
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
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        Object var12_8 = null;
        Object var13_9 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block85: {
            block84: {
                block83: {
                    v0 = var2_2 = nJ.bb ^ 132657482515527L;
                    var4_3 = v0 ^ 31812313154364L;
                    var6_4 = v0 ^ 6073648730678L;
                    var8_5 = v0 ^ 94395766938628L;
                    v1 = v0 ^ 64773868598479L;
                    var10_6 = (int)(v1 >>> 32);
                    var11_7 = (int)(v1 << 32 >>> 48);
                    var12_8 = (int)(v1 << 48 >>> 48);
                    var13_9 = di_.b();
                    try {
                        v2 = new Object[1];
                        v2[0] = var6_4;
                        v3 = r1.a(v2);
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
                        if (v3) break block83;
                    }
                    v6 = new Object[2];
                    v6[1] = var8_5;
                    v6[0] = false;
                    this.n(v6);
                    return;
                }
                v7 = new Object[1];
                v7[0] = var4_3;
                try {
                    try {
                        if (this.a(v7)) break block84;
                    }
                    catch (MatchException v8) {
                        throw new RuntimeException(v8);
                    }
                    this.Y = false;
                    this.Z = false;
                    this.aa = false;
                    this.ab = false;
                    this.ac = false;
                    this.ad = false;
                    return;
                }
                catch (MatchException v9) {
                    throw new RuntimeException(v9);
                }
            }
            try {
                if (!this.J.a().booleanValue()) {
                    nJ.l.options.keyUp.setDown(false);
                    nJ.l.options.keyDown.setDown(false);
                    nJ.l.options.keyRight.setDown(false);
                    nJ.l.options.keyLeft.setDown(false);
                    nJ.l.options.keyJump.setDown(false);
                    nJ.l.options.keyShift.setDown(false);
                }
            }
            catch (MatchException v10) {
                throw new RuntimeException(v10);
            }
            try {
                v11 = nJ.l;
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
                        try {
                            throw new RuntimeException(v14);
                        }
                        catch (MatchException v15) {
                            try {
                                throw new RuntimeException(v15);
                            }
                            catch (MatchException v16) {
                                throw new RuntimeException(v16);
                            }
                        }
                    }
                }
            }
            {
                if (v11.gui.screen() == null || var1_1.g == dJ.Release) break block85;
            }
            if (nl_.x.m(new Object[0]) == false) return;
            try {
                try {
                    if (nl_.x.H.a() == cG.Off) return;
                }
                catch (MatchException v17) {
                    throw new RuntimeException(v17);
                }
                v18 = nl_.x;
            }
            catch (MatchException v19) {
                throw new RuntimeException(v19);
            }
            try {
                v20 = new Object[4];
                v20[3] = (int)((short)var12_8);
                v20[2] = nJ.l.gui.screen();
                v20[1] = var11_7;
                v20[0] = var10_6;
                if (!v18.f(v20)) {
                    return;
                }
            }
            catch (MatchException v21) {
                throw new RuntimeException(v21);
            }
        }
        try {
            try {
                if (!nJ.l.options.keyUp.matches(var1_1.f)) { /* pseudo: GOTO lbl162 */ }
            }
            catch (MatchException v22) {
                throw new RuntimeException(v22);
            }
        }
        catch (MatchException v23) {
            try {
                throw new RuntimeException(v23);
            }
            catch (MatchException v24) {
                throw new RuntimeException(v24);
            }
        }
        {
            v25 = this;
            v26 = var1_1.g != dJ.Release;
        }
        try {
            v25.Y = v26;
            var1_1.a(new Object[0]);
            return;
lbl162:
            // 1 sources

            v27 = nJ.l.options.keyDown.matches(var1_1.f);
        }
        catch (MatchException v28) {
            throw new RuntimeException(v28);
        }
        try {
            try {
                if (!v27) { /* pseudo: GOTO lbl191 */ }
            }
            catch (MatchException v29) {
                throw new RuntimeException(v29);
            }
        }
        catch (MatchException v30) {
            try {
                throw new RuntimeException(v30);
            }
            catch (MatchException v31) {
                throw new RuntimeException(v31);
            }
        }
        {
            v32 = this;
            v33 = var1_1.g != dJ.Release;
        }
        try {
            v32.Z = v33;
            var1_1.a(new Object[0]);
            return;
lbl191:
            // 1 sources

            v34 = nJ.l.options.keyRight.matches(var1_1.f);
        }
        catch (MatchException v35) {
            throw new RuntimeException(v35);
        }
        try {
            try {
                if (!v34) { /* pseudo: GOTO lbl220 */ }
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
                throw new RuntimeException(v38);
            }
        }
        {
            v39 = this;
            v40 = var1_1.g != dJ.Release;
        }
        try {
            v39.aa = v40;
            var1_1.a(new Object[0]);
            return;
lbl220:
            // 1 sources

            v41 = nJ.l.options.keyLeft.matches(var1_1.f);
        }
        catch (MatchException v42) {
            throw new RuntimeException(v42);
        }
        try {
            try {
                if (!v41) { /* pseudo: GOTO lbl249 */ }
            }
            catch (MatchException v43) {
                throw new RuntimeException(v43);
            }
        }
        catch (MatchException v44) {
            try {
                throw new RuntimeException(v44);
            }
            catch (MatchException v45) {
                throw new RuntimeException(v45);
            }
        }
        {
            v46 = this;
            v47 = var1_1.g != dJ.Release;
        }
        try {
            v46.ab = v47;
            var1_1.a(new Object[0]);
            return;
lbl249:
            // 1 sources

            v48 = nJ.l.options.keyJump.matches(var1_1.f);
        }
        catch (MatchException v49) {
            throw new RuntimeException(v49);
        }
        try {
            try {
                if (!v48) { /* pseudo: GOTO lbl278 */ }
            }
            catch (MatchException v50) {
                throw new RuntimeException(v50);
            }
        }
        catch (MatchException v51) {
            try {
                throw new RuntimeException(v51);
            }
            catch (MatchException v52) {
                throw new RuntimeException(v52);
            }
        }
        {
            v53 = this;
            v54 = var1_1.g != dJ.Release;
        }
        try {
            v53.ac = v54;
            var1_1.a(new Object[0]);
            return;
lbl278:
            // 1 sources

            v55 = nJ.l.options.keyShift.matches(var1_1.f);
        }
        catch (MatchException v56) {
            throw new RuntimeException(v56);
        }
        try {
            if (v55 == false) return;
        }
        catch (MatchException v57) {
            try {
                throw new RuntimeException(v57);
            }
            catch (MatchException v58) {
                throw new RuntimeException(v58);
            }
        }
        {
            this.ad = var1_1.g != dJ.Release;
        }
        var1_1.a(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(f1 var1_1) {
        long v0 = 0L;
        long v1 = 0L;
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
        Object[] v2 = new Object[0];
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
        Object[] v6 = new Object[0];
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        Object var10_6 = null;
        Object var11_7 = null;
        Object var12_8 = null;
        Object var13_9 = null;
        Object var14_10 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block83: {
            block82: {
                block81: {
                    v0 = var2_2 = nJ.bb ^ 85027855033765L;
                    var4_3 = v0 ^ 45205816812254L;
                    var6_4 = v0 ^ 53281429386196L;
                    var8_5 = v0 ^ 105731746381286L;
                    v1 = v0 ^ 16608544855341L;
                    var10_6 = (int)(v1 >>> 32);
                    var11_7 = (int)(v1 << 32 >>> 48);
                    var12_8 = (int)(v1 << 48 >>> 48);
                    var13_9 = di_.c();
                    try {
                        v2 = new Object[1];
                        v2[0] = var6_4;
                        v3 = r1.a(v2);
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
                        if (v3) break block81;
                    }
                    v6 = new Object[2];
                    v6[1] = var8_5;
                    v6[0] = false;
                    this.n(v6);
                    return;
                }
                v7 = new Object[1];
                v7[0] = var4_3;
                try {
                    try {
                        if (this.a(v7)) break block82;
                    }
                    catch (MatchException v8) {
                        throw new RuntimeException(v8);
                    }
                    this.Y = false;
                    this.Z = false;
                    this.aa = false;
                    this.ab = false;
                    this.ac = false;
                    this.ad = false;
                    return;
                }
                catch (MatchException v9) {
                    throw new RuntimeException(v9);
                }
            }
            try {
                if (!this.J.a().booleanValue()) {
                    nJ.l.options.keyUp.setDown(false);
                    nJ.l.options.keyDown.setDown(false);
                    nJ.l.options.keyRight.setDown(false);
                    nJ.l.options.keyLeft.setDown(false);
                    nJ.l.options.keyJump.setDown(false);
                    nJ.l.options.keyShift.setDown(false);
                }
            }
            catch (MatchException v10) {
                throw new RuntimeException(v10);
            }
            try {
                if (nJ.l.gui.screen() == null) break block83;
            }
            catch (MatchException v11) {
                try {
                    throw new RuntimeException(v11);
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
            }
            {
                if (var1_1.f == dJ.Release) break block83;
                v15 = nl_.x;
            }
            if (v15.m(new Object[0]) == false) return;
            try {
                try {
                    if (nl_.x.H.a() == cG.Off) return;
                }
                catch (MatchException v16) {
                    throw new RuntimeException(v16);
                }
                v17 = nl_.x;
            }
            catch (MatchException v18) {
                throw new RuntimeException(v18);
            }
            try {
                v19 = new Object[4];
                v19[3] = (int)((short)var12_8);
                v19[2] = nJ.l.gui.screen();
                v19[1] = var11_7;
                v19[0] = var10_6;
                if (!v17.f(v19)) {
                    return;
                }
            }
            catch (MatchException v20) {
                throw new RuntimeException(v20);
            }
        }
        var14_10 = new MouseButtonEvent(0.0, 0.0, var1_1.e);
        try {
            v21 = nJ.l.options.keyUp.matchesMouse(var14_10);
        }
        catch (MatchException v22) {
            try {
                throw new RuntimeException(v22);
            }
            catch (MatchException v23) {
                try {
                    throw new RuntimeException(v23);
                }
                catch (MatchException v24) {
                    throw new RuntimeException(v24);
                }
            }
        }
        {
            if (!v21) { /* pseudo: GOTO lbl160 */ }
            v25 = this;
            v26 = var1_1.f != dJ.Release;
        }
        try {
            v25.Y = v26;
            var1_1.a(new Object[0]);
            return;
lbl160:
            // 1 sources

            v27 = nJ.l.options.keyDown.matchesMouse(var14_10);
        }
        catch (MatchException v28) {
            throw new RuntimeException(v28);
        }
        try {
            try {
                if (!v27) { /* pseudo: GOTO lbl189 */ }
            }
            catch (MatchException v29) {
                throw new RuntimeException(v29);
            }
        }
        catch (MatchException v30) {
            try {
                throw new RuntimeException(v30);
            }
            catch (MatchException v31) {
                throw new RuntimeException(v31);
            }
        }
        {
            v32 = this;
            v33 = var1_1.f != dJ.Release;
        }
        try {
            v32.Z = v33;
            var1_1.a(new Object[0]);
            return;
lbl189:
            // 1 sources

            v34 = nJ.l.options.keyRight.matchesMouse(var14_10);
        }
        catch (MatchException v35) {
            throw new RuntimeException(v35);
        }
        try {
            try {
                if (!v34) { /* pseudo: GOTO lbl218 */ }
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
                throw new RuntimeException(v38);
            }
        }
        {
            v39 = this;
            v40 = var1_1.f != dJ.Release;
        }
        try {
            v39.aa = v40;
            var1_1.a(new Object[0]);
            return;
lbl218:
            // 1 sources

            v41 = nJ.l.options.keyLeft.matchesMouse(var14_10);
        }
        catch (MatchException v42) {
            throw new RuntimeException(v42);
        }
        try {
            try {
                if (!v41) { /* pseudo: GOTO lbl247 */ }
            }
            catch (MatchException v43) {
                throw new RuntimeException(v43);
            }
        }
        catch (MatchException v44) {
            try {
                throw new RuntimeException(v44);
            }
            catch (MatchException v45) {
                throw new RuntimeException(v45);
            }
        }
        {
            v46 = this;
            v47 = var1_1.f != dJ.Release;
        }
        try {
            v46.ab = v47;
            var1_1.a(new Object[0]);
            return;
lbl247:
            // 1 sources

            v48 = nJ.l.options.keyJump.matchesMouse(var14_10);
        }
        catch (MatchException v49) {
            throw new RuntimeException(v49);
        }
        try {
            try {
                if (!v48) { /* pseudo: GOTO lbl276 */ }
            }
            catch (MatchException v50) {
                throw new RuntimeException(v50);
            }
        }
        catch (MatchException v51) {
            try {
                throw new RuntimeException(v51);
            }
            catch (MatchException v52) {
                throw new RuntimeException(v52);
            }
        }
        {
            v53 = this;
            v54 = var1_1.f != dJ.Release;
        }
        try {
            v53.ac = v54;
            var1_1.a(new Object[0]);
            return;
lbl276:
            // 1 sources

            v55 = nJ.l.options.keyShift.matchesMouse(var14_10);
        }
        catch (MatchException v56) {
            throw new RuntimeException(v56);
        }
        try {
            if (v55 == false) return;
        }
        catch (MatchException v57) {
            try {
                throw new RuntimeException(v57);
            }
            catch (MatchException v58) {
                throw new RuntimeException(v58);
            }
        }
        {
            this.ad = var1_1.f != dJ.Release;
        }
        var1_1.a(new Object[0]);
    }

    @EventHandler
    private void a(gn_ gn_2) {
        gn_2.a(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    public double c(Object[] objectArray) {
        float f = ((Float)objectArray[0]).floatValue();
        return Mth.lerp((double)f, this.T, this.O);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     */
    static {
        bb = 36754639641193L;
        fb = new HashMap(13);
        long l = bb ^ 0x2B710833FAA5L;
        Cipher cipher = Cipher.getInstance("DES/CBC/NoPadding");
        SecretKeyFactory secretKeyFactory = SecretKeyFactory.getInstance("DES");
        byte[] byArray = new byte[8];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(l >>> 56);
        int n = 1;
        while (true) {
            if (n >= 8) {
                cipher.init(2, (Key)secretKeyFactory.generateSecret(new DESKeySpec(byArray2)), new IvParameterSpec(new byte[8]));
                long l10 = 3479941705928511169L;
                byte[] byArray3 = cipher.doFinal(new byte[]{(byte)(l10 >>> 56), (byte)(l10 >>> 48), (byte)(l10 >>> 40), (byte)(l10 >>> 32), (byte)(l10 >>> 24), (byte)(l10 >>> 16), (byte)(l10 >>> 8), (byte)l10});
                jb = ((long)byArray3[0] & 0xFFL) << 56 | ((long)byArray3[1] & 0xFFL) << 48 | ((long)byArray3[2] & 0xFFL) << 40 | ((long)byArray3[3] & 0xFFL) << 32 | ((long)byArray3[4] & 0xFFL) << 24 | ((long)byArray3[5] & 0xFFL) << 16 | ((long)byArray3[6] & 0xFFL) << 8 | (long)byArray3[7] & 0xFFL;
                x = new nJ();
                return;
            }
            byArray2 = byArray2;
            byArray2[n] = (byte)(l << n * 8 >>> 56);
            ++n;
        }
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

