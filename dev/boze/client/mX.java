/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.ChatUtility;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.ModeOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.PostPlayerTickEvent;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.b8;
import dev.boze.client.cj_;
import dev.boze.client.g0;
import dev.boze.client.gA;
import dev.boze.client.gB;
import dev.boze.client.gC;
import dev.boze.client.gZ;
import dev.boze.client.gy_;
import dev.boze.client.pf_;
import dev.boze.client.rE;
import dev.boze.client.rP;
import dev.boze.client.rV;
import dev.boze.client.rv_;
import dev.boze.client.sQ;
import dev.boze.client.sR;
import dev.boze.client.uQ;
import dev.boze.client.uW;
import dev.boze.client.vO;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.invoke.CallSite;
import java.lang.invoke.LambdaMetafactory;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.function.Function;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.player.LocalPlayer;
import org.meteordev.starscript.Script;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class mX
extends Module {
    public static final Set x;
    public static final mX y;
    private final IntOption z;
    private final BooleanOption A;
    private final rV B;
    private final rv_ C;
    private final ModeOption D;
    private final rP E;
    private final rv_ F;
    private final IntOption G;
    private final BooleanOption H;
    private final BooleanOption I;
    private final BooleanOption J;
    private final BooleanOption K;
    private final DoubleOption L;
    private final BooleanOption M;
    private final BooleanOption N;
    private final BooleanOption O;
    private final rE P;
    private final BooleanOption Q;
    private final rE R;
    private final ArrayList S;
    private int T;
    private final ArrayDeque U;
    private final Timer V;
    private final Timer W;
    private final Random X;
    private final Map Y;
    private final Map Z;
    private final HashMap aa;
    private double ab;
    private Double ac;
    private Double ad;
    private int ae;
    private final ArrayDeque af;
    private static final long bb;
    private static final Map fb;

    public mX() {
        long l;
        long l10 = l = bb ^ 0xDA8BDE4DE80L;
        long l11 = l10 ^ 0x4444C5BD5BBDL;
        int n = (int)(l11 >>> 32);
        long l12 = l11 << 32 >>> 32;
        long l13 = l10 ^ 0x777AF7CE6293L;
        long l14 = l10 ^ 0x695D464ECD73L;
        long l15 = l10 ^ 0x3FDE73C5D25FL;
        long l16 = l10 ^ 0x204E037DBEACL;
        long l17 = l10 ^ 0x13CEEAF775FFL;
        long l18 = l10 ^ 0x620B214E65BCL;
        super("Spammer", "Spams messages in chat", ModuleCategory.Misc, l18);
        this.z = new IntOption("TicksExisted", 100, 0, 1000, 1, "Minimum player age (in ticks) before the spammer will send any messages\nApplies to both the file spammer and every per-event trigger");
        this.A = new BooleanOption("File", true, "Toggle for the file spammer (Files list below)\nExists so you can use event-only spammer\n");
        this.B = new rV("Files", new ArrayList(), "Spammer files", this.A::a);
        this.C = new rv_("Delay", new double[]{5.0, 10.0}, 0.1, 100.0, 0.1, "Delay range (seconds) for sending messages\nNew value picked each fire", this.A::a);
        this.D = new ModeOption("Random", cj_.Off, "Line selection order (applies to cyclic AND per-event spammers)\n - Off: Sequential, in file order\n - Random: Random with replacement (lines can repeat back-to-back)\n - Smart: Random without replacement - sends every line once before reshuffling");
        this.E = new rP("Events", "Per-event spammer triggers");
        this.F = new rv_("Cooldown", new double[]{5.0, 10.0}, 0.0, l13, 100.0, 0.1, "Cooldown range (seconds) between event-triggered messages\nNew value picked each fire", this.E);
        this.G = new IntOption("Queue", 0, 0, 50, 1, "Hold up to N events fired during cooldown and send them as it clears\nSet to 0 to disable queueing", () -> {
            boolean bl;
            block3: {
                block2: {
                    long l = bb ^ 0x76B384780735L;
                    long l10 = l ^ 0x3E12FB0CFC73L;
                    String string = b8.b();
                    try {
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l10;
                        if (!(this.F.c(objectArray) > 0.0)) break block2;
                    }
                    catch (MatchException matchException) {
                        throw mX.a((Throwable)matchException);
                    }
                    bl = true;
                    break block3;
                }
                bl = false;
            }
            return bl;
        }, this.E, l15);
        this.H = new BooleanOption("PlayerJoin", false, l16, "Send a line from PlayerJoin.txt when a player joins the server", (Option)this.E);
        this.I = new BooleanOption("PlayerLeave", false, l16, "Send a line from PlayerLeave.txt when a player leaves the server", (Option)this.E);
        this.J = new BooleanOption("BlockMined", false, l16, "Send a line from BlockMined.txt when you mine a block", (Option)this.E);
        this.K = new BooleanOption("BlockPlaced", false, l16, "Send a line from BlockPlaced.txt when you place a block", (Option)this.E);
        this.L = new DoubleOption("Chance", 1.0, 0.0, 1.0, 0.01, "Probability per block to fire BlockMined / BlockPlaced\n(1.0 = always, 0.5 = 50%, 0.0 = never)", () -> {
            boolean bl;
            long l = bb ^ 0x5450F65F53BDL;
            String string = b8.b();
            try {
                bl = this.J.a();
            }
            catch (MatchException matchException) {
                try {
                    throw mX.a((Throwable)matchException);
                }
                catch (MatchException matchException2) {
                    try {
                        throw mX.a((Throwable)matchException2);
                    }
                    catch (MatchException matchException3) {
                        throw mX.a((Throwable)matchException3);
                    }
                }
            }
            {
                if (bl) return true;
                if (this.K.a() == false) return false;
            }
            return true;
        }, this.E, l17);
        this.M = new BooleanOption("TargetKilled", false, l16, "Send a line from TargetKilled.txt when a target dies", (Option)this.E);
        this.N = new BooleanOption("FriendAdded", false, l16, "Send a line from FriendAdded.txt when you friend a player", (Option)this.E);
        this.O = new BooleanOption("BlocksWalked", false, l16, "Send a line from BlocksWalked.txt after walking blocks", (Option)this.E);
        BooleanOption booleanOption = this.O;
        String string = "Random blocks-walked threshold range\nNew value picked each fire";
        int n10 = 1;
        int n11 = 10000;
        int n12 = 1;
        int[] nArray = new int[]{100, 200};
        String string2 = "Range";
        this.P = new rE(n, string2, l12, nArray, n12, n11, n10, string, (Option)booleanOption);
        this.Q = new BooleanOption("BlockCount", false, l16, "Send a line from BlockCount.txt after placing blocks", (Option)this.E);
        booleanOption = this.Q;
        string = "Random blocks-placed threshold range\nNew value picked each fire";
        n10 = 1;
        n11 = 10000;
        n12 = 1;
        nArray = new int[]{100, 200};
        string2 = "Range";
        this.R = new rE(n, string2, l12, nArray, n12, n11, n10, string, (Option)booleanOption);
        this.S = new ArrayList();
        this.T = 0;
        this.U = new ArrayDeque();
        this.V = new Timer();
        this.W = new Timer();
        this.X = new Random();
        this.Y = new HashMap();
        this.Z = new HashMap();
        this.aa = new HashMap();
        this.ab = 0.0;
        this.ac = null;
        this.ad = null;
        this.ae = 0;
        this.af = new ArrayDeque();
        Object[] objectArray = new Object[1];
        objectArray[0] = l14;
        mX.c(objectArray);
        this.Q.f(new Object[]{bl -> {
            long l = bb ^ 0x19637065909AL;
            try {
                if (!bl.booleanValue()) {
                    this.ae = 0;
                }
            }
            catch (MatchException matchException) {
                throw mX.a((Throwable)matchException);
            }
        }});
    }

    @Override
    public void l() {
        this.af.clear();
        this.ae = 0;
        this.ab = 0.0;
        this.ac = null;
        this.ad = null;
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
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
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
        Object[] v26 = new Object[0];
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
        Object[] v36 = new Object[0];
        Object v37 = null;
        Object v38 = null;
        Object v39 = null;
        Object v4 = null;
        Object v40 = null;
        Object v41 = null;
        Object v42 = null;
        Object v43 = null;
        Object[] v44 = new Object[0];
        Object v45 = null;
        Object v46 = null;
        Object v47 = null;
        Object v48 = null;
        Object v49 = null;
        Object v5 = null;
        Object v50 = null;
        Object[] v51 = new Object[0];
        Object v52 = null;
        Object v53 = null;
        Object[] v54 = new Object[0];
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object v58 = null;
        Object[] v59 = new Object[0];
        Object v6 = null;
        Object[] v60 = new Object[0];
        Object v61 = null;
        Object v62 = null;
        Object[] v63 = new Object[0];
        Object v7 = null;
        Object v8 = null;
        Object[] v9 = new Object[0];
        long var10_6 = 0L;
        long var12_7 = 0L;
        long var14_8 = 0L;
        long var16_9 = 0L;
        long var18_10 = 0L;
        Object var20_24 = null;
        String var21_25 = null;
        String var22_26 = null;
        Object var23_11 = null;
        Object var24_12 = null;
        Object var25_13 = null;
        Object var26_14 = null;
        Object var27_15 = null;
        Object var27_16 = null;
        Object var27_17 = null;
        Object var28_21 = null;
        Object var28_22 = null;
        long var29_18 = 0L;
        Object var29_19 = null;
        Object var29_20 = null;
        long var2_2 = 0L;
        Object var30_23 = null;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block97: {
            block98: {
                block94: {
                    block92: {
                        v0 = var2_2 = mX.bb ^ 134484635309899L;
                        var4_3 = v0 ^ 121521007934415L;
                        var6_4 = v0 ^ 91934511687105L;
                        var8_5 = v0 ^ 52268570389974L;
                        var10_6 = v0 ^ 140680181731535L;
                        var12_7 = v0 ^ 40398649241288L;
                        var14_8 = v0 ^ 44149747807777L;
                        var16_9 = v0 ^ 138420242643934L;
                        var18_10 = v0 ^ 110573213411075L;
                        var23_11 = b8.b();
                        try {
                            if (!this.A.a().booleanValue()) {
                                return;
                            }
                        }
                        catch (Throwable v1) {
                            throw mX.a((Throwable)v1);
                        }
                        v2 = mX.l.player;
                        {
                            if (true) { // pseudo catch (Throwable v3)
                                throw mX.a((Throwable)v3);
                            }
                            // pseudo: try [egrp 2[TRYBLOCK] [4 : 107->132)] {
lbl30:
                            // 1 sources

                            if (v2 == null) return;
                            v4 = mX.l.player;
                        }
lbl33:
                        // 1 sources

                        if (true) { // pseudo catch (Throwable v5)
                            throw mX.a((Throwable)v5);
                        }
                        v6 = v4.tickCount;
                        {
                            if (true) { // pseudo catch (Throwable v7)
                                throw mX.a((Throwable)v7);
                            }
                            // pseudo: try [egrp 4[TRYBLOCK] [8 : 145->176)] {
lbl45:
                            // 1 sources

                            if (v6 < this.z.a(new Object[0])) {
                                return;
                            }
                        }
lbl48:
                        // 1 sources

                        if (true) { // pseudo catch (Throwable v8)
                            throw mX.a((Throwable)v8);
                        }
                        v9 = new Object[2];
                        v9[1] = this.C.d(new Object[0]) * 1000.0;
                        v9[0] = var16_9;
                        try {
                            if (this.V.a(v9) == false) return;
                            v10 = this.B.a(new Object[0]).isEmpty();
                        }
                        catch (Throwable v11) {
                            throw mX.a((Throwable)v11);
                        }
                        try {
                            if (v10 != false) return;
                            v12 = this.B.i(new Object[0]);
                        }
                        catch (Throwable v13) {
                            throw mX.a((Throwable)v13);
                        }
                        try {
                            if (v12) break block92;
                        }
                        catch (Throwable v14) {
                            throw mX.a((Throwable)v14);
                        }
                        for (String var25_13 : this.B.a(new Object[0])) {
                            block99: {
                                block93: {
                                    v15 = new Object[4];
                                    v15[3] = var8_5;
                                    v15[2] = ".txt";
                                    v15[1] = var25_13 /* !! */ ;
                                    v15[0] = sQ.c;
                                    var26_14 = sR.a(v15);
                                    try {
                                        try {
                                            v16 = var26_14;
                                        }
                                        catch (Throwable v17) {
                                            throw mX.a((Throwable)v17);
                                        }
                                        if (v16 == null) break block93;
                                    }
                                    catch (Throwable v18) {
                                        throw mX.a((Throwable)v18);
                                    }
                                    try {
                                        if (!var26_14.exists()) break block93;
                                        v19 = var26_14;
                                    }
                                    catch (Throwable v20) {
                                        throw mX.a((Throwable)v20);
                                    }
                                    v21 = v19.lastModified();
                                    break block99;
                                }
                                v21 = 0L;
                            }
                            var27_15 = v21;
                            var29_18 = (Long)this.aa.get(var25_13 /* !! */ );
                            if (var29_18 != null) {
                            }
                            // pseudo: GOTO lbl127
                            {
                                if (true) { // pseudo catch (Throwable v22)
                                    throw mX.a((Throwable)v22);
                                }
                                // pseudo: try [egrp 12[TRYBLOCK] [26 : 522->569)] {
lbl126:
                                // 1 sources

                                if (var29_18 == var27_15) continue;
lbl127:
                                // 2 sources

                                this.B.h(new Object[]{true});
                            }
lbl129:
                            // 1 sources

                            if (true) { // pseudo catch (Throwable v23)
                                throw mX.a((Throwable)v23);
                            }
                            try {
                                break;
                            }
                            catch (Throwable v24) {
                                throw mX.a((Throwable)v24);
                            }
                        }
                    }
                    try {
                        if (!this.B.i(new Object[0])) break block94;
                    }
                    catch (Throwable v25) {
                        throw mX.a((Throwable)v25);
                    }
                    this.T = 0;
                    this.S.clear();
                    this.U.clear();
                    this.aa.clear();
                    for (String var25_13 : this.B.a(new Object[0])) {
                        block100: {
                            block95: {
                                v26 = new Object[4];
                                v26[3] = var8_5;
                                v26[2] = ".txt";
                                v26[1] = var25_13 /* !! */ ;
                                v26[0] = sQ.c;
                                var26_14 = sR.a(v26);
                                v27 = this;
                                {
                                    if (true) { // pseudo catch (Throwable v28)
                                        throw mX.a((Throwable)v28);
                                    }
                                    // pseudo: try [egrp 16[TRYBLOCK] [32 : 730->756)] {
lbl167:
                                    // 1 sources

                                    v29 = v27.aa;
                                    v30 /* !! */  = var25_13 /* !! */ ;
                                    if (var26_14 == null) break block95;
                                }
lbl171:
                                // 1 sources

                                if (true) { // pseudo catch (Throwable v31)
                                    throw mX.a((Throwable)v31);
                                }
                                try {
                                    if (!var26_14.exists()) break block95;
                                    v32 = var26_14;
                                }
                                catch (Throwable v33) {
                                    throw mX.a((Throwable)v33);
                                }
                                v34 = v32.lastModified();
                                break block100;
                            }
                            v34 = 0L;
                        }
                        try {
                            v29.put(v30 /* !! */ , v34);
                            if (var26_14 == null) continue;
                        }
                        catch (Throwable v35) {
                            throw mX.a((Throwable)v35);
                        }
                        if (!var26_14.exists()) continue;
                        try {
                            block96: {
                                var27_16 = new BufferedReader(new FileReader((File)var26_14));
                                var29_19 = 1;
lbl202:
                                // 2 sources

                                while ((var28_21 = var27_16.readLine()) != null) {
                                    v36 = new Object[2];
                                    v36[1] = var28_21;
                                    v36[0] = var4_3;
                                    var30_23 = uQ.a(v36);
                                    // pseudo: GOTO lbl217
                                }
                                break block96;
                                {
                                    if (true) { // pseudo catch (Throwable var28_22)
                                        try {
                                            var27_16.close();
                                            throw var28_22;
                                        }
                                        catch (Throwable var29_20) {
                                            var28_22.addSuppressed(var29_20);
                                        }
                                        throw var28_22;
                                    }
lbl217:
                                    // 1 sources

                                    try {
                                        this.S.add(new vO(var28_21, var30_23, var25_13 /* !! */ , var29_19));
                                        ++var29_19;
                                        // pseudo: GOTO lbl202
                                    }
                                    catch (Throwable v37) {}
                                    {
                                        throw mX.a((Throwable)v37);
                                    }
                                }
                            }
                            var27_16.close();
                        }
                        catch (Exception var27_17) {}
                    }
                    this.B.h(new Object[]{false});
                }
                try {
                    v38 = this.S.isEmpty();
                }
                catch (Throwable v39) {
                    throw mX.a((Throwable)v39);
                }
                if (v38 != false) return;
                var25_13 /* !! */  = (cj_)this.D.a();
                try {
                    if (var25_13 /* !! */  == cj_.Random) {
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (Throwable v40) {
                    throw mX.a((Throwable)v40);
                }
                var24_12 = (vO)this.S.get(this.X.nextInt(this.S.size()));
                try {
                    break block97;
                }
                catch (Throwable v41) {
                    try {
                        throw mX.a((Throwable)v41);
                    }
                    catch (Throwable v42) {
                        throw mX.a((Throwable)v42);
                    }
                }
lbl_1000:
                // 1 sources

                {
                    v43 /* !! */  = var25_13 /* !! */ ;
                }
                try {
                    if (v43 /* !! */  == cj_.Smart) {
                        v44 = new Object[3];
                        v44[2] = this.S.size();
                        v44[1] = var14_8;
                        v44[0] = this.U;
                        v45 = this.S.get(this.a(v44));
                    }
                    // pseudo: GOTO lbl_1000
                }
                catch (Throwable v46) {
                    throw mX.a((Throwable)v46);
                }
                var24_12 = (vO)v45;
                try {
                    break block97;
                }
                catch (Throwable v47) {
                    try {
                        throw mX.a((Throwable)v47);
                    }
                    catch (Throwable v48) {
                        try {
                            throw mX.a((Throwable)v48);
                        }
                        catch (Throwable v49) {
                            throw mX.a((Throwable)v49);
                        }
                    }
                }
lbl_1000:
                // 1 sources

                {
                    if (this.T < this.S.size()) break block98;
                }
                this.T = 0;
            }
            var24_12 = (vO)this.S.get(this.T);
            ++this.T;
        }
        try {
            this.V.a(new Object[0]);
            this.C.e(new Object[0]);
            if (var24_12.br() == null) {
                return;
            }
        }
        catch (Throwable v50) {
            throw mX.a((Throwable)v50);
        }
        v51 = new Object[5];
        v51[4] = var24_12.bt();
        v51[3] = var24_12.bs();
        v51[2] = var10_6;
        v51[1] = "";
        v51[0] = var24_12.br();
        var26_14 = uQ.j(v51);
        try {
            if (var26_14 == null) return;
        }
        catch (Throwable v52) {
            throw mX.a((Throwable)v52);
        }
        try {
            if (var26_14.isBlank()) {
                return;
            }
        }
        catch (Throwable v53) {
            throw mX.a((Throwable)v53);
        }
        try {
            v54 = new Object[2];
            v54[1] = var26_14;
            v54[0] = var12_7;
            v55 = ChatUtility.a(v54);
        }
        catch (Throwable v56) {
            throw mX.a((Throwable)v56);
        }
        try {
            if (!v55) {
            }
            // pseudo: GOTO lbl385
        }
        catch (Throwable v57) {
            try {
                throw mX.a((Throwable)v57);
            }
            catch (Throwable v58) {
                throw mX.a((Throwable)v58);
            }
        }
        {
            v59 = new Object[4];
            v59[0] = var24_12.bt();
            v59[1] = var24_12.bs();
            v59[2] = var26_14.length();
            v59[3] = var26_14.startsWith("/") != false ? 32500 : 256;
            var20_24 = v59;
            var21_25 = "Skipped line %d of '%s' - too long (%d chars, max %d)";
            var22_26 = "Spammer";
        }
        try {
            v60 = new Object[4];
            v60[3] = var20_24;
            v60[2] = var21_25;
            v60[1] = var22_26;
            v60[0] = var18_10;
            ChatUtility.g(v60);
            return;
lbl385:
            // 1 sources

            v61 = var26_14;
        }
        catch (Throwable v62) {
            throw mX.a((Throwable)v62);
        }
        v63 = new Object[2];
        v63[1] = var6_4;
        v63[0] = v61;
        ChatUtility.b(v63);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void b(PostPlayerTickEvent var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v10 = null;
        Object v11 = null;
        Object v12 = null;
        Object v13 = null;
        Object v14 = null;
        Object[] v15 = new Object[0];
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        Object v7 = null;
        Object v8 = null;
        Object v9 = null;
        Object var11_7 = null;
        Object var13_8 = null;
        Object var15_9 = null;
        Object var17_10 = null;
        Object var18_11 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        Object var9_6 = null;
        block28: {
            block27: {
                block26: {
                    var2_2 = mX.bb ^ 13823412853409L;
                    var4_3 = var2_2 ^ 27801582345176L;
                    var6_4 = b8.b();
                    try {
                        v0 = this;
                    }
                    catch (MatchException v1) {
                        try {
                            throw mX.a((Throwable)v1);
                        }
                        catch (MatchException v2) {
                            throw mX.a((Throwable)v2);
                        }
                    }
                    {
                        if (v0.O.a().booleanValue()) break block26;
                    }
                    this.ac = null;
                    this.ad = null;
                    this.ab = 0.0;
                    return;
                }
                try {
                    v3 = mX.l.player;
                }
                catch (MatchException v4) {
                    try {
                        throw mX.a((Throwable)v4);
                    }
                    catch (MatchException v5) {
                        throw mX.a((Throwable)v5);
                    }
                }
                {
                    if (v3 == null) { /* pseudo: GOTO lbl34 */ }
                }
                try {
                    try {
                        if (mX.l.player.tickCount >= this.z.a(new Object[0])) break block27;
                    }
                    catch (MatchException v6) {
                        throw mX.a((Throwable)v6);
                    }
lbl34:
                    // 2 sources

                    this.ac = null;
                    this.ad = null;
                    return;
                }
                catch (MatchException v7) {
                    throw mX.a((Throwable)v7);
                }
            }
            var7_5 = mX.l.player.getX();
            var9_6 = mX.l.player.getZ();
            try {
                v8 = this;
            }
            catch (MatchException v9) {
                try {
                    throw mX.a((Throwable)v9);
                }
                catch (MatchException v10) {
                    throw mX.a((Throwable)v10);
                }
            }
            {
                if (v8.ac != null) break block28;
            }
            this.ac = var7_5;
            this.ad = var9_6;
            return;
        }
        var11_7 = var7_5 - this.ac;
        var13_8 = var9_6 - this.ad;
        var15_9 = var11_7 * var11_7 + var13_8 * var13_8;
        try {
            this.ac = var7_5;
            this.ad = var9_6;
            if (var15_9 > 64.0) {
                return;
            }
        }
        catch (MatchException v11) {
            throw mX.a((Throwable)v11);
        }
        this.ab += Math.sqrt(var15_9);
        try {
            try {
                if (!(this.ab >= (double)this.P.f(new Object[0]))) return;
            }
            catch (MatchException v12) {
                throw mX.a((Throwable)v12);
            }
            v13 = (int)this.ab;
        }
        catch (MatchException v14) {
            throw mX.a((Throwable)v14);
        }
        var18_11 = var17_10 = v13;
        v15 = new Object[3];
        v15[2] = var4_3;
        // pseudo: v15[1] = (pf_)LambdaMetafactory.metafactory(null, null, null, (Lorg/meteordev/starscript/Script;Ljava/lang/String;I)Ljava/lang/String;, lambda$onPlayerTickBlocksWalked$0(int org.meteordev.starscript.Script java.lang.String int ), (Lorg/meteordev/starscript/Script;Ljava/lang/String;I)Ljava/lang/String;)((int)var18_11);
        v15[0] = "BlocksWalked";
        this.a(v15);
        this.ab = 0.0;
        this.P.g(new Object[0]);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void c(PostPlayerTickEvent postPlayerTickEvent) {
        boolean bl;
        long l;
        long l10;
        block22: {
            int n;
            LocalPlayer localPlayer;
            int n10;
            long l11;
            long l12 = l11 = bb ^ 0x9EA0DF4D2DDL;
            l10 = l12 ^ 0x202702F7E057L;
            l = l12 ^ 0xE5E507AFE48L;
            String string = b8.b();
            try {
                if (this.af.isEmpty()) {
                    return;
                }
            }
            catch (MatchException matchException) {
                throw mX.a((Throwable)matchException);
            }
            try {
                n10 = this.G.a(new Object[0]);
            }
            catch (MatchException matchException) {
                throw mX.a((Throwable)matchException);
            }
            if (n10 <= 0) {
                this.af.clear();
                return;
            }
            try {
                localPlayer = mX.l.player;
            }
            catch (MatchException matchException) {
                try {
                    throw mX.a((Throwable)matchException);
                }
                catch (MatchException matchException2) {
                    throw mX.a((Throwable)matchException2);
                }
            }
            {
                if (localPlayer == null) return;
            }
            try {
                n = mX.l.player.tickCount;
            }
            catch (MatchException matchException) {
                try {
                    throw mX.a((Throwable)matchException);
                }
                catch (MatchException matchException3) {
                    throw mX.a((Throwable)matchException3);
                }
            }
            {
                if (n >= this.z.a(new Object[0])) break block22;
                return;
            }
        }
        try {
            Object[] objectArray = new Object[2];
            objectArray[1] = this.F.d(new Object[0]) * 1000.0;
            objectArray[0] = l;
            bl = this.W.a(objectArray);
        }
        catch (MatchException matchException) {
            throw mX.a((Throwable)matchException);
        }
        if (!bl) {
            return;
        }
        String string = (String)this.af.pollFirst();
        try {
            if (string == null) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw mX.a((Throwable)matchException);
        }
        this.W.a(new Object[0]);
        this.F.e(new Object[0]);
        Object[] objectArray = new Object[2];
        objectArray[1] = l10;
        objectArray[0] = string;
        ChatUtility.b(objectArray);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(g0 g02) {
        int n;
        int n11;
        int n12;
        int n13;
        LocalPlayer localPlayer;
        long l = bb ^ 0x7963D5F525F9L;
        long l10 = l ^ 0x6CB859196480L;
        String string2 = b8.b();
        try {
            if (!this.Q.a().booleanValue()) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw mX.a((Throwable)matchException);
        }
        try {
            localPlayer = mX.l.player;
        }
        catch (MatchException matchException) {
            try {
                throw mX.a((Throwable)matchException);
            }
            catch (MatchException matchException2) {
                throw mX.a((Throwable)matchException2);
            }
        }
        {
            if (localPlayer == null) return;
        }
        try {
            if (mX.l.player.tickCount < this.z.a(new Object[0])) {
                return;
            }
        }
        catch (MatchException matchException) {
            throw mX.a((Throwable)matchException);
        }
        try {
            n13 = ++this.ae;
            n12 = this.R.f(new Object[0]);
        }
        catch (MatchException matchException) {
            throw mX.a((Throwable)matchException);
        }
        try {
            if (n13 < n12) return;
            n11 = this.ae;
        }
        catch (MatchException matchException) {
            throw mX.a((Throwable)matchException);
        }
        int n14 = n = n11;
        Object[] objectArray = new Object[3];
        objectArray[2] = l10;
        objectArray[1] = (script, string, n10) -> {
            long l = bb ^ 0x3AF6C3D8DC51L;
            long l10 = l ^ 0x81E519CA752L;
            Object[] objectArray = new Object[5];
            objectArray[4] = n14;
            objectArray[3] = n10;
            objectArray[2] = string;
            objectArray[1] = script;
            objectArray[0] = l10;
            return uQ.h(objectArray);
        };
        objectArray[0] = "BlockCount";
        this.a(objectArray);
        this.ae = 0;
        this.R.g(new Object[0]);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(gA gA2) {
        long l;
        block5: {
            mX mX2;
            long l10 = bb ^ 0x568A5C5E83D8L;
            l = l10 ^ 0x4351D0B2C2A1L;
            String string2 = b8.b();
            try {
                mX2 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw mX.a((Throwable)matchException);
                }
                catch (MatchException matchException2) {
                    throw mX.a((Throwable)matchException2);
                }
            }
            if (mX2.H.a().booleanValue()) break block5;
            return;
        }
        gA gA3 = gA2;
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = (script, string, n) -> {
            long l = bb ^ 0x6FFB9B5A6688L;
            long l10 = l ^ 0x3F045A6053E3L;
            Object[] objectArray = new Object[6];
            objectArray[5] = gA3.a(new Object[0]).toString();
            objectArray[4] = gA3.a(new Object[0]);
            objectArray[3] = n;
            objectArray[2] = l10;
            objectArray[1] = string;
            objectArray[0] = script;
            return uQ.d(objectArray);
        };
        objectArray[0] = "PlayerJoin";
        this.a(objectArray);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(gB gB2) {
        long l;
        block5: {
            mX mX2;
            long l10 = bb ^ 0x1521D9082DDDL;
            l = l10 ^ 0xFA55E46CA4L;
            String string2 = b8.b();
            try {
                mX2 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw mX.a((Throwable)matchException);
                }
                catch (MatchException matchException2) {
                    throw mX.a((Throwable)matchException2);
                }
            }
            if (mX2.I.a().booleanValue()) break block5;
            return;
        }
        gB gB3 = gB2;
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = (script, string, n) -> {
            long l = bb ^ 0x332DF29A9F5FL;
            long l10 = l ^ 0x63D233A0AA34L;
            Object[] objectArray = new Object[6];
            objectArray[5] = gB3.a(new Object[0]).toString();
            objectArray[4] = gB3.a(new Object[0]);
            objectArray[3] = n;
            objectArray[2] = l10;
            objectArray[1] = string;
            objectArray[0] = script;
            return uQ.d(objectArray);
        };
        objectArray[0] = "PlayerLeave";
        this.a(objectArray);
    }

    @EventHandler
    private void a(gZ gZ2) {
        boolean bl;
        long l;
        long l10;
        block5: {
            long l11;
            long l12 = l11 = bb ^ 0x25D23116BA2CL;
            l10 = l12 ^ 0x3009BDFAFB55L;
            l = l12 ^ 0xCD1C9D2FB5AL;
            String string2 = b8.b();
            try {
                if (this.J.a().booleanValue()) break block5;
            }
            catch (MatchException matchException) {
                throw mX.a((Throwable)matchException);
            }
            return;
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            bl = this.a(objectArray);
        }
        catch (MatchException matchException) {
            throw mX.a((Throwable)matchException);
        }
        if (!bl) {
            return;
        }
        gZ gZ3 = gZ2;
        Object[] objectArray = new Object[3];
        objectArray[2] = l10;
        objectArray[1] = (script, string, n) -> {
            long l = bb ^ 0x788053C1898L;
            long l10 = l ^ 0x54882FB78C65L;
            Object[] objectArray = new Object[6];
            objectArray[5] = gZ3.a(new Object[0]);
            objectArray[4] = gZ3.a(new Object[0]);
            objectArray[3] = l10;
            objectArray[2] = n;
            objectArray[1] = string;
            objectArray[0] = script;
            return uQ.e(objectArray);
        };
        objectArray[0] = "BlockMined";
        this.a(objectArray);
    }

    @EventHandler
    private void b(g0 g02) {
        boolean bl;
        long l;
        long l10;
        block5: {
            long l11;
            long l12 = l11 = bb ^ 0x18C2B028C828L;
            l10 = l12 ^ 0xD193CC48951L;
            l = l12 ^ 0x31C148EC895EL;
            String string2 = b8.b();
            try {
                if (this.K.a().booleanValue()) break block5;
            }
            catch (MatchException matchException) {
                throw mX.a((Throwable)matchException);
            }
            return;
        }
        try {
            Object[] objectArray = new Object[1];
            objectArray[0] = l;
            bl = this.a(objectArray);
        }
        catch (MatchException matchException) {
            throw mX.a((Throwable)matchException);
        }
        if (!bl) {
            return;
        }
        g0 g03 = g02;
        Object[] objectArray = new Object[3];
        objectArray[2] = l10;
        objectArray[1] = (script, string, n) -> {
            long l = bb ^ 0x16BF0C4EC112L;
            long l10 = l ^ 0x45BF26C555EFL;
            Object[] objectArray = new Object[6];
            objectArray[5] = g03.a(new Object[0]);
            objectArray[4] = g03.a(new Object[0]);
            objectArray[3] = l10;
            objectArray[2] = n;
            objectArray[1] = string;
            objectArray[0] = script;
            return uQ.e(objectArray);
        };
        objectArray[0] = "BlockPlaced";
        this.a(objectArray);
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean a(Object[] var1_1) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object v3 = null;
        Object v4 = null;
        Object v5 = null;
        Object v6 = null;
        long var2_2 = 0L;
        Object var4_4 = null;
        Object var5_3 = null;
        block16: {
            block14: {
                block15: {
                    block12: {
                        block13: {
                            var2_2 = (Long)var1_1[0];
                            var2_2 = mX.bb ^ var2_2;
                            var5_3 = this.L.a(new Object[0]);
                            var4_4 = StringDecryptor.a("r", (long)5064251170507588712L, (long)var2_2);
                            try {
                                cfr_temp_0 = var5_3 - 1.0;
                                v0 = cfr_temp_0 == 0.0 ? 0 : (cfr_temp_0 > 0.0 ? 1 : -1);
                                if (var4_4 == null) break block12;
                            }
                            catch (MatchException v1) {
                                try {
                                    throw StringDecryptor.a("r", (Object)v1, (long)5015780780722382346L, (long)var2_2);
                                }
                                catch (MatchException v2) {
                                    throw StringDecryptor.a("r", (Object)v2, (long)5015780780722382346L, (long)var2_2);
                                }
                            }
                            if (v0 < 0) break block13;
                            return true;
                        }
                        cfr_temp_1 = var5_3 - 0.0;
                        v0 = cfr_temp_1 == 0.0 ? 0 : (cfr_temp_1 < 0.0 ? -1 : 1);
                    }
                    try {
                        v3 = var4_4;
                        if (var2_2 < 0L) { /* pseudo: GOTO lbl40 */ }
                        if (v3 == null) break block14;
                    }
                    catch (MatchException v4) {
                        try {
                            throw StringDecryptor.a("r", (Object)v4, (long)5015780780722382346L, (long)var2_2);
                        }
                        catch (MatchException v5) {
                            throw StringDecryptor.a("r", (Object)v5, (long)5015780780722382346L, (long)var2_2);
                        }
                    }
                    if (v0 > 0) break block15;
                    return false;
                }
                cfr_temp_2 = this.X.nextDouble() - var5_3;
                v0 = cfr_temp_2 == 0.0 ? 0 : (cfr_temp_2 < 0.0 ? -1 : 1);
            }
            try {
                v3 = var4_4;
lbl40:
                // 2 sources

                if (v3 == null) return (boolean)v0;
                if (v0 >= 0) break block16;
            }
            catch (MatchException v6) {
                throw StringDecryptor.a("r", (Object)v6, (long)5015780780722382346L, (long)var2_2);
            }
            v0 = (double)true;
            return (boolean)v0;
        }
        v0 = (double)false;
        return (boolean)v0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    private void a(gC var1_1) {
        Object v0 = null;
        Object v1 = null;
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
        long var4_3 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        Object var8_6 = null;
        Object var9_8 = null;
        block20: {
            var2_2 = mX.bb ^ 129332782109090L;
            var4_3 = var2_2 ^ 106082175635675L;
            var6_4 = b8.b();
            try {
                if (!this.M.a().booleanValue()) {
                    return;
                }
            }
            catch (MatchException v0) {
                throw mX.a((Throwable)v0);
            }
            try {
                v1 = mX.l.player;
            }
            catch (MatchException v2) {
                try {
                    throw mX.a((Throwable)v2);
                }
                catch (MatchException v3) {
                    try {
                        throw mX.a((Throwable)v3);
                    }
                    catch (MatchException v4) {
                        try {
                            throw mX.a((Throwable)v4);
                        }
                        catch (MatchException v5) {
                            throw mX.a((Throwable)v5);
                        }
                    }
                }
            }
            {
                if (v1 == null) break block20;
                // pseudo: if (var1_1.a((Object[])new Object[0]) != mX.l.player) goto lbl28
            }
lbl27:
            // 1 sources

            return;
        }
        var7_5 = (Integer)uW.b.get(var1_1.a(new Object[0]).getScoreboardName());
        try {
            v6 = var7_5;
        }
        catch (MatchException v7) {
            try {
                throw mX.a((Throwable)v7);
            }
            catch (MatchException v8) {
                throw mX.a((Throwable)v8);
            }
        }
        {
            var10_7 = var8_6 = v6 == null ? 0 : var7_5;
        }
        var9_8 = var1_1;
        v9 = new Object[3];
        v9[2] = var4_3;
        // pseudo: v9[1] = (pf_)LambdaMetafactory.metafactory(null, null, null, (Lorg/meteordev/starscript/Script;Ljava/lang/String;I)Ljava/lang/String;, lambda$onTargetDeath$0(dev.boze.client.gC int org.meteordev.starscript.Script java.lang.String int ), (Lorg/meteordev/starscript/Script;Ljava/lang/String;I)Ljava/lang/String;)((gC)var9_8, (int)var10_7);
        v9[0] = "TargetKilled";
        this.a(v9);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @EventHandler
    private void a(gy_ gy_2) {
        long l;
        block5: {
            mX mX2;
            long l10 = bb ^ 0xB0D69252089L;
            l = l10 ^ 0x1ED6E5C961F0L;
            String string2 = b8.b();
            try {
                mX2 = this;
            }
            catch (MatchException matchException) {
                try {
                    throw mX.a((Throwable)matchException);
                }
                catch (MatchException matchException2) {
                    throw mX.a((Throwable)matchException2);
                }
            }
            if (mX2.N.a().booleanValue()) break block5;
            return;
        }
        gy_ gy_3 = gy_2;
        Object[] objectArray = new Object[3];
        objectArray[2] = l;
        objectArray[1] = (script, string, n) -> {
            long l = bb ^ 0xED3C15FC2EDL;
            long l10 = l ^ 0x5E2C0065F786L;
            Object[] objectArray = new Object[6];
            objectArray[5] = "";
            objectArray[4] = gy_3.a(new Object[0]);
            objectArray[3] = n;
            objectArray[2] = l10;
            objectArray[1] = string;
            objectArray[0] = script;
            return uQ.d(objectArray);
        };
        objectArray[0] = "FriendAdded";
        this.a(objectArray);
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

    private void b(Object[] objectArray) {
        block6: {
            ArrayDeque arrayDeque = (ArrayDeque)objectArray[0];
            long l = (Long)objectArray[1];
            int n = (Integer)objectArray[2];
            l = bb ^ l;
            ArrayList<Integer> arrayList = new ArrayList<Integer>(n);
            int n10 = 0;
            CallSite callSite = StringDecryptor.a("r", (long)-107595978716955474L, (long)l);
            block2: while (n10 < n) {
                try {
                    arrayList.add(n10);
                    ++n10;
                    do {
                        CallSite callSite2 = callSite;
                        if (l >= 0L) {
                            if (callSite2 == null) break block6;
                            callSite2 = callSite;
                        }
                        if (callSite2 != null) continue block2;
                    } while (l <= 0L);
                    break;
                }
                catch (MatchException matchException) {
                    throw StringDecryptor.a("r", (Object)matchException, (long)-189773957961425204L, (long)l);
                }
            }
            Collections.shuffle(arrayList, this.X);
            arrayDeque.addAll(arrayList);
        }
    }

    /*
     * Exception decompiling
     */
    // removed duplicate method

    /*
     * Unable to fully structure code
     */
    private static void c(Object[] var0) {
        Object v0 = null;
        Object v1 = null;
        Object v2 = null;
        Object[] v3 = new Object[0];
        long var1_1 = 0L;
        long var3_2 = 0L;
        Object var6_4 = null;
        Object var7_5 = null;
        Object var8_6 = null;
        Object var8_7 = null;
        block15: {
            var1_1 = (Long)var0[0];
            var3_2 = (var1_1 = mX.bb ^ var1_1) ^ 123008819001048L;
            if (sQ.c == null) { /* pseudo: GOTO lbl12 */ }
            {
                if (true) { // pseudo catch (Throwable v0)
                    throw StringDecryptor.a("r", (Object)v0, (long)1666032784652514447L, (long)var1_1);
                }
            }
            try {
                if (sQ.c.exists()) break block15;
lbl12:
                // 2 sources

                sQ.c.mkdirs();
            }
            catch (Throwable v1) {
                throw StringDecryptor.a("r", (Object)v1, (long)1666032784652514447L, (long)var1_1);
            }
        }
        for (String var6_4 : mX.x) {
            var7_5 = new File(sQ.c, var6_4 + "<UNRESOLVED_ZKM_STRING:dev/boze/client/mX.c>");
            try {
                if (var7_5.exists()) {
                    continue;
                }
            }
            catch (Throwable v2) {
                throw StringDecryptor.a("r", (Object)v2, (long)1666032784652514447L, (long)var1_1);
            }
            try {
                var8_6 = new FileWriter(var7_5);
                try {
                    v3 = new Object[2];
                    v3[1] = var3_2;
                    v3[0] = var6_4;
                    var8_6.write((String)StringDecryptor.a("r", (Object)v3, (long)1488256071833425408L, (long)var1_1));
                    var8_6.write("\n");
                }
                finally {
                    var8_6.close();
                }
            }
            catch (Exception var8_7) {
                // empty catch block
            }
            if (var1_1 >= 0L) continue;
        }
    }

    private static /* synthetic */ ArrayDeque lambda$sendEventLine$0(String string) {
        return new ArrayDeque();
    }

    private static /* synthetic */ String lambda$onTargetDeath$0(gC gC2, int n, Script script, String string, int n10) {
        long l = bb ^ 0x4951ADAB3191L;
        long l10 = l ^ 0x48D869C25F9EL;
        int n11 = (int)(l10 >>> 32);
        int n12 = (int)(l10 << 32 >>> 48);
        int n13 = (int)(l10 << 48 >>> 48);
        Object[] objectArray = new Object[8];
        objectArray[7] = n13;
        objectArray[6] = n;
        objectArray[5] = gC2.a(new Object[0]);
        objectArray[4] = (int)((short)n12);
        objectArray[3] = n10;
        objectArray[2] = string;
        objectArray[1] = n11;
        objectArray[0] = script;
        return uQ.f(objectArray);
    }

    private static /* synthetic */ String lambda$onPlayerTickBlocksWalked$0(int n, Script script, String string, int n10) {
        long l = bb ^ 0x40A8DA9BDAA2L;
        long l10 = l ^ 0x91858EDE9F5L;
        Object[] objectArray = new Object[5];
        objectArray[4] = n;
        objectArray[3] = n10;
        objectArray[2] = string;
        objectArray[1] = script;
        objectArray[0] = l10;
        return uQ.g(objectArray);
    }

    static {
        bb = 26821233048304L;
        fb = new HashMap(13);
        x = Set.of("PlayerJoin", "PlayerLeave", "BlockMined", "BlockPlaced", "TargetKilled", "FriendAdded", "BlocksWalked", "BlockCount");
        y = new mX();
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

