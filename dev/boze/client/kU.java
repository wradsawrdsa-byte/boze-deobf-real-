/*
 * Decompiled with CFR 0.152.
 */
package dev.boze.client;

import dev.boze.client.BooleanOption;
import dev.boze.client.DoubleOption;
import dev.boze.client.IntOption;
import dev.boze.client.Option;
import dev.boze.client.RotationEvent;
import dev.boze.client.RotationMode;
import dev.boze.client.StringDecryptor;
import dev.boze.client.kf_;
import dev.boze.client.nM;
import dev.boze.client.oO;
import dev.boze.client.oT;
import dev.boze.client.oU;
import dev.boze.client.oV;
import dev.boze.client.q6;
import dev.boze.client.qb_;
import dev.boze.client.qj_;
import dev.boze.client.qv_;
import dev.boze.client.qx_;
import dev.boze.client.rt_;
import dev.boze.client.vc_;
import dev.boze.client.wo;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SignBlockEntity;
import net.minecraft.world.level.block.entity.SignText;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public class kU
extends kf_ {
    private final IntOption K;
    private final BooleanOption L;
    private final IntOption M;
    private final IntOption N;
    private final BooleanOption O;
    private final BooleanOption P;
    private final rt_ Q;
    private final rt_ R;
    private final rt_ S;
    private final BooleanOption T;
    private final DoubleOption U;
    public static final kU V;
    public float W;
    private final ArrayList X;
    private static final long Y;
    private static final Map cb;

    public kU() {
        long l;
        long l10 = l = Y ^ 0x7617CDE9986BL;
        long l11 = l10 ^ 0x5427AEAD5BF4L;
        int n = (int)(l11 >>> 48);
        int n10 = (int)(l11 << 16 >>> 32);
        int n11 = (int)(l11 << 48 >>> 48);
        long l12 = l10 ^ 0x6CA70037CCB6L;
        long l13 = l10 ^ 0x34EF7DE4BE57L;
        long l14 = l10 ^ 0x2C6DB01A4F95L;
        long l15 = l10 ^ 0x2CE7E4F0BB2AL;
        long l16 = l10 ^ 0x451A4AD79588L;
        int n12 = (int)(l16 >>> 32);
        int n13 = (int)(l16 << 32 >>> 48);
        int n14 = (int)(l16 << 48 >>> 48);
        super((short)n, n10, n11, "SignRadar", "Shows nearby signs and their text", 40.0, 40.0);
        this.K = new IntOption("Range", 64, 8, 256, 1, "Range to display signs");
        this.L = new BooleanOption("Limit", false, "Limit signs to display");
        this.M = new IntOption(n12, (short)n13, "MaxSigns", 10, (char)n14, 1, 25, 1, "Max amount of nearest signs to display", this.L);
        this.N = new IntOption("MaxLength", 30, 10, 80, 1, "Max character length for sign text");
        this.O = new BooleanOption("BackText", false, "Include back-of-sign text");
        this.P = new BooleanOption("Custom", false, "Use custom theme settings");
        this.Q = new rt_(l12, "Sign", qx_.j, "Sign text color", (Option)this.P);
        this.R = new rt_(l12, "Text", qx_.a, "Text color", (Option)this.P);
        this.S = new rt_(l12, "Brackets", qx_.O, "Bracket color", (Option)this.P);
        this.T = new BooleanOption("Shadow", false, l14, "Text shadow", (Option)this.P);
        this.U = new DoubleOption("Spacing", 1.5, 0.0, 3.0, 0.1, "Spacing between lines", l15, this.P);
        this.W = 0.0f;
        this.X = new ArrayList();
        Object[] objectArray = new Object[2];
        objectArray[1] = l13;
        objectArray[0] = 0.75;
        this.x.c(objectArray);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @EventHandler
    public void a(RotationEvent rotationEvent) {
        long l = Y ^ 0x1EA1CEAC66C3L;
        long l10 = l ^ 0x7611B6DB5E2L;
        String string = oO.b();
        if (rotationEvent.a(new Object[0]) == RotationMode.Grim) {
            return;
        }
        this.X.clear();
        for (BlockEntity blockEntity : vc_.a(new Object[0])) {
            double d;
            boolean bl;
            try {
                bl = blockEntity instanceof SignBlockEntity;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (!bl) continue;
            SignBlockEntity signBlockEntity = (SignBlockEntity)blockEntity;
            double d9 = kU.l.player.blockPosition().distSqr(signBlockEntity.getBlockPos());
            if (d9 > (d = (double)(this.K.a(new Object[0]) * this.K.a(new Object[0])))) continue;
            Object[] objectArray = new Object[2];
            objectArray[1] = signBlockEntity;
            objectArray[0] = l10;
            CallSite callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray, (long)-5765964180081340746L, (long)l);
            if (((ArrayList)((Object)callSite)).isEmpty()) continue;
            this.X.add(new oU((ArrayList)((Object)callSite), Math.sqrt(d9)));
        }
        this.X.sort(Comparator.comparingDouble(oU2 -> oU2.b));
        if (this.L.a().booleanValue()) {
            ArrayList arrayList;
            try {
                arrayList = this.X;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            catch (MatchException matchException) {
                throw matchException;
            }
            if (arrayList.size() > this.M.a(new Object[0])) {
                this.X.subList(this.M.a(new Object[0]), this.X.size()).clear();
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public void b(Object[] objectArray) {
        Object object;
        CallSite callSite;
        int[] nArray;
        long l;
        block67: {
            Object object2;
            CallSite callSite2;
            block66: {
                l = (Long)objectArray[0];
                GuiGraphicsExtractor guiGraphicsExtractor = (GuiGraphicsExtractor)objectArray[1];
                long l10 = l;
                long l11 = l10 ^ 0x180570883A4CL;
                long l12 = l10 ^ 0x5365FB689E5CL;
                long l13 = l10 ^ 0x3100047F9BE1L;
                long l14 = l10 ^ 0x14B04C0ED353L;
                long l15 = l10 ^ 0xF9921FFBFBCL;
                callSite2 = StringDecryptor.a("r", (long)-8943191425606346266L, (long)l);
                int n = this.X.isEmpty();
                if (callSite2 != null) {
                    block57: {
                        block60: {
                            CallSite callSite3;
                            boolean bl;
                            block58: {
                                block59: {
                                    try {
                                        if (n == 0) break block57;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    Object[] objectArray2 = new Object[1];
                                    objectArray2[0] = 20.0;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-9086459215521021660L, (long)l);
                                    Object[] objectArray3 = new Object[1];
                                    objectArray3[0] = 20.0;
                                    StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray3, (long)-8998889138698315926L, (long)l);
                                    bl = kU.l.gui.screen() instanceof wo;
                                    callSite3 = callSite2;
                                    if (l <= 0L) break block58;
                                    if (callSite3 == null) break block59;
                                    if (!bl) break block60;
                                    bl = wo.j.k;
                                }
                                callSite3 = callSite2;
                            }
                            if (l > 0L) {
                                if (callSite3 != null) {
                                    try {
                                        if (!bl) break block60;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    bl = nM.x.ac.a();
                                }
                                callSite3 = callSite2;
                            }
                            if (callSite3 != null) {
                                block61: {
                                    try {
                                        if (!bl) break block61;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    boolean bl2 = this.y.a();
                                    if (!bl2) break block61;
                                    Object[] objectArray4 = new Object[1];
                                    objectArray4[0] = l14;
                                    Object[] objectArray5 = new Object[1];
                                    objectArray5[0] = l13;
                                    Object[] objectArray6 = new Object[1];
                                    objectArray6[0] = l11;
                                    Object[] objectArray7 = new Object[7];
                                    objectArray7[6] = l15;
                                    objectArray7[5] = Float.valueOf(1.0f);
                                    objectArray7[4] = qx_.a.b.a(objectArray6);
                                    objectArray7[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l);
                                    objectArray7[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l);
                                    objectArray7[1] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray5, (long)-9061550572622596681L, (long)l);
                                    objectArray7[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray4, (long)-9129062782000685416L, (long)l);
                                    qb_.a.r(objectArray7);
                                }
                                bl = this.y.a();
                            }
                            if (bl) {
                                Object[] objectArray8 = new Object[1];
                                objectArray8[0] = l14;
                                Object[] objectArray9 = new Object[1];
                                objectArray9[0] = l13;
                                Object[] objectArray10 = new Object[6];
                                objectArray10[5] = nM.x.ab.a(new Object[0]);
                                objectArray10[4] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-8948853900879616633L, (long)l);
                                objectArray10[3] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9072529368866510033L, (long)l);
                                objectArray10[2] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray9, (long)-9061550572622596681L, (long)l);
                                objectArray10[1] = l12;
                                objectArray10[0] = (double)StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray8, (long)-9129062782000685416L, (long)l);
                                qj_.g(objectArray10);
                            }
                        }
                        return;
                    }
                    n = 1;
                }
                int[] nArray2 = new int[n];
                nArray2[0] = 0;
                nArray = nArray2;
                object2 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
                if (callSite2 != null) {
                    block63: {
                        block62: {
                            try {
                                if (object2 == true) break block62;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            CallSite callSite4 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
                            if (callSite4 != 2) break block63;
                        }
                        object2 = true;
                        break block66;
                    }
                    object2 = false;
                }
            }
            callSite = object2;
            object = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
            if (callSite2 != null) {
                block65: {
                    block64: {
                        try {
                            if (object == 2) break block64;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        CallSite callSite5 = StringDecryptor.a("\u00fd", (Object)this, (Object)new Object[0], (long)-9011026196194278338L, (long)l);
                        if (callSite5 != 4) break block65;
                    }
                    object = true;
                    break block67;
                }
                object = false;
            }
        }
        CallSite callSite6 = object;
        List list = this.X.stream().map(this::a).collect(Collectors.toList());
        this.W = (float)list.stream().mapToDouble(this::a).max().orElse(0.0);
        Object[] objectArray11 = new Object[1];
        objectArray11[0] = (double)this.W;
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray11, (long)-9086459215521021660L, (long)l);
        CallSite callSite7 = callSite;
        kU kU2 = this;
        CallSite callSite8 = callSite6;
        int[] nArray3 = nArray;
        kU kU3 = this;
        list.stream().sorted(Comparator.comparingDouble(arg_0 -> kU2.lambda$onRender$0((boolean)callSite7, arg_0))).forEach(arg_0 -> kU3.lambda$onRender$1(nArray3, (boolean)callSite8, arg_0));
        Object[] objectArray12 = new Object[1];
        objectArray12[0] = (double)nArray[0];
        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray12, (long)-8998889138698315926L, (long)l);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private ArrayList a(oU oU2) {
        qv_ qv_2;
        qv_ qv_3;
        ArrayList<oT> arrayList;
        block22: {
            block19: {
                qv_ qv_4;
                block21: {
                    block18: {
                        long l = Y ^ 0x4148014ED07L;
                        arrayList = new ArrayList<oT>();
                        String string = oO.b();
                        try {
                            if (!this.P.a().booleanValue()) break block18;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        qv_4 = this.Q.a(new Object[0]);
                        break block21;
                    }
                    qv_4 = nM.x.K.a(new Object[0]);
                }
                qv_3 = qv_4;
                try {
                    if (!this.P.a().booleanValue()) break block19;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                qv_2 = this.S.a(new Object[0]);
                break block22;
            }
            qv_2 = nM.x.L.a(new Object[0]);
        }
        qv_ qv_5 = qv_2;
        for (int i = 0; i < oU2.a.size(); ++i) {
            block20: {
                try {
                    if (i <= 0) break block20;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                arrayList.add(new oT(((oV)oU2.a.get((int)i)).b, qv_5));
            }
            arrayList.add(new oT(((oV)oU2.a.get((int)i)).a, qv_3));
        }
        arrayList.add(new oT("- [", qv_5));
        arrayList.add(new oT(String.format("%.1f", oU2.b), this.P.a() != false ? this.R.a(new Object[0]) : nM.x.J.a(new Object[0])));
        arrayList.add(new oT("]", qv_5));
        return arrayList;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private double a(List list) {
        Boolean bl;
        q6 q62;
        long l;
        long l10;
        block23: {
            block20: {
                long l11;
                long l12 = l11 = Y ^ 0x4F79B53BD7BDL;
                l10 = l12 ^ 0x7A46F2E35C39L;
                l = l12 ^ 0x38E98C6DE77CL;
                String string = oO.b();
                Object[] objectArray = new Object[1];
                objectArray[0] = l10;
                q62 = q6.a(objectArray);
                try {
                    if (!this.P.a().booleanValue()) break block20;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                bl = this.T.a();
                break block23;
            }
            bl = nM.x.M.a();
        }
        Object[] objectArray = new Object[3];
        objectArray[2] = (boolean)bl;
        objectArray[1] = " ";
        objectArray[0] = l;
        double d = -q62.e(objectArray);
        Iterator iterator = list.iterator();
        while (true) {
            Boolean bl2;
            q6 q63;
            block25: {
                block22: {
                    Boolean bl3;
                    String string;
                    q6 q64;
                    block24: {
                        block21: {
                            BooleanOption booleanOption;
                            if (!iterator.hasNext()) {
                                return d;
                            }
                            oT oT2 = (oT)iterator.next();
                            try {
                                Object[] objectArray2 = new Object[1];
                                objectArray2[0] = l10;
                                q64 = q6.a(objectArray2);
                                string = oT2.a;
                                booleanOption = this.P;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            catch (MatchException matchException) {
                                throw matchException;
                            }
                            if (!booleanOption.a().booleanValue()) break block21;
                            bl3 = this.T.a();
                            break block24;
                        }
                        bl3 = nM.x.M.a();
                    }
                    Object[] objectArray3 = new Object[3];
                    objectArray3[2] = (boolean)bl3;
                    objectArray3[1] = string;
                    objectArray3[0] = l;
                    d += q64.e(objectArray3);
                    Object[] objectArray4 = new Object[1];
                    objectArray4[0] = l10;
                    q63 = q6.a(objectArray4);
                    try {
                        if (!this.P.a().booleanValue()) break block22;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    catch (MatchException matchException) {
                        throw matchException;
                    }
                    bl2 = this.T.a();
                    break block25;
                }
                bl2 = nM.x.M.a();
            }
            Object[] objectArray5 = new Object[3];
            objectArray5[2] = (boolean)bl2;
            objectArray5[1] = " ";
            objectArray5[0] = l;
            d += q63.e(objectArray5);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    private ArrayList a(Object[] objectArray) {
        kU kU2;
        ArrayList arrayList;
        long l;
        long l10;
        block10: {
            block8: {
                String string;
                SignText signText;
                kU kU3;
                long l11;
                block11: {
                    block9: {
                        l10 = (Long)objectArray[0];
                        SignBlockEntity signBlockEntity = (SignBlockEntity)objectArray[1];
                        long l12 = l10 = Y ^ l10;
                        l11 = l12 ^ 0x7413FC5BA2FDL;
                        l = l12 ^ 0x6D00257A51C6L;
                        arrayList = new ArrayList();
                        CallSite callSite = StringDecryptor.a("r", (long)-2979876806330921824L, (long)l10);
                        Object[] objectArray2 = new Object[4];
                        objectArray2[3] = l11;
                        objectArray2[2] = arrayList;
                        objectArray2[1] = "|";
                        objectArray2[0] = signBlockEntity.getText(true);
                        StringDecryptor.a("\u00fd", (Object)this, (Object)objectArray2, (long)-2998939776452112050L, (long)l10);
                        CallSite callSite2 = callSite;
                        kU2 = this;
                        if (callSite2 == null) break block10;
                        try {
                            if (!kU2.O.a().booleanValue()) break block8;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        kU3 = this;
                        signText = signBlockEntity.getText(false);
                        if (!arrayList.isEmpty()) break block9;
                        string = "|";
                        break block11;
                    }
                    string = ">";
                }
                Object[] objectArray3 = new Object[4];
                objectArray3[3] = l11;
                objectArray3[2] = arrayList;
                objectArray3[1] = string;
                objectArray3[0] = signText;
                StringDecryptor.a("\u00fd", (Object)kU3, (Object)objectArray3, (long)-2998939776452112050L, (long)l10);
            }
            kU2 = this;
        }
        Object[] objectArray4 = new Object[2];
        objectArray4[1] = l;
        objectArray4[0] = arrayList;
        return StringDecryptor.a("\u00fd", (Object)kU2, (Object)objectArray4, (long)-3021263675404058783L, (long)l10);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    // removed duplicate method

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    // removed duplicate method

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private /* synthetic */ void lambda$onRender$1(int[] nArray, boolean bl, List list) {
        Double d;
        double d9;
        int n;
        block79: {
            block71: {
                Boolean bl2;
                q6 q62;
                long l;
                block78: {
                    block70: {
                        CallSite callSite;
                        long l10;
                        long l11;
                        long l12;
                        long l13;
                        long l14;
                        block66: {
                            double d10;
                            double d11;
                            int n10;
                            int n11;
                            long l15;
                            block75: {
                                block67: {
                                    block64: {
                                        double d12;
                                        double d13;
                                        qj_ qj_2;
                                        long l16;
                                        long l17;
                                        block74: {
                                            block65: {
                                                Double d14;
                                                double d15;
                                                block73: {
                                                    block63: {
                                                        Boolean bl3;
                                                        q6 q63;
                                                        block72: {
                                                            block62: {
                                                                long l18;
                                                                long l19 = l18 = Y ^ 0x61FDB05DA0B0L;
                                                                l17 = l19 ^ 0x30DD3A3DD1B9L;
                                                                l15 = l19 ^ 0x7BBDB1DD75A9L;
                                                                l14 = l19 ^ 0x19D84ECA7014L;
                                                                l13 = l19 ^ 0x54C2F7852B34L;
                                                                l12 = l19 ^ 0x3C6806BB38A6L;
                                                                l11 = l19 ^ 0x117C7FE3E1B7L;
                                                                l16 = l19 ^ 0x27416B4A5449L;
                                                                l = l19 ^ 0x6DED595DA740L;
                                                                l10 = l19 ^ 0x166D890B9071L;
                                                                callSite = StringDecryptor.a("\u00fd", (Object)this, (Object)list, (long)7586810080553334399L, (long)l18);
                                                                Object[] objectArray = new Object[1];
                                                                objectArray[0] = l14;
                                                                n11 = (int)this.g(objectArray) + nArray[0];
                                                                String string = oO.b();
                                                                Object[] objectArray2 = new Object[1];
                                                                objectArray2[0] = l13;
                                                                q63 = q6.a(objectArray2);
                                                                try {
                                                                    if (!this.P.a().booleanValue()) break block62;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                catch (MatchException matchException) {
                                                                    throw matchException;
                                                                }
                                                                bl3 = this.T.a();
                                                                break block72;
                                                            }
                                                            bl3 = nM.x.M.a();
                                                        }
                                                        Object[] objectArray = new Object[2];
                                                        objectArray[1] = l;
                                                        objectArray[0] = (boolean)bl3;
                                                        d15 = q63.g(objectArray);
                                                        try {
                                                            if (!this.P.a().booleanValue()) break block63;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        catch (MatchException matchException) {
                                                            throw matchException;
                                                        }
                                                        d14 = this.U.a(new Object[0]);
                                                        break block73;
                                                    }
                                                    d14 = nM.x.O.a(new Object[0]);
                                                }
                                                n10 = (int)(d15 + d14);
                                                try {
                                                    if (!nM.x.ac.a().booleanValue()) break block64;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                catch (MatchException matchException) {
                                                    throw matchException;
                                                }
                                                boolean bl4 = this.y.a();
                                                if (!bl4) break block64;
                                                boolean bl5 = nM.x.aa.a();
                                                if (!bl5) break block64;
                                                qj_2 = qb_.a;
                                                Object[] objectArray = new Object[1];
                                                objectArray[0] = l12;
                                                d13 = this.d(objectArray);
                                                if (!bl) break block65;
                                                d12 = this.k(new Object[0]) - callSite - 4.0;
                                                break block74;
                                            }
                                            d12 = 0.0;
                                        }
                                        Object[] objectArray = new Object[1];
                                        objectArray[0] = l17;
                                        Object[] objectArray3 = new Object[7];
                                        objectArray3[6] = l16;
                                        objectArray3[5] = Float.valueOf(1.0f);
                                        objectArray3[4] = qx_.a.b.a(objectArray);
                                        objectArray3[3] = (double)n10;
                                        objectArray3[2] = (double)(callSite + 4.0);
                                        objectArray3[1] = (double)n11;
                                        objectArray3[0] = d13 + d12;
                                        qj_2.r(objectArray3);
                                    }
                                    if (!this.y.a().booleanValue()) break block66;
                                    try {
                                        if (!nM.x.aa.a().booleanValue()) break block66;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    Object[] objectArray = new Object[1];
                                    objectArray[0] = l12;
                                    d11 = this.d(objectArray);
                                    if (!bl) break block67;
                                    d10 = this.k(new Object[0]) - callSite - 4.0;
                                    break block75;
                                }
                                d10 = 0.0;
                            }
                            Object[] objectArray = new Object[6];
                            objectArray[5] = nM.x.ab.a(new Object[0]);
                            objectArray[4] = (double)n10;
                            objectArray[3] = (double)(callSite + 4.0);
                            objectArray[2] = (double)n11;
                            objectArray[1] = l15;
                            objectArray[0] = d11 + d10;
                            qj_.g(objectArray);
                        }
                        Object[] objectArray = new Object[1];
                        objectArray[0] = l14;
                        double d16 = this.g(objectArray) + (double)nArray[0] + 0.5;
                        double d17 = bl ? this.k(new Object[0]) - callSite - 2.0 : 2.0;
                        for (oT oT2 : list) {
                            Boolean bl6;
                            String string;
                            q6 q64;
                            block77: {
                                block69: {
                                    Boolean bl7;
                                    qv_ qv_2;
                                    double d18;
                                    String string2;
                                    q6 q65;
                                    block76: {
                                        block68: {
                                            Object[] objectArray4 = new Object[1];
                                            objectArray4[0] = l13;
                                            q65 = q6.a(objectArray4);
                                            string2 = oT2.a;
                                            Object[] objectArray5 = new Object[1];
                                            objectArray5[0] = l12;
                                            d18 = this.d(objectArray5) + d17;
                                            qv_2 = oT2.b;
                                            try {
                                                if (!this.P.a().booleanValue()) break block68;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            catch (MatchException matchException) {
                                                throw matchException;
                                            }
                                            bl7 = this.T.a();
                                            break block76;
                                        }
                                        bl7 = nM.x.M.a();
                                    }
                                    boolean bl8 = bl7;
                                    qv_ qv_3 = qv_2;
                                    double d19 = d16;
                                    double d20 = d18;
                                    String string3 = string2;
                                    Object[] objectArray6 = new Object[6];
                                    objectArray6[5] = bl8;
                                    objectArray6[4] = qv_3;
                                    objectArray6[3] = d19;
                                    objectArray6[2] = d20;
                                    objectArray6[1] = string3;
                                    objectArray6[0] = l11;
                                    q65.i(objectArray6);
                                    Object[] objectArray7 = new Object[1];
                                    objectArray7[0] = l13;
                                    q64 = q6.a(objectArray7);
                                    string = oT2.a + " ";
                                    try {
                                        if (!this.P.a().booleanValue()) break block69;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    catch (MatchException matchException) {
                                        throw matchException;
                                    }
                                    bl6 = this.T.a();
                                    break block77;
                                }
                                bl6 = nM.x.M.a();
                            }
                            Object[] objectArray8 = new Object[3];
                            objectArray8[2] = (boolean)bl6;
                            objectArray8[1] = string;
                            objectArray8[0] = l10;
                            d17 += q64.e(objectArray8);
                        }
                        n = nArray[0];
                        Object[] objectArray9 = new Object[1];
                        objectArray9[0] = l13;
                        q62 = q6.a(objectArray9);
                        try {
                            if (!this.P.a().booleanValue()) break block70;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        catch (MatchException matchException) {
                            throw matchException;
                        }
                        bl2 = this.T.a();
                        break block78;
                    }
                    bl2 = nM.x.M.a();
                }
                Object[] objectArray = new Object[2];
                objectArray[1] = l;
                objectArray[0] = (boolean)bl2;
                d9 = q62.g(objectArray);
                try {
                    if (!this.P.a().booleanValue()) break block71;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                catch (MatchException matchException) {
                    throw matchException;
                }
                d = this.U.a(new Object[0]);
                break block79;
            }
            d = nM.x.O.a(new Object[0]);
        }
        nArray[0] = n + (int)(d9 + d);
    }

    private /* synthetic */ double lambda$onRender$0(boolean bl, List list) {
        long l = Y ^ 0x7EF351BCE6C7L;
        CallSite callSite = bl ? -StringDecryptor.a("\u00fd", (Object)this, (Object)list, (long)3404400933937524744L, (long)l) : StringDecryptor.a("\u00fd", (Object)this, (Object)list, (long)3404400933937524744L, (long)l);
        return (double)callSite;
    }

    static {
        Y = 123111168789794L;
        cb = new HashMap(13);
        V = new kU();
    }

    private static String c(byte[] byArray) {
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

