/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.FloatOption;
import dev.boze.client.IntOption;
import dev.boze.client.Module;
import dev.boze.client.ModuleCategory;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.Timer;
import dev.boze.client.ct_;
import dev.boze.client.fV;
import dev.boze.client.fW;
import dev.boze.client.uZ;
import java.lang.invoke.CallSite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundPlayerPositionPacket;

public class nv_
extends Module {
    public static final nv_ x;
    private final BooleanOption y;
    private final BooleanOption z;
    private final IntOption A;
    private final FloatOption B;
    private final IntOption C;
    private final FloatOption D;
    private final BooleanOption E;
    private final IntOption F;
    private final BooleanOption G;
    private final IntOption H;
    private final BooleanOption I;
    private final FloatOption J;
    private final BooleanOption K;
    private final BooleanOption L;
    private boolean M;
    private int N;
    private Timer O;
    public static boolean P;
    private Timer Q;
    private int R;
    private Queue S;
    private boolean T;
    private boolean U;
    private int V;
    private static final long W;
    private static final Map Z;

    public nv_() {
        long l;
        long l10 = l = W ^ 0x40012E82ABF5L;
        long l11 = l10 ^ 0xD50222C4ECAL;
        int n = (int)(l11 >>> 32);
        int n10 = (int)(l11 << 32 >>> 48);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x2F9A0B249281L;
        long l13 = l10 ^ 0x6DDF29174991L;
        long l14 = l10 ^ 0x46EDF1E9489CL;
        int n12 = (int)(l14 >>> 32);
        int n13 = (int)(l14 << 32 >>> 48);
        int n14 = (int)(l14 << 48 >>> 48);
        super("TickShift", "Go very fast for a short amount of time", ModuleCategory.Movement, l13);
        this.y = new BooleanOption("OnlyStill", true, "Only start burst when was standing still");
        this.z = new BooleanOption("OnGround", false, "Only start burst when on ground");
        this.A = new IntOption("MovingTicks", 0, 0, 10, 1, "Min ticks moving before burst");
        this.B = new FloatOption("Speed", 2.1f, 1.1f, 50.0f, 0.1f, "Burst speed");
        this.C = new IntOption("Ticks", 20, 1, 100, 1, "Burst ticks");
        this.D = new FloatOption("Cooldown", 2.0f, 0.0f, 60.0f, 0.1f, "Cooldown between bursts");
        this.E = new BooleanOption("Exploit", false, "Maximize burst time");
        this.F = new IntOption(n12, (short)n13, "StartDelay", 2, (char)n14, 0, 30, 1, "Exploit start delay", this.E);
        this.G = new BooleanOption("Repeat", false, l12, "Repeat exploit", (Option)this.E);
        this.H = new IntOption(n12, (short)n13, "Frequency", 8, (char)n14, 0, 10, 1, "Exploit frequency", this.E);
        this.I = new BooleanOption("Delayed", false, "Delay burst server side");
        this.J = new FloatOption("Factor", 0.5f, 0.1f, 1.0f, n, 0.1f, "Delay factor", (short)n10, this.I, n11);
        this.K = new BooleanOption("OnlyOnce", false, "Disable after a burst");
        this.L = new BooleanOption("AutoDisable", true, "Disable on setback");
        this.M = false;
        this.N = 0;
        this.O = new Timer();
        this.Q = new Timer();
        this.R = 0;
        this.S = new LinkedList();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public String b(Object[] objectArray) {
        boolean bl;
        block7: {
            long l;
            block8: {
                long l10 = (Long)objectArray[0];
                l = l10 ^ 0x7507F81DEAACL;
                CallSite callSite = StringDecryptor.a("r", (long)-4996767255512689321L, (long)l10);
                bl = this.M;
                if (callSite == null) break block7;
                if (!bl) break block8;
                return Integer.toString(this.C.a(new Object[0]) - this.N);
            }
            Object[] objectArray2 = new Object[2];
            objectArray2[1] = (double)(this.D.a(new Object[0]).floatValue() * 1000.0f);
            objectArray2[0] = l;
            bl = this.O.a(objectArray2);
        }
        if (!bl) return "Charging";
        return "Ready";
    }

    @Override
    public void k(Object[] objectArray) {
        ((Long)objectArray[0]).longValue();
        this.M = false;
        this.N = 0;
        Object[] objectArray2 = new Object[1];
        objectArray2[0] = 0L;
        this.O.b(objectArray2);
        this.Q.a(new Object[0]);
        this.R = 0;
        this.U = false;
        this.V = 0;
    }

    /*
     * Exception decompiling
     */
    @Override
    public void l() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 7[UNCONDITIONALDOLOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent var1_1) {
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
        Object[] v29 = new Object[0];
        Object v3 = null;
        Object[] v30 = new Object[0];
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
        Object[] v49 = new Object[0];
        Object v5 = null;
        Object v50 = null;
        Object v51 = null;
        Object v52 = null;
        Object v53 = null;
        Object[] v54 = new Object[0];
        Object v55 = null;
        Object v56 = null;
        Object v57 = null;
        Object[] v58 = new Object[0];
        Object v59 = null;
        Object[] v6 = new Object[0];
        boolean v60 = false;
        Object[] v7 = new Object[0];
        Object v8 = null;
        Object v9 = null;
        long var10_6 = 0L;
        long var12_7 = 0L;
        Object var14_8 = null;
        long var2_2 = 0L;
        long var4_3 = 0L;
        long var6_4 = 0L;
        long var8_5 = 0L;
        block122: {
            block119: {
                block115: {
                    block116: {
                        block118: {
                            block117: {
                                block121: {
                                    block114: {
                                        block113: {
                                            block120: {
                                                block112: {
                                                    v0 = var2_2 = nv_.W ^ 3518913302942L;
                                                    var4_3 = v0 ^ 55571654978098L;
                                                    var6_4 = v0 ^ 29248194773638L;
                                                    var8_5 = v0 ^ 93711920263196L;
                                                    var10_6 = v0 ^ 77762890171996L;
                                                    var12_7 = v0 ^ 78041856517203L;
                                                    var14_8 = ct_.b();
                                                    try {
                                                        if (var1_1.a(new Object[0]) == RotationMode.Grim) {
                                                            return;
                                                        }
                                                    }
                                                    catch (MatchException v1) {
                                                        throw nv_.a((Exception)v1);
                                                    }
                                                    try {
                                                        v2 = this;
                                                    }
                                                    catch (MatchException v3) {
                                                        try {
                                                            throw nv_.a((Exception)v3);
                                                        }
                                                        catch (MatchException v4) {
                                                            try {
                                                                throw nv_.a((Exception)v4);
                                                            }
                                                            catch (MatchException v5) {
                                                                throw nv_.a((Exception)v5);
                                                            }
                                                        }
                                                    }
                                                    {
                                                        v6 = new Object[1];
                                                        v6[0] = var6_4;
                                                        if (!v2.a(v6)) break block112;
                                                    }
                                                    ++this.V;
                                                    break block120;
                                                }
                                                this.V = 0;
                                            }
                                            try {
                                                v7 = new Object[1];
                                                v7[0] = var6_4;
                                                v8 = this.a(v7);
                                            }
                                            catch (MatchException v9) {
                                                try {
                                                    throw nv_.a((Exception)v9);
                                                }
                                                catch (MatchException v10) {
                                                    try {
                                                        throw nv_.a((Exception)v10);
                                                    }
                                                    catch (MatchException v11) {
                                                        try {
                                                            throw nv_.a((Exception)v11);
                                                        }
                                                        catch (MatchException v12) {
                                                            throw nv_.a((Exception)v12);
                                                        }
                                                    }
                                                }
                                            }
                                            {
                                                if (!v8) break block113;
                                                if (this.N < (int)(this.J.a(new Object[0]).floatValue() * (float)this.C.a(new Object[0]).intValue())) break block114;
                                            }
                                        }
                                        while (true) {
                                            try {
                                                if (this.S.isEmpty()) break;
                                            }
                                            catch (MatchException v13) {
                                                try {
                                                    throw nv_.a((Exception)v13);
                                                }
                                                catch (MatchException v14) {
                                                    throw nv_.a((Exception)v14);
                                                }
                                            }
                                            {
                                                nv_.l.player.connection.send((Packet)this.S.poll());
                                                continue;
                                            }
                                            break;
                                        }
                                    }
                                    v15 = new Object[1];
                                    v15[0] = var6_4;
                                    try {
                                        try {
                                            if (!this.a(v15)) break block115;
                                        }
                                        catch (MatchException v16) {
                                            throw nv_.a((Exception)v16);
                                        }
                                    }
                                    catch (MatchException v17) {
                                        try {
                                            throw nv_.a((Exception)v17);
                                        }
                                        catch (MatchException v18) {
                                            try {
                                                throw nv_.a((Exception)v18);
                                            }
                                            catch (MatchException v19) {
                                                try {
                                                    throw nv_.a((Exception)v19);
                                                }
                                                catch (MatchException v20) {
                                                    try {
                                                        throw nv_.a((Exception)v20);
                                                    }
                                                    catch (MatchException v21) {
                                                        try {
                                                            throw nv_.a((Exception)v21);
                                                        }
                                                        catch (MatchException v22) {
                                                            try {
                                                                throw nv_.a((Exception)v22);
                                                            }
                                                            catch (MatchException v23) {
                                                                try {
                                                                    throw nv_.a((Exception)v23);
                                                                }
                                                                catch (MatchException v24) {
                                                                    try {
                                                                        throw nv_.a((Exception)v24);
                                                                    }
                                                                    catch (MatchException v25) {
                                                                        throw nv_.a((Exception)v25);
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
                                        if (nv_.l.player.tickCount <= 50) break block115;
                                    }
                                    if (++this.N <= this.C.a(new Object[0])) break block121;
                                    v26 = new Object[2];
                                    v26[1] = this;
                                    v26[0] = var4_3;
                                    uZ.b(v26);
                                    v27 = this.M;
                                    if (v27) {
                                        this.M = false;
                                        this.O.a(new Object[0]);
                                        v28 = this.K.a();
                                        if (v28) {
                                            v29 = new Object[2];
                                            v29[1] = var8_5;
                                            v29[0] = false;
                                            this.n(v29);
                                            return;
                                        }
                                    }
                                    break block116;
                                }
                                v30 = new Object[2];
                                v30[1] = (double)(this.D.a(new Object[0]).floatValue() * 1000.0f);
                                v30[0] = var12_7;
                                try {
                                    try {
                                        if (!this.O.a(v30)) break block116;
                                    }
                                    catch (MatchException v31) {
                                        throw nv_.a((Exception)v31);
                                    }
                                }
                                catch (MatchException v32) {
                                    try {
                                        throw nv_.a((Exception)v32);
                                    }
                                    catch (MatchException v33) {
                                        try {
                                            throw nv_.a((Exception)v33);
                                        }
                                        catch (MatchException v34) {
                                            try {
                                                throw nv_.a((Exception)v34);
                                            }
                                            catch (MatchException v35) {
                                                try {
                                                    throw nv_.a((Exception)v35);
                                                }
                                                catch (MatchException v36) {
                                                    throw nv_.a((Exception)v36);
                                                }
                                            }
                                        }
                                    }
                                }
                                {
                                    v37 = this.y.a();
                                    if (!v37) break block117;
                                }
                                v38 = this.T;
                                if (!v38) break block116;
                            }
                            try {
                                try {
                                    if (this.V <= this.A.a(new Object[0])) break block116;
                                }
                                catch (MatchException v39) {
                                    throw nv_.a((Exception)v39);
                                }
                            }
                            catch (MatchException v40) {
                                try {
                                    throw nv_.a((Exception)v40);
                                }
                                catch (MatchException v41) {
                                    try {
                                        throw nv_.a((Exception)v41);
                                    }
                                    catch (MatchException v42) {
                                        try {
                                            throw nv_.a((Exception)v42);
                                        }
                                        catch (MatchException v43) {
                                            try {
                                                throw nv_.a((Exception)v43);
                                            }
                                            catch (MatchException v44) {
                                                try {
                                                    throw nv_.a((Exception)v44);
                                                }
                                                catch (MatchException v45) {
                                                    try {
                                                        throw nv_.a((Exception)v45);
                                                    }
                                                    catch (MatchException v46) {
                                                        throw nv_.a((Exception)v46);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            {
                                v47 = this;
                                if (!v47.z.a().booleanValue()) break block118;
                            }
                            if (this.U) break block118;
                            v48 = nv_.l.player.onGround();
                            if (!v48) break block116;
                        }
                        v49 = new Object[4];
                        v49[3] = var10_6;
                        v49[2] = (double)this.B.a(new Object[0]).floatValue();
                        v49[1] = 100;
                        v49[0] = this;
                        uZ.a(v49);
                        this.M = true;
                    }
                    try {
                        v50 = this.G.a();
                    }
                    catch (MatchException v51) {
                        throw nv_.a((Exception)v51);
                    }
                    try {
                        if (!v50) { /* pseudo: GOTO lbl317 */ }
                        this.Q.a(new Object[0]);
                    }
                    catch (MatchException v52) {
                        try {
                            throw nv_.a((Exception)v52);
                        }
                        catch (MatchException v53) {
                            throw nv_.a((Exception)v53);
                        }
                    }
                }
                this.N = 0;
                v54 = new Object[2];
                v54[1] = this;
                v54[0] = var4_3;
                uZ.b(v54);
                try {
                    v55 = this.M;
                }
                catch (MatchException v56) {
                    throw nv_.a((Exception)v56);
                }
                try {
                    if (v55) {
                        this.M = false;
                        this.O.a(new Object[0]);
                    }
                }
                catch (MatchException v57) {
                    throw nv_.a((Exception)v57);
                }
lbl317:
                // 3 sources

                try {
                    v58 = new Object[1];
                    v58[0] = var6_4;
                    if (this.a(v58)) break block119;
                }
                catch (MatchException v59) {
                    throw nv_.a((Exception)v59);
                }
                v60 = true;
                break block122;
            }
            v60 = false;
        }
        this.T = v60;
        this.U = nv_.l.player.onGround();
    }

    /*
     * Exception decompiling
     */
    @EventHandler
    public void a(fW var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(fV fV2) {
        boolean bl;
        long l = W ^ 0x16E0E3DC91ADL;
        long l10 = l ^ 0x40E8ADF8B02FL;
        String string = ct_.b();
        try {
            bl = fV2.c instanceof ClientboundPlayerPositionPacket;
        }
        catch (MatchException matchException) {
            try {
                throw nv_.a((Exception)matchException);
            }
            catch (MatchException matchException2) {
                throw nv_.a((Exception)matchException2);
            }
        }
        {
            if (!bl) return;
        }
        try {
            try {
                if (this.L.a() == false) return;
            }
            catch (MatchException matchException) {
                throw nv_.a((Exception)matchException);
            }
            Object[] objectArray = new Object[2];
            objectArray[1] = l10;
            objectArray[0] = false;
            this.n(objectArray);
            return;
        }
        catch (MatchException matchException) {
            throw nv_.a((Exception)matchException);
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean a(Object[] objectArray) {
        long l = (Long)objectArray[0];
        l = W ^ l;
        CallSite callSite = StringDecryptor.a("r", (long)6158278703962864262L, (long)l);
        double d = nv_.l.player.getX() - nv_.l.player.xo;
        double d9 = d == 0.0 ? 0 : (d > 0.0 ? 1 : -1);
        if (callSite != null) {
            try {
                if (d9 != false) {
                    return true;
                }
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            double d10 = nv_.l.player.getY() - nv_.l.player.yo;
            d9 = d10 == 0.0 ? 0 : (d10 > 0.0 ? 1 : -1);
        }
        CallSite callSite2 = callSite;
        if (l >= 0L) {
            if (callSite2 != null) {
                try {
                    if (d9 != false) {
                        return true;
                    }
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                double d11 = nv_.l.player.getZ() - nv_.l.player.zo;
                d9 = d11 == 0.0 ? 0 : (d11 > 0.0 ? 1 : -1);
            }
            callSite2 = callSite;
        }
        if (callSite2 == null) return (boolean)d9;
        try {
            if (d9 != false) {
                return true;
            }
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        catch (MatchException matchException) {
            throw matchException;
        }
        d9 = 0.0;
        return (boolean)d9;
    }

    static {
        W = 99064849769384L;
        Z = new HashMap(13);
        x = new nv_();
        P = false;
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

