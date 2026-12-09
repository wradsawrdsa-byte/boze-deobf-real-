/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.DoubleOption;
import dev.boze.client.MinecraftAccess;
import dev.boze.client.ModeOption;
import dev.boze.client.Option;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.aM;
import dev.boze.client.aU;
import dev.boze.client.aV;
import dev.boze.client.aW;
import dev.boze.client.aX;
import dev.boze.client.dP;
import dev.boze.client.j3;
import dev.boze.client.lL;
import dev.boze.client.lg_;
import dev.boze.client.mixin.ClientPlayerInteractionManagerAccessor;
import dev.boze.client.oG;
import dev.boze.client.oI;
import dev.boze.client.sq_;
import dev.boze.client.tB;
import dev.boze.client.tW;
import dev.boze.client.tx_;
import dev.boze.client.u9;
import dev.boze.client.uf_;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.protocol.game.ServerboundPlayerActionPacket;
import net.minecraft.network.protocol.game.ServerboundSwingPacket;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class oH
implements MinecraftAccess,
j3 {
    public final ModeOption a;
    public final BooleanOption b;
    public final ModeOption c;
    public final ModeOption d;
    public final BooleanOption e;
    public final BooleanOption f;
    public final BooleanOption g;
    public final BooleanOption h;
    public final BooleanOption i;
    public final DoubleOption j;
    public final DoubleOption k;
    public final BooleanOption m;
    public final DoubleOption n;
    public final BooleanOption o;
    public final BooleanOption p;
    private final ModeOption q;
    private final Option[] r;
    private final lL s;
    public final List t;
    private int u;
    private int v;
    private boolean w;
    private int x;
    public final List y;
    private final Timer z;
    public int A;
    private boolean B;
    private BlockPos C;
    private Direction D;
    private static final long E = 80215810025962L;
    private static final Map H = new HashMap(13);

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void a(Object[] objectArray) {
        LocalPlayer localPlayer;
        long l;
        String string;
        block6: {
            long l10 = (Long)objectArray[0];
            string = (String)objectArray[1];
            l = (l10 = E ^ l10) ^ 0x34B525DADADBL;
            CallSite callSite = StringDecryptor.a("r", (long)4409766793924044372L, (long)l10);
            if (!lL.y) return;
            try {
                localPlayer = oH.l.player;
                if (callSite == null) break block6;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (localPlayer == null) {
                return;
            }
            localPlayer = oH.l.player;
        }
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = l;
        objectArray2[1] = new Object[0];
        objectArray2[0] = "[AutoMine.Miner @" + localPlayer.tickCount + "] " + string;
        ChatUtility.c(objectArray2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    @Override
    // removed duplicate method

    public oH(long l, lL lL2) {
        long l10 = l = E ^ l;
        long l11 = l10 ^ 0x4F1C9D9133AEL;
        long l12 = l10 ^ 0x3FE890987D91L;
        long l13 = l10 ^ 0xC687912B6C2L;
        long l14 = l10 ^ 0xB9FABA64A74L;
        long l15 = l10 ^ 0x3F62C472892EL;
        this.a = new ModeOption("AntiCheat", RotationMode.Grim, "The anti-cheat mode to use\n - Grim: For 2b2t, grim cc, etc.\n - NCP: For cc, 6b6t, etc.");
        this.b = new BooleanOption("MultiTask", false, l12, "Whether or not to multi-task", (Option)this.a);
        this.c = new ModeOption("Bypass", aV.Off, "Mining bypass mode\n - Off: Simple packet mining (start + stop only)\n - Strong: Packet-based mining with extra bypass packets\n - Strict: Vanilla mining\n", l11, (Option)this.a);
        this.d = new ModeOption("ItemReset", aW.Delay, "Reset mining if using an item\n - Off: Don't reset\n - On: Reset\n - Delay: Don't reset, but delay swap until done using item\n - Post: When done eating after a mine completes, send extra packet\n", l11, (Option)this.a);
        this.e = new BooleanOption("SwapReset", false, "Reset mining on item swap", l14, () -> {
            boolean bl;
            long l = E ^ 0x22531F0453D5L;
            try {
                bl = this.c.a() != aV.Strict;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a);
        this.f = new BooleanOption("AllowAbort", true, "Allow aborting current mine to mine another block\nThis doesn't work on some servers\n", l14, () -> {
            boolean bl;
            long l = E ^ 0x17FF395F0B7AL;
            try {
                bl = this.a.a() == RotationMode.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a);
        this.g = new BooleanOption("Rotate", true, "Whether or not to rotate to the block when mining", l14, () -> {
            boolean bl;
            long l = E ^ 0x331B9A334A71L;
            try {
                bl = this.a.a() == RotationMode.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a);
        this.h = new BooleanOption("StrictDirection", true, l12, "Only mine blocks from sides you could in vanilla", (Option)this.a);
        this.i = new BooleanOption("FarReach", false, "Bypass for Duration 0.7 on Grim\nTry this if normal AutoMine doesn't work\n", l14, () -> {
            boolean bl;
            long l = E ^ 0x41AC46390F41L;
            try {
                bl = this.a.a() == RotationMode.Grim;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a);
        this.j = new DoubleOption("Range", 4.5, 0.0, 6.0, 0.1, "The maximum range to mine blocks at", l15, this.a);
        this.k = new DoubleOption("WallsRange", 4.5, 0.0, 6.0, 0.1, "Max range to mine blocks through walls", () -> {
            boolean bl;
            long l = E ^ 0x2B8818B5AC32L;
            try {
                bl = this.a.a() == RotationMode.NCP;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a, l13);
        this.m = new BooleanOption("RangeAbort", true, l12, "Abort mining if block goes out of range\nOn some servers, you can keep mining blocks out of range\n", (Option)this.a);
        this.n = new DoubleOption("Duration", 1.0, 0.7, 1.0, 0.05, "Mining duration\nLower values are faster but won't work on most servers", () -> {
            boolean bl;
            long l = E ^ 0x26D72238E15L;
            try {
                bl = this.c.a() != aV.Strict;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a, l13);
        this.o = new BooleanOption("IgnoreAir", false, l12, "Vanilla mining is slower when you're not standing on ground\nThis setting allows you to mine at full speed even when not standing on ground\nThis won't work on all servers\n", (Option)this.a);
        this.p = new BooleanOption("DoubleMine", false, "Allows you to mine two blocks at once\nOnly intended for Grim and probably won't work on other anticheats\n", l14, () -> {
            boolean bl;
            long l = E ^ 0x7FF5385B8FB4L;
            try {
                bl = this.c.a() != aV.Strict;
            }
            catch (MatchException matchException) {
                throw new RuntimeException(matchException);
            }
            return bl;
        }, this.a);
        this.q = new ModeOption("Await", aU.Off, "Wait for blocks to break before swapping back\n - Off: Don't wait\n - Dynamic: Wait when uncertain\n - Always: Always wait\nTry turning this on, if AutoMine is failing\n", l11, (Option)this.a);
        this.r = new Option[]{this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.m, this.n, this.o, this.p, this.q};
        this.t = new ArrayList();
        this.u = 0;
        this.v = 0;
        this.x = -1;
        this.y = new ArrayList();
        this.z = new Timer();
        this.A = -1;
        this.B = false;
        this.C = null;
        this.D = null;
        this.s = lL2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void b(Object[] objectArray) {
        long l;
        oG oG2;
        long l10;
        block19: {
            Object[] objectArray2;
            oH oH2;
            block20: {
                long l11;
                block21: {
                    l10 = (Long)objectArray[0];
                    oG2 = (oG)objectArray[1];
                    long l12 = l10 = E ^ l10;
                    long l13 = l12 ^ 0x2AC262E8728FL;
                    long l14 = l12 ^ 0xADB41F79AD8L;
                    long l15 = l12 ^ 0x51DF161CB8D7L;
                    int n = (int)(l15 >>> 48);
                    long l16 = l15 << 16 >>> 16;
                    l11 = l12 ^ 0x5E1F14E0322AL;
                    l = l12 ^ 0x1070EEE48B21L;
                    Object[] objectArray3 = StringDecryptor.a("r", (long)-1848796099451339471L, (long)l10);
                    Object[] objectArray4 = new Object[2];
                    objectArray4[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.b>" + oG2.a.toShortString();
                    objectArray4[0] = l13;
                    StringDecryptor.a("r", (Object)objectArray4, (long)-1977426534989010438L, (long)l10);
                    Object[] objectArray5 = objectArray3;
                    Object[] objectArray6 = new Object[2];
                    objectArray6[1] = l14;
                    objectArray6[0] = oG2.a;
                    Object object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)-1907158894426568931L, (long)l10);
                    if (objectArray5 != null) {
                        block18: {
                            try {
                                if (object == false) break block18;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray7 = new Object[2];
                            objectArray7[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.b>";
                            objectArray7[0] = l13;
                            StringDecryptor.a("r", (Object)objectArray7, (long)-1977426534989010438L, (long)l10);
                            return;
                        }
                        Object[] objectArray8 = new Object[2];
                        objectArray8[1] = l16;
                        objectArray8[0] = (int)((char)n);
                        object = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-1784749845989658189L, (long)l10);
                    }
                    if (objectArray5 != null) {
                        try {
                            if (object == false) break block19;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        oH2 = this;
                        objectArray2 = objectArray5;
                        if (l10 < 0L) break block20;
                        if (objectArray2 == null) break block21;
                        object = oH2.t.isEmpty();
                    }
                    if (object != false) break block19;
                    oH2 = this;
                }
                Object[] objectArray9 = new Object[2];
                objectArray9[1] = l11;
                objectArray2 = objectArray9;
                objectArray9[0] = (oI)this.t.get(0);
            }
            StringDecryptor.a("\u00fd", (Object)oH2, (Object)objectArray2, (long)-1730213085512459491L, (long)l10);
        }
        oI oI2 = new oI(this, oG2);
        Object[] objectArray10 = new Object[1];
        objectArray10[0] = l;
        StringDecryptor.a("\u00fd", (Object)oI2, (Object)objectArray10, (long)-1935437116931808779L, (long)l10);
        this.t.add(oI2);
    }

    private void c(Object[] objectArray) {
        block9: {
            boolean bl;
            long l;
            long l10;
            long l11;
            oI oI2;
            block7: {
                block8: {
                    oI2 = (oI)objectArray[0];
                    l11 = (Long)objectArray[1];
                    long l12 = l11 = E ^ l11;
                    l10 = l12 ^ 0x3C29C4D4E94FL;
                    l = l12 ^ 0x146477506712L;
                    CallSite callSite = StringDecryptor.a("r", (long)9049938738581317361L, (long)l11);
                    bl = oI2.i;
                    if (callSite == null) break block7;
                    if (!bl) break block8;
                    return;
                }
                if (l11 <= 0L) break block9;
                bl = oI2.g;
            }
            if (!bl) {
                Object[] objectArray2 = new Object[3];
                objectArray2[2] = l;
                objectArray2[1] = oI2.a.b;
                objectArray2[0] = oI2.a.a;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)8982319492567530779L, (long)l11);
                oI2.g = true;
            }
            oI2.i = true;
            this.v = 0;
            Object[] objectArray3 = new Object[2];
            objectArray3[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.c>" + oI2.a.a.toShortString() + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.c>" + this.v + "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.c>";
            objectArray3[0] = l10;
            StringDecryptor.a("r", (Object)objectArray3, (long)9173502453024354874L, (long)l11);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    public void d(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = E ^ l;
        Iterator iterator = this.t.iterator();
        CallSite callSite = StringDecryptor.a("r", (long)-3671284278328682902L, (long)l);
        while (iterator.hasNext()) {
            oI oI2 = (oI)iterator.next();
            oI2.b = 0.0f;
            oI2.c = -1;
            oI2.e = 0;
            oI2.f = false;
            oI2.g = false;
            oI2.h = false;
            oI2.i = false;
            if (callSite != null) continue;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e(Object[] var1_1) {
        long v0 = 0L;
        long v1 = 0L;
        Object v10 = null;
        Object v11 = null;
        Object[] v12 = new Object[0];
        Object[] v13 = new Object[0];
        Object[] v14 = new Object[0];
        Object v15 = null;
        Object v16 = null;
        Object[] v17 = new Object[0];
        Object[] v18 = new Object[0];
        Object[] v19 = new Object[0];
        Object v2 = null;
        Object[] v20 = new Object[0];
        Object v21 = null;
        Object v22 = null;
        Object v23 = null;
        Object[] v24 = new Object[0];
        Object[] v26 = new Object[0];
        Object[] v27 = new Object[0];
        Object[] v28 = new Object[0];
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object v30 = null;
        Object v31 = null;
        Object v33 = null;
        Object v34 = null;
        Object v35 = null;
        Object[] v37 = new Object[0];
        Object[] v38 = new Object[0];
        Object[] v39 = new Object[0];
        Object[] v4 = new Object[0];
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v44 = null;
        Object[] v47 = new Object[0];
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object[] v52 = new Object[0];
        Object[] v53 = new Object[0];
        Object[] v54 = new Object[0];
        Object[] v55 = new Object[0];
        Object[] v56 = new Object[0];
        Object[] v57 = new Object[0];
        Object[] v58 = new Object[0];
        Object[] v59 = new Object[0];
        Object[] v60 = new Object[0];
        Object[] v61 = new Object[0];
        Object v62 = null;
        Object v63 = null;
        Object v64 = null;
        Object[] v65 = new Object[0];
        Object v66 = null;
        Object v67 = null;
        Object v68 = null;
        Object v7 = null;
        Object[] v70 = new Object[0];
        Object[] v71 = new Object[0];
        Object v72 = null;
        Object v73 = null;
        Object v74 = null;
        Object v76 = null;
        Object v77 = null;
        Object v78 = null;
        Object v79 = null;
        Object v8 = null;
        Object[] v82 = new Object[0];
        Object v83 = null;
        Object[] v86 = new Object[0];
        Object[] v87 = new Object[0];
        Object[] v88 = new Object[0];
        Object[] v89 = new Object[0];
        Object[] v9 = new Object[0];
        Object v90 = null;
        Object v91 = null;
        Object v92 = null;
        Object[] v94 = new Object[0];
        Object[] v95 = new Object[0];
        Object v96 = null;
        Object[] v97 = new Object[0];
        Object[] v98 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        long var20_11 = 0L;
        long var22_12 = 0L;
        long var24_13 = 0L;
        long var26_14 = 0L;
        long var28_15 = 0L;
        long var2_2 = 0L;
        Object var30_16 = null;
        Object var31_17 = null;
        Object var32_18 = null;
        long var33_19 = 0L;
        long var35_20 = 0L;
        long var37_21 = 0L;
        long var39_22 = 0L;
        long var41_23 = 0L;
        long var43_24 = 0L;
        long var45_25 = 0L;
        long var47_26 = 0L;
        long var49_27 = 0L;
        long var4_3 = 0L;
        long var51_28 = 0L;
        long var53_29 = 0L;
        long var55_30 = 0L;
        long var57_31 = 0L;
        Object var59_32 = null;
        Object var60_33 = null;
        Object var60_34 = null;
        boolean var61_36 = false;
        Object var62_37 = null;
        Object var63_38 = null;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block184: {
            block183: {
                block173: {
                    var2_2 = (Long)var1_1[0];
                    v0 = var2_2 = oH.E ^ var2_2;
                    var4_3 = v0 ^ 93480394680926L;
                    var6_4 = v0 ^ 56610374923204L;
                    var8_5 = v0 ^ 101518868917229L;
                    var10_6 = v0 ^ 85855113219183L;
                    var12_7 = v0 ^ 139112828284269L;
                    var14_8 = v0 ^ 133943531267073L;
                    var16_9 = v0 ^ 108732432543071L;
                    var18_10 = v0 ^ 108112385644843L;
                    var20_11 = v0 ^ 85243478883817L;
                    var22_12 = v0 ^ 75058433808491L;
                    var24_13 = v0 ^ 79222390594139L;
                    var26_14 = v0 ^ 75383986683741L;
                    var28_15 = v0 ^ 128553822693857L;
                    v1 = v0 ^ 83380805747544L;
                    var30_16 = (int)(v1 >>> 48);
                    var31_17 = (int)(v1 << 16 >>> 48);
                    var32_18 = (int)(v1 << 32 >>> 32);
                    var33_19 = v0 ^ 89153253512115L;
                    var35_20 = v0 ^ 132423465383224L;
                    var37_21 = v0 ^ 92028002423404L;
                    var39_22 = v0 ^ 69478004645507L;
                    var41_23 = v0 ^ 115556358494024L;
                    var43_24 = v0 ^ 139251280391523L;
                    var45_25 = v0 ^ 23754392327417L;
                    var47_26 = v0 ^ 125840882078983L;
                    var49_27 = v0 ^ 88617456534044L;
                    var51_28 = v0 ^ 131054473717594L;
                    var53_29 = v0 ^ 97805372200122L;
                    var55_30 = v0 ^ 36965491983622L;
                    var57_31 = v0 ^ 125856083249902L;
                    var59_32 = StringDecryptor.a("r", (long)5899375638208285368L, (long)var2_2);
                    try {
                        if (this.v <= 0) break block173;
                    }
                    catch (MatchException v2) {
                        throw v2;
                    }
                    catch (MatchException v3) {
                        throw v3;
                    }
                    --this.v;
                }
                v4 = new Object[1];
                v4[0] = var33_19;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v4, (long)5813368696060598719L, (long)var2_2);
                if (this.e.a().booleanValue()) {
                    v5 = this;
                }
lbl56:
                // 4 sources

                while (true) {
                    block175: {
                        block174: {
                            try {
                                if (this.c.a() != aV.Strict) break block174;
                            }
                            catch (MatchException v7) {
                                throw v7;
                            }
                            catch (MatchException v8) {
                                throw v8;
                            }
                            v9 = new Object[1];
                            v9[0] = var28_15;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)v9, (long)5838663632775089500L, (long)var2_2);
                            return;
                        }
                        if (this.d.a() == aW.On) {
                            try {
                                if (!oH.l.player.isUsingItem()) break block175;
                            }
                            catch (MatchException v10) {
                                throw v10;
                            }
                            catch (MatchException v11) {
                                throw v11;
                            }
                            v12 = new Object[1];
                            v12[0] = var35_20;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)v12, (long)6009622573201368458L, (long)var2_2);
                            return;
                        }
                    }
                    var60_34 = new ArrayList<Iterator<E>>();
                    for (Iterator<E> var62_37 : this.t) {
                        block179: {
                            block178: {
                                block177: {
                                    if (var62_37.e == 0) {
                                        block176: {
                                            v13 = new Object[1];
                                            v13[0] = var10_6;
                                            StringDecryptor.a("\u00fd", (Object)var62_37, (Object)v13, (long)5877709536738554500L, (long)var2_2);
                                            v14 = new Object[2];
                                            v14[1] = var62_37;
                                            v14[0] = var39_22;
                                            var63_38 = StringDecryptor.a("\u00fd", (Object)this, (Object)v14, (long)5945997157872066292L, (long)var2_2);
                                            try {
                                                if (var63_38 != aX.Instant) break block176;
                                            }
                                            catch (MatchException v15) {
                                                throw v15;
                                            }
                                            catch (MatchException v16) {
                                                throw v16;
                                            }
                                            var62_37.b = 1.0f;
                                            this.y.add(var62_37);
                                            v17 = new Object[1];
                                            v17[0] = var43_24;
                                            StringDecryptor.a("\u00fd", var62_37, (Object)v17, (long)5946732860931741575L, (long)var2_2);
                                            continue;
                                        }
                                        if (var63_38 == aX.Normal) {
                                            v18 = new Object[2];
                                            v18[1] = var62_37;
                                            v18[0] = var22_12;
                                            StringDecryptor.a("\u00fd", (Object)this, (Object)v18, (long)5805092180601032295L, (long)var2_2);
                                            continue;
                                        }
                                        if (var63_38 == aX.Fail) {
                                            var60_34.add(var62_37);
                                            v19 = new Object[1];
                                            v19[0] = var49_27;
                                            StringDecryptor.a("\u00fd", var62_37, (Object)v19, (long)5942950261706767474L, (long)var2_2);
                                            continue;
                                        }
                                        if (var63_38 != aX.Retry) continue;
                                        v20 = new Object[1];
                                        v20[0] = var12_7;
                                        StringDecryptor.a("\u00fd", var62_37, (Object)v20, (long)5947856822544107439L, (long)var2_2);
                                        continue;
                                    }
                                    if (!(var62_37.b < 1.0f)) {
                                        try {
                                            v21 = this;
                                        }
                                        catch (MatchException v22) {
                                            throw v22;
                                        }
                                        catch (MatchException v23) {
                                            throw v23;
                                        }
                                        v24 = new Object[4];
                                        v24[3] = var62_37;
                                        v24[2] = var32_18;
                                        v24[1] = (int)((char)var31_17);
                                        v24[0] = (int)((char)var30_16);
                                        if (StringDecryptor.a("\u00fd", (Object)v21, (Object)v24, (long)5945678323767272267L, (long)var2_2) != false) break block177;
                                    }
                                    ++var62_37.e;
                                    v26 = new Object[2];
                                    v26[1] = var62_37;
                                    v26[0] = var4_3;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v26, (long)5890412708433255284L, (long)var2_2);
                                    v27 = new Object[2];
                                    v27[1] = var62_37;
                                    v27[0] = var22_12;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)v27, (long)5805092180601032295L, (long)var2_2);
                                    if (!this.m.a().booleanValue()) continue;
                                    v28 = new Object[2];
                                    v28[1] = var24_13;
                                    v28[0] = var62_37.a.a;
                                    if (StringDecryptor.a("r", (Object)v28, (long)5778099077732911067L, (long)var2_2) != false) continue;
                                    var60_34.add(var62_37);
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[]{var62_37}, (long)5818726990799970560L, (long)var2_2);
                                    v29 = new Object[1];
                                    v29[0] = var57_31;
                                    StringDecryptor.a("\u00fd", var62_37, (Object)v29, (long)5957954034018414621L, (long)var2_2);
                                    continue;
                                }
                                try {
                                    if (this.d.a() != aW.Delay) break block178;
                                }
                                catch (MatchException v30) {
                                    throw v30;
                                }
                                catch (MatchException v31) {
                                    throw v31;
                                }
                                if (oH.l.player.isUsingItem()) {
                                    return;
                                }
                            }
                            if (this.d.a() == aW.Post) {
                                try {
                                    v33 = oH.l.player.isUsingItem();
                                }
                                catch (MatchException v34) {
                                    throw v34;
                                }
                                catch (MatchException v35) {
                                    throw v35;
                                }
                                if (!v33) break block179;
                                v37 = new Object[3];
                                v37[2] = var20_11;
                                v37[1] = var62_37.a.b;
                                v37[0] = var62_37.a.a;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)v37, (long)5993628927183831515L, (long)var2_2);
                            }
                        }
                        this.y.add(var62_37);
                        v38 = new Object[1];
                        v38[0] = var41_23;
                        StringDecryptor.a("\u00fd", var62_37, (Object)v38, (long)5915481946813318120L, (long)var2_2);
                        v39 = new Object[2];
                        v39[1] = var53_29;
                        v39[0] = var62_37;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)v39, (long)5906721961914647467L, (long)var2_2);
                    }
                    this.t.removeAll(this.y);
                    this.t.removeAll(var60_34);
                    if (this.t.isEmpty()) {
                        block181: {
                            try {
                                v40 = this.y.isEmpty();
                            }
                            catch (MatchException v41) {
                                throw v41;
                            }
                            catch (MatchException v42) {
                                throw v42;
                            }
                            if (!v40) { /* pseudo: break block180 */ }
                            v44 = this;
                            if (!v44.w) break block181;
                            v47 = new Object[2];
                            v47[1] = "Dynamic await disabled";
                            v47[0] = var55_30;
                            StringDecryptor.a("r", (Object)v47, (long)5982977506353929843L, (long)var2_2);
                        }
                        this.w = false;
                    } else {
                        if (this.t.size() > 1) {
                            block182: {
                                try {
                                    v48 = this;
                                }
                                catch (MatchException v49) {
                                    throw v49;
                                }
                                catch (MatchException v50) {
                                    throw v50;
                                }
                                if (v48.w) break block182;
                                v52 = new Object[2];
                                v52[1] = "Dynamic await enabled";
                                v52[0] = var55_30;
                                StringDecryptor.a("r", (Object)v52, (long)5982977506353929843L, (long)var2_2);
                            }
                            this.w = true;
                        }
                    }
                    if (this.y.isEmpty() != false) return;
                    if (this.t.isEmpty() == false) return;
                    var61_36 = true;
                    for (Object var63_38 : this.y) {
                        v53 = new Object[2];
                        v53[1] = var63_38;
                        v53[0] = var45_25;
                        if (StringDecryptor.a("\u00fd", (Object)this, (Object)v53, (long)5869375196246842324L, (long)var2_2) != false) continue;
                        var61_36 = false;
                        v54 = new Object[1];
                        v54[0] = var14_8;
                        if (tB.a(v54) != lL.x) {
                            v55 = new Object[1];
                            v55[0] = var37_21;
                            v56 = new Object[3];
                            v56[2] = var47_26;
                            v56[1] = (dP)this.s.L.a();
                            v56[0] = var63_38.a.a;
                            v57 = new Object[5];
                            v57[4] = var6_4;
                            v57[3] = tx_.a(v56);
                            v57[2] = (dP)this.s.L.a();
                            v57[1] = (int)StringDecryptor.a("\u00fd", (Object)this.s, (Object)v55, (long)5921035339127563340L, (long)var2_2);
                            v57[0] = this.s;
                            tB.e(v57);
                            v58 = new Object[1];
                            v58[0] = var8_5;
                            StringDecryptor.a("\u00fd", (Object)var63_38, (Object)v58, (long)5825566326813468620L, (long)var2_2);
                            continue;
                        }
                        if (!((dP)this.s.L.a()).swapBack) continue;
                        v59 = new Object[1];
                        v59[0] = var37_21;
                        v60 = new Object[1];
                        v60[0] = var51_28;
                        v61 = new Object[5];
                        v61[4] = var6_4;
                        v61[3] = tB.b(v60);
                        v61[2] = (dP)this.s.L.a();
                        v61[1] = (int)StringDecryptor.a("\u00fd", (Object)this.s, (Object)v59, (long)5921035339127563340L, (long)var2_2);
                        v61[0] = this.s;
                        tB.e(v61);
                    }
                    if (var61_36 == false) return;
                    try {
                        v62 = this;
                    }
                    catch (MatchException v63) {
                        throw v63;
                    }
                    catch (MatchException v64) {
                        throw v64;
                    }
                    v65 = new Object[1];
                    v65[0] = var16_9;
                    if (StringDecryptor.a("\u00fd", (Object)v62, (Object)v65, (long)5834130586792188994L, (long)var2_2) != false) {
                        try {
                            v66 = this.t;
                        }
                        catch (MatchException v67) {
                            throw v67;
                        }
                        catch (MatchException v68) {
                            throw v68;
                        }
                        if (v66.isEmpty() == false) return;
                    }
                    var62_37 = this.y.iterator();
                    while (true) {
                        if (!var62_37.hasNext()) {
                            this.y.clear();
                            v70 = new Object[2];
                            v70[1] = var26_14;
                            v70[0] = this.s;
                            tB.i(v70);
                            v71 = new Object[2];
                            v71[1] = "All tasks completed, swapping back";
                            v71[0] = var55_30;
                            StringDecryptor.a("r", (Object)v71, (long)5982977506353929843L, (long)var2_2);
                            StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)6003693611585299455L, (long)var2_2);
                            return;
                        }
                        var63_38 = (oI)var62_37.next();
                        try {
                            v72 = this.s.A.f.a();
                        }
                        catch (MatchException v73) {
                            throw v73;
                        }
                        catch (MatchException v74) {
                            throw v74;
                        }
                        if (!v72.booleanValue()) continue;
                        this.s.A.p.putIfAbsent(var63_38.a.a, System.currentTimeMillis());
                    }
                    break;
                }
                if (v5.t.isEmpty()) { /* pseudo: GOTO lbl56 */ }
                var60_33 = oH.l.player.getInventory().getSelectedSlot();
                try {
                    if (this.x != -1) {
                    }
                    break block183;
                }
                catch (MatchException v76) {
                    throw v76;
                }
                catch (MatchException v77) {
                    throw v77;
                }
                catch (MatchException v78) {
                    throw v78;
                }
                v79 = var60_33;
                if (v79 == this.x) break block183;
                v82 = new Object[1];
                v82[0] = var18_10;
                v83 = tB.c(v82);
                if (v83) break block183;
                v86 = new Object[2];
                v86[1] = "SwapReset: slot changed " + this.x + " -> " + var60_33;
                v86[0] = var55_30;
                StringDecryptor.a("r", (Object)v86, (long)5982977506353929843L, (long)var2_2);
                v87 = new Object[1];
                v87[0] = var35_20;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v87, (long)6009622573201368458L, (long)var2_2);
            }
            v88 = new Object[1];
            v88[0] = var18_10;
            if (tB.c(v88)) {
                try {
                    v89 = new Object[1];
                    v89[0] = var14_8;
                    v90 = tB.a(v89);
                }
                catch (MatchException v91) {
                    throw v91;
                }
                catch (MatchException v92) {
                    throw v92;
                }
                if (v90 == this.s) break block184;
                v94 = new Object[1];
                v94[0] = var14_8;
                if (tB.a(v94) != null) {
                    v95 = new Object[1];
                    v95[0] = var14_8;
                    v96 = tB.a((Object[])v95).c;
                } else {
                    v96 = "null";
                }
                v97 = new Object[2];
                v97[1] = "SwapReset: external swap from " + v96;
                v97[0] = var55_30;
                StringDecryptor.a("r", (Object)v97, (long)5982977506353929843L, (long)var2_2);
                v98 = new Object[1];
                v98[0] = var35_20;
                StringDecryptor.a("\u00fd", (Object)this, (Object)v98, (long)6009622573201368458L, (long)var2_2);
            }
        }
        this.x = var60_33;
        // pseudo: while (true)
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f(Object[] objectArray) {
        Direction direction;
        BlockPos blockPos;
        block150: {
            int n;
            long l;
            long l10;
            long l11;
            long l12;
            long l13;
            block148: {
                int n10;
                long l14;
                block149: {
                    long l15;
                    long l16;
                    block146: {
                        oI oI2;
                        long l17;
                        long l18;
                        long l19;
                        long l20;
                        block144: {
                            long l21;
                            long l22;
                            long l23;
                            block140: {
                                block141: {
                                    long l24;
                                    block142: {
                                        l13 = (Long)objectArray[0];
                                        long l25 = l13 = E ^ l13;
                                        long l26 = l25 ^ 0x6D0A6A3293B8L;
                                        l24 = l25 ^ 0x446FCBAE3533L;
                                        l12 = l25 ^ 0x6FAD0657D267L;
                                        l23 = l25 ^ 0x32F6DFA5E88L;
                                        l20 = l25 ^ 0x5506F9801743L;
                                        l11 = l25 ^ 0xF63577AB3CFL;
                                        l22 = l25 ^ 0x42BA01292D68L;
                                        l16 = l25 ^ 0x4E6C6B20150CL;
                                        l21 = l25 ^ 0x7E66AF94CB14L;
                                        l10 = l25 ^ 0x45CDDEAAE40AL;
                                        l19 = l25 ^ 0x7198BD743DE2L;
                                        l = l25 ^ 0x4B2E89692751L;
                                        l18 = l25 ^ 0x741290401A50L;
                                        l14 = l25 ^ 0x1D814537C50DL;
                                        l17 = l25 ^ 0x4E68D1118AE5L;
                                        l15 = l25 ^ 0x7890458C7F56L;
                                        CallSite callSite = StringDecryptor.a("r", (long)5896890853763091123L, (long)l13);
                                        Object[] objectArray2 = new Object[1];
                                        objectArray2[0] = l26;
                                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)5811332475387009460L, (long)l13);
                                        CallSite callSite2 = callSite;
                                        try {
                                            if (!oH.l.player.isUsingItem()) break block140;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        Enum enum_ = this.d.a();
                                        aW aW2 = aW.On;
                                        if (enum_ != aW2) break block141;
                                        oH oH2 = this;
                                        if (oH2.A == -1) break block142;
                                        Object[] objectArray3 = new Object[2];
                                        objectArray3[1] = l15;
                                        objectArray3[0] = this.s;
                                        tB.i(objectArray3);
                                        this.A = -1;
                                    }
                                    Object[] objectArray4 = new Object[1];
                                    objectArray4[0] = l24;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)6011544623915541889L, (long)l13);
                                    return;
                                }
                                if (this.d.a() == aW.Delay) {
                                    return;
                                }
                            }
                            if (this.t.isEmpty()) {
                                block143: {
                                    int n11;
                                    try {
                                        n11 = this.A;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    if (n11 == -1) break block143;
                                    Object[] objectArray5 = new Object[2];
                                    objectArray5[1] = l15;
                                    objectArray5[0] = this.s;
                                    tB.i(objectArray5);
                                    this.A = -1;
                                    Object[] objectArray6 = new Object[2];
                                    objectArray6[1] = "Strict: swapped back (no tasks)";
                                    objectArray6[0] = l14;
                                    StringDecryptor.a("r", (Object)objectArray6, (long)5984424396781248120L, (long)l13);
                                }
                                if (!this.y.isEmpty()) {
                                    for (oI oI3 : this.y) {
                                        Boolean bl;
                                        try {
                                            bl = this.s.A.f.a();
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        catch (MatchException matchException) {
                                            throw matchException;
                                        }
                                        if (!bl.booleanValue()) continue;
                                        this.s.A.p.putIfAbsent(oI3.a.a, System.currentTimeMillis());
                                    }
                                    this.y.clear();
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)6006213761795482612L, (long)l13);
                                }
                                return;
                            }
                            oI2 = (oI)this.t.get(0);
                            oG oG2 = oI2.a;
                            blockPos = oG2.a;
                            direction = oG2.b;
                            try {
                                if (oI2.b != 0.0f) break block144;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            Object[] objectArray7 = new Object[2];
                            objectArray7[1] = blockPos;
                            objectArray7[0] = l21;
                            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray7, (long)5827481338937986456L, (long)l13);
                            if (callSite == false) break block144;
                            Object[] objectArray8 = new Object[1];
                            objectArray8[0] = l22;
                            StringDecryptor.a("\u00fd", (Object)oI2, (Object)objectArray8, (long)5948188685962418060L, (long)l13);
                            Object[] objectArray9 = new Object[2];
                            objectArray9[1] = oI2;
                            objectArray9[0] = l23;
                            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)5949062652826312447L, (long)l13);
                            this.y.add(oI2);
                            this.t.remove(0);
                            return;
                        }
                        if (oH.l.level.getBlockState(blockPos).isAir()) {
                            block145: {
                                Enum enum_;
                                try {
                                    enum_ = this.d.a();
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (enum_ != aW.Post) break block145;
                                boolean bl = oH.l.player.isUsingItem();
                                if (!bl) break block145;
                                Object[] objectArray10 = new Object[3];
                                objectArray10[2] = l19;
                                objectArray10[1] = direction;
                                objectArray10[0] = blockPos;
                                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)5991645537428783568L, (long)l13);
                            }
                            oI2.b = 1.0f;
                            Object[] objectArray11 = new Object[1];
                            objectArray11[0] = l20;
                            StringDecryptor.a("\u00fd", (Object)oI2, (Object)objectArray11, (long)5914140429115737059L, (long)l13);
                            this.y.add(oI2);
                            this.t.remove(0);
                            if (this.t.isEmpty()) {
                                oH oH3;
                                try {
                                    oH3 = this;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (oH3.A != -1) {
                                    Object[] objectArray12 = new Object[2];
                                    objectArray12[1] = l15;
                                    objectArray12[0] = this.s;
                                    tB.i(objectArray12);
                                    this.A = -1;
                                    Object[] objectArray13 = new Object[2];
                                    objectArray13[1] = "Strict: swapped back (task complete)";
                                    objectArray13[0] = l14;
                                    StringDecryptor.a("r", (Object)objectArray13, (long)5984424396781248120L, (long)l13);
                                }
                            }
                            return;
                        }
                        if (this.m.a().booleanValue()) {
                            block147: {
                                CallSite callSite;
                                try {
                                    Object[] objectArray14 = new Object[2];
                                    objectArray14[1] = l18;
                                    objectArray14[0] = blockPos;
                                    callSite = StringDecryptor.a("r", (Object)objectArray14, (long)5774971934831495120L, (long)l13);
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                catch (MatchException matchException) {
                                    throw matchException;
                                }
                                if (callSite != false) break block146;
                                Object[] objectArray15 = new Object[1];
                                objectArray15[0] = l17;
                                StringDecryptor.a("\u00fd", (Object)oI2, (Object)objectArray15, (long)5955407697531039766L, (long)l13);
                                this.t.remove(0);
                                boolean bl = this.t.isEmpty();
                                if (!bl) break block147;
                                oH oH4 = this;
                                if (oH4.A != -1) {
                                    Object[] objectArray16 = new Object[2];
                                    objectArray16[1] = l15;
                                    objectArray16[0] = this.s;
                                    tB.i(objectArray16);
                                    this.A = -1;
                                }
                            }
                            return;
                        }
                    }
                    Object[] objectArray17 = new Object[3];
                    objectArray17[2] = l16;
                    objectArray17[1] = (dP)this.s.L.a();
                    objectArray17[0] = blockPos;
                    n10 = tx_.a(objectArray17);
                    try {
                        if (n10 == -1) break block148;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    int n12 = n10;
                    int n13 = this.A;
                    if (n12 == n13) break block148;
                    int n14 = this.A;
                    if (n14 == -1) break block149;
                    Object[] objectArray18 = new Object[2];
                    objectArray18[1] = l15;
                    objectArray18[0] = this.s;
                    tB.i(objectArray18);
                }
                Object[] objectArray19 = new Object[1];
                objectArray19[0] = l12;
                Object[] objectArray20 = new Object[5];
                objectArray20[4] = l11;
                objectArray20[3] = n10;
                objectArray20[2] = (dP)this.s.L.a();
                objectArray20[1] = (int)StringDecryptor.a("\u00fd", (Object)this.s, (Object)objectArray19, (long)5917873237400265799L, (long)l13);
                objectArray20[0] = this.s;
                if (tB.e(objectArray20)) {
                    this.A = n10;
                    Object[] objectArray21 = new Object[2];
                    objectArray21[1] = "Strict: swapped to slot " + n10;
                    objectArray21[0] = l14;
                    StringDecryptor.a("r", (Object)objectArray21, (long)5984424396781248120L, (long)l13);
                }
                break block150;
            }
            try {
                n = this.A;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (n != -1) {
                boolean bl;
                try {
                    bl = ((dP)this.s.L.a()).swapBack;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                if (!bl) break block150;
                Object[] objectArray22 = new Object[1];
                objectArray22[0] = l10;
                if (tB.a(objectArray22) != this.s) break block150;
                Object[] objectArray23 = new Object[1];
                objectArray23[0] = l12;
                Object[] objectArray24 = new Object[1];
                objectArray24[0] = l;
                Object[] objectArray25 = new Object[5];
                objectArray25[4] = l11;
                objectArray25[3] = tB.b(objectArray24);
                objectArray25[2] = (dP)this.s.L.a();
                objectArray25[1] = (int)StringDecryptor.a("\u00fd", (Object)this.s, (Object)objectArray23, (long)5917873237400265799L, (long)l13);
                objectArray25[0] = this.s;
                tB.e(objectArray25);
            }
        }
        u9.b = true;
        if (oH.l.gameMode.isDestroying()) {
            oH.l.gameMode.continueDestroyBlock(blockPos, direction);
        } else {
            oH.l.gameMode.startDestroyBlock(blockPos, direction);
        }
        l.getConnection().send(new ServerboundSwingPacket(InteractionHand.MAIN_HAND));
        u9.a = true;
        float f = ((ClientPlayerInteractionManagerAccessor)((Object)oH.l.gameMode)).getDestroyProgress();
        oI2.b = Math.min(f, 0.99f);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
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

    private void g(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        Direction direction = (Direction)objectArray[2];
        long l10 = l = E ^ l;
        long l11 = l10 ^ 0x1CCAF4387A12L;
        long l12 = l10 ^ 0x3E968F7DF71DL;
        Object[] objectArray2 = new Object[3];
        objectArray2[2] = direction;
        objectArray2[1] = l11;
        objectArray2[0] = blockPos;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-6559808735469582256L, (long)l);
        Object[] objectArray3 = new Object[3];
        objectArray3[2] = l12;
        objectArray3[1] = direction;
        objectArray3[0] = blockPos;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-6404686028391923080L, (long)l);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void h(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        long l = (Long)objectArray[1];
        Direction direction = (Direction)objectArray[2];
        long l10 = (l = E ^ l) ^ 0x38D55DA2CE16L;
        boolean bl = lg_.U;
        lg_.U = true;
        try {
            Object[] objectArray2 = new Object[4];
            objectArray2[3] = direction;
            objectArray2[2] = l10;
            objectArray2[1] = blockPos;
            objectArray2[0] = ServerboundPlayerActionPacket.Action.START_DESTROY_BLOCK;
            uf_.a(objectArray2);
        }
        finally {
            lg_.U = bl;
        }
    }

    private void i(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        Direction direction = (Direction)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = E ^ l) ^ 0x4F302B060BA9L;
        Object[] objectArray2 = new Object[4];
        objectArray2[3] = direction;
        objectArray2[2] = l10;
        objectArray2[1] = blockPos;
        objectArray2[0] = ServerboundPlayerActionPacket.Action.STOP_DESTROY_BLOCK;
        uf_.a(objectArray2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void j(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        Direction direction = (Direction)objectArray[1];
        long l10 = (Long)objectArray[2];
        long l = (l10 = E ^ l10) ^ 0x6AA8C99924E5L;
        CallSite callSite = StringDecryptor.a("r", (long)-297274425147776839L, (long)l10);
        oH oH2 = this;
        if (callSite != null) {
            if (oH2.i.a() == false) return;
            oH2 = this;
        }
        if (oH2.a.a() != RotationMode.Grim) {
            return;
        }
        BlockPos blockPos2 = blockPos.above(0);
        this.s.ac = true;
        try {
            Object[] objectArray2 = new Object[3];
            objectArray2[2] = direction;
            objectArray2[1] = l;
            objectArray2[0] = blockPos2;
            StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-431898235289364825L, (long)l10);
            return;
        }
        finally {
            this.s.ac = false;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void k(Object[] var1_1) {
        long v0 = 0L;
        Object v1 = null;
        Object[] v10 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        Object var10_7 = null;
        long var2_2 = 0L;
        Object var4_3 = null;
        long var5_4 = 0L;
        long var7_5 = 0L;
        Object var9_6 = null;
        block30: {
            block29: {
                var2_2 = (Long)var1_1[0];
                var4_3 = (oI)var1_1[1];
                v0 = var2_2 = oH.E ^ var2_2;
                var5_4 = v0 ^ 52357646798307L;
                var7_5 = v0 ^ 72136761426015L;
                var9_6 = StringDecryptor.a("r", (long)1327109518237419788L, (long)var2_2);
                v1 = var4_3.h;
                if (var9_6 != null) {
                    try {
                        if (v1 != false) return;
                    }
                    catch (MatchException v2) {
                        throw v2;
                    }
                    catch (MatchException v3) {
                        throw v3;
                    }
                    v1 = var4_3.i;
                }
                if (var9_6 == null) break block29;
                if (v1) {
                    return;
                }
                v4 = this;
                if (var2_2 <= 0L) break block30;
                v1 = v4.i.a();
            }
            if (v1 == false) return;
            v4 = this;
        }
        if (v4.a.a() != RotationMode.Grim) {
            return;
        }
        v5 = var4_3.e;
        v6 = var9_6;
        if (var2_2 > 0L) {
            if (v6 != null) {
                try {
                    if (v5 <= 0) {
                        return;
                    }
                }
                catch (MatchException v7) {
                    throw v7;
                }
                catch (MatchException v8) {
                    throw v8;
                }
                v9 = new Object[2];
                v9[1] = 0;
                v9[0] = var5_4;
                v5 = (int)sq_.b(v9);
            }
            v6 = var9_6;
        }
        if (v6 != null) {
            if (v5 == 0) {
                return;
            }
            var4_3.h = true;
            v5 = var10_7 = 0;
        }
        while (var10_7 < 0) {
            v10 = new Object[3];
            v10[2] = var7_5;
            v10[1] = var4_3.a.b;
            v10[0] = var4_3.a.a;
            StringDecryptor.a("\u00fd", (Object)this, (Object)v10, (long)1179807796720137530L, (long)var2_2);
            ++var10_7;
lbl62:
            // 2 sources

            // pseudo: while (var9_6 == null)
lbl63:
            // 1 sources

lbl64:
        // 2 sources

        if (var2_2 <= 0L) { /* pseudo: GOTO lbl62 */ }
    }

    }
    public void l(Object[] objectArray) {
        oI oI2 = (oI)objectArray[0];
        oH.l.player.connection.send(new ServerboundPlayerActionPacket(ServerboundPlayerActionPacket.Action.ABORT_DESTROY_BLOCK, oI2.a.a, oI2.a.b));
    }

    // removed duplicate method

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
    private void m(Object[] objectArray) {
        block56: {
            oI oI2;
            block57: {
                int n;
                long l;
                oI oI3;
                block55: {
                    CallSite callSite;
                    long l10;
                    block51: {
                        CallSite callSite2;
                        oG oG2;
                        long l11;
                        block54: {
                            block52: {
                                block44: {
                                    block48: {
                                        block49: {
                                            lL lL2;
                                            block53: {
                                                block50: {
                                                    long l12;
                                                    long l13;
                                                    long l14;
                                                    block47: {
                                                        int n10;
                                                        long l15;
                                                        long l16;
                                                        block46: {
                                                            int n11;
                                                            int n12;
                                                            block45: {
                                                                oI3 = (oI)objectArray[0];
                                                                l10 = (Long)objectArray[1];
                                                                long l17 = l10 = E ^ l10;
                                                                l16 = l17 ^ 0x69D28C32D951L;
                                                                l14 = l17 ^ 0x43B254CFEF3CL;
                                                                l13 = l17 ^ 0x6731DBF11A0AL;
                                                                l12 = l17 ^ 0x237C05E28E94L;
                                                                l15 = l17 ^ 0x4C5410B596BDL;
                                                                l = l17 ^ 0x548F1714420DL;
                                                                l11 = l17 ^ 0x19D3A42B760BL;
                                                                long l18 = l17 ^ 0x627339B82857L;
                                                                oG2 = oI3.a;
                                                                callSite = StringDecryptor.a("r", (long)7822430268518873064L, (long)l10);
                                                                Object[] objectArray2 = new Object[3];
                                                                objectArray2[2] = l18;
                                                                objectArray2[1] = (dP)this.s.L.a();
                                                                objectArray2[0] = oG2.a;
                                                                n = n10 = tx_.a(objectArray2);
                                                                if (callSite == null) break block52;
                                                                try {
                                                                    if (n == -1) break block44;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                n12 = n10;
                                                                n11 = oH.l.player.getInventory().getSelectedSlot();
                                                                if (l10 <= 0L) break block45;
                                                                if (n12 != n11) break block46;
                                                                n12 = n10;
                                                                n11 = ((ClientPlayerInteractionManagerAccessor)((Object)oH.l.gameMode)).getCarriedIndex();
                                                            }
                                                            if (n12 == n11) break block44;
                                                        }
                                                        try {
                                                            if (l10 < 0L) break block47;
                                                            Object[] objectArray3 = new Object[1];
                                                            objectArray3[0] = l16;
                                                            if (tB.a(objectArray3) == lL.x) break block47;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        lL2 = this.s;
                                                        if (l10 <= 0L) break block53;
                                                        Object[] objectArray4 = new Object[1];
                                                        objectArray4[0] = l14;
                                                        Object[] objectArray5 = new Object[5];
                                                        objectArray5[4] = l12;
                                                        objectArray5[3] = n10;
                                                        objectArray5[2] = (dP)this.s.L.a();
                                                        objectArray5[1] = (int)StringDecryptor.a("\u00fd", (Object)this.s, (Object)objectArray4, (long)8033205974935312668L, (long)l10);
                                                        objectArray5[0] = lL2;
                                                        tB.e(objectArray5);
                                                        Object[] objectArray6 = new Object[1];
                                                        objectArray6[0] = l15;
                                                        StringDecryptor.a("\u00fd", (Object)oI3, (Object)objectArray6, (long)7892700961919638172L, (long)l10);
                                                        break block50;
                                                    }
                                                    try {
                                                        n = ((dP)this.s.L.a()).swapBack ? 1 : 0;
                                                        callSite2 = callSite;
                                                        if (l10 <= 0L) break block48;
                                                        if (callSite2 == null) break block49;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    catch (MatchException matchException) {
                                                        throw matchException;
                                                    }
                                                    if (n == 0) break block50;
                                                    Object[] objectArray7 = new Object[1];
                                                    objectArray7[0] = l14;
                                                    Object[] objectArray8 = new Object[1];
                                                    objectArray8[0] = l13;
                                                    Object[] objectArray9 = new Object[5];
                                                    objectArray9[4] = l12;
                                                    objectArray9[3] = tB.b(objectArray8);
                                                    objectArray9[2] = (dP)this.s.L.a();
                                                    objectArray9[1] = (int)StringDecryptor.a("\u00fd", (Object)this.s, (Object)objectArray7, (long)8033205974935312668L, (long)l10);
                                                    objectArray9[0] = this.s;
                                                    tB.e(objectArray9);
                                                }
                                                lL2 = this.s;
                                            }
                                            n = ((dP)lL2.L.a()).swapBack ? 1 : 0;
                                        }
                                        callSite2 = callSite;
                                    }
                                    if (l10 <= 0L) break block54;
                                    if (callSite2 == null) break block52;
                                    try {
                                        if (n == 0) break block44;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    oI3.c = this.s.M.a(new Object[0]);
                                }
                                n = oI3.i ? 1 : 0;
                            }
                            if (l10 < 0L) break block55;
                            callSite2 = callSite;
                        }
                        if (callSite2 == null) break block55;
                        try {
                            if (n != 0) break block51;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        Object[] objectArray10 = new Object[3];
                        objectArray10[2] = l11;
                        objectArray10[1] = oG2.b;
                        objectArray10[0] = oG2.a;
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray10, (long)7907923245229599746L, (long)l10);
                        oI3.g = true;
                    }
                    if (l10 < 0L) break block56;
                    oI2 = oI3;
                    if (callSite == null) break block57;
                    n = oI2.c;
                }
                if (n == 0) {
                    Object[] objectArray11 = new Object[2];
                    objectArray11[1] = l;
                    objectArray11[0] = this.s;
                    tB.i(objectArray11);
                }
                oI2 = oI3;
            }
            oI2.d.a(new Object[0]);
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
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    public void n(Object[] objectArray) {
        this.u = 0;
    }

    public void o(Object[] objectArray) {
        BlockPos blockPos = (BlockPos)objectArray[0];
        Direction direction = (Direction)objectArray[1];
        long l = (Long)objectArray[2];
        long l10 = (l = E ^ l) ^ 0x24ED4A9F5105L;
        this.B = true;
        this.C = blockPos;
        this.D = direction;
        Object[] objectArray2 = new Object[2];
        objectArray2[1] = "<UNRESOLVED_ZKM_STRING:dev/boze/client/oH.o>" + blockPos.toShortString();
        objectArray2[0] = l10;
        StringDecryptor.a("r", (Object)objectArray2, (long)-4105933603752686992L, (long)l);
    }

    public void p(Object[] objectArray) {
        this.B = false;
        this.C = null;
        this.D = null;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void q(Object[] objectArray) {
        block35: {
            long l = (Long)objectArray[0];
            long l10 = l = E ^ l;
            long l11 = l10 ^ 0x4A53DEB9E835L;
            long l12 = l10 ^ 0x2A9D8F94899DL;
            long l13 = l10 ^ 0x387F9DD9FF5FL;
            long l14 = l10 ^ 0x5D6E9D624504L;
            long l15 = l10 ^ 0x10322E5D7102L;
            long l16 = l10 ^ 0x6B92B3CE2F5EL;
            CallSite callSite = StringDecryptor.a("r", (long)7748393697261301985L, (long)l);
            boolean bl = this.B;
            if (callSite != null) {
                try {
                    if (!bl) break block35;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = oH.l.player.isUsingItem();
            }
            if (callSite != null) {
                try {
                    if (bl) break block35;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                Object[] objectArray2 = new Object[2];
                objectArray2[1] = "Post-eat remine firing at " + this.C.toShortString();
                objectArray2[0] = l13;
                StringDecryptor.a("r", (Object)objectArray2, (long)7592743202432345130L, (long)l);
                bl = this.s.G.a();
            }
            if (callSite != null) {
                block36: {
                    if (bl) {
                        int n;
                        block37: {
                            Object[] objectArray3 = new Object[3];
                            objectArray3[2] = l16;
                            objectArray3[1] = (dP)this.s.L.a();
                            objectArray3[0] = this.C;
                            n = tx_.a(objectArray3);
                            try {
                                if (n == -1) break block36;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            int n10 = n;
                            if (n10 != oH.l.player.getInventory().getSelectedSlot()) break block37;
                            int n11 = n;
                            if (n11 == ((ClientPlayerInteractionManagerAccessor)((Object)oH.l.gameMode)).getCarriedIndex()) break block36;
                        }
                        Object[] objectArray4 = new Object[1];
                        objectArray4[0] = l11;
                        Object[] objectArray5 = new Object[5];
                        objectArray5[4] = l12;
                        objectArray5[3] = n;
                        objectArray5[2] = (dP)this.s.L.a();
                        objectArray5[1] = (int)StringDecryptor.a("\u00fd", (Object)this.s, (Object)objectArray4, (long)7526262251010301461L, (long)l);
                        objectArray5[0] = this.s;
                        tB.e(objectArray5);
                    }
                }
                Object[] objectArray6 = new Object[3];
                objectArray6[2] = l15;
                objectArray6[1] = this.D;
                objectArray6[0] = this.C;
                StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray6, (long)7689790444145797899L, (long)l);
                bl = this.s.G.a();
            }
            if (bl) {
                Object[] objectArray7 = new Object[2];
                objectArray7[1] = l14;
                objectArray7[0] = this.s;
                tB.i(objectArray7);
            }
            StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)7736890078564616155L, (long)l);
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

